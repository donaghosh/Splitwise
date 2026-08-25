package service;

import dto.ParticipantInput;
import entity.Balance;
import entity.Expense;
import entity.Group;
import entity.User;
import enums.SplitType;
import exception.InvalidExpenseException;
import exception.InvalidGroupException;
import factory.EntityFactory;
import factory.SplitFactoryProvider;
import repository.ExpenseRepository;
import repository.GroupRepository;
import utils.ExpenseValidator;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final BalanceService balanceService;
    private final SplitFactoryProvider splitFactoryProvider;
    private final ExpenseValidator expenseValidator;
    private final GroupRepository groupRepository;

    public ExpenseService(ExpenseRepository expenseRepository, BalanceService balanceService, SplitFactoryProvider splitFactoryProvider, ExpenseValidator expenseValidator, GroupRepository groupRepository) {
        this.expenseRepository = expenseRepository;
        this.balanceService = balanceService;
        this.splitFactoryProvider = splitFactoryProvider;
        this.expenseValidator = expenseValidator;
        this.groupRepository = groupRepository;
    }

    public synchronized void createExpense(String description, BigDecimal amount, String groupId, SplitType splitType, List<ParticipantInput> participants, String payerId) {
        if (!expenseValidator.validate(amount, groupId, splitType, participants, payerId)) {
            throw new InvalidExpenseException("Invalid expense data");
        }
        Map<String, BigDecimal> userSplit = splitFactoryProvider.getSplitStrategy(splitType).calculateSplits(participants, amount);
        Expense expense = EntityFactory.createExpense(description, amount, groupId, splitType, userSplit, payerId);
        expenseRepository.save(expense);

        userSplit.forEach((user, amountVal) -> balanceService.addBalance(payerId, user, amountVal));
    }

    public synchronized void simplifyGroupDebts(String groupId) {
        Optional<Group> group = groupRepository.findByGroupId(groupId);
        if (group.isEmpty()) {
            throw new InvalidGroupException("Group not found");
        }

        List<User> users = group.get().getUsers();
        Set<String> groupUserIds = users.stream().map(User::getId).collect(Collectors.toSet());

        Map<String, BigDecimal> netBalances = new HashMap<>();
        users.forEach(user -> netBalances.put(user.getId(), BigDecimal.ZERO));

        users.forEach(user -> {
            Optional<Balance> balance = balanceService.getBalanceByUser(user.getId());
            if (balance.isEmpty()) {
                return;
            }
            Map<String, BigDecimal> owedBalances = balance.get().getOwedBalances();
            if (owedBalances == null) {
                return;
            }
            owedBalances.forEach((owedUser, owedAmount) -> {
                if (!groupUserIds.contains(owedUser)) {
                    return;
                }
                netBalances.merge(user.getId(), owedAmount.negate(), BigDecimal::add);
                netBalances.merge(owedUser, owedAmount, BigDecimal::add);
            });
            // debts within the group are captured in netBalances above; clear them so the
            // simplified settlements written below aren't added on top of the old ones
            owedBalances.keySet().removeIf(groupUserIds::contains);
        });

        List<Map.Entry<String, BigDecimal>> creditors = netBalances.entrySet().stream()
                .filter(entry -> entry.getValue().compareTo(BigDecimal.ZERO) > 0)
                .map(entry -> (Map.Entry<String, BigDecimal>) new AbstractMap.SimpleEntry<>(entry.getKey(), entry.getValue()))
                .collect(Collectors.toCollection(ArrayList::new));

        List<Map.Entry<String, BigDecimal>> debtors = netBalances.entrySet().stream()
                .filter(entry -> entry.getValue().compareTo(BigDecimal.ZERO) < 0)
                .map(entry -> (Map.Entry<String, BigDecimal>) new AbstractMap.SimpleEntry<>(entry.getKey(), entry.getValue().negate()))
                .collect(Collectors.toCollection(ArrayList::new));

        creditors.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        debtors.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        int i = 0;
        int j = 0;
        while (i < creditors.size() && j < debtors.size()) {
            Map.Entry<String, BigDecimal> creditor = creditors.get(i);
            Map.Entry<String, BigDecimal> debtor = debtors.get(j);
            BigDecimal amountToBeSettled = creditor.getValue().min(debtor.getValue());

            balanceService.addBalance(creditor.getKey(), debtor.getKey(), amountToBeSettled);

            creditor.setValue(creditor.getValue().subtract(amountToBeSettled));
            debtor.setValue(debtor.getValue().subtract(amountToBeSettled));

            if (creditor.getValue().compareTo(BigDecimal.ZERO) == 0) {
                i++;
            }
            if (debtor.getValue().compareTo(BigDecimal.ZERO) == 0) {
                j++;
            }
        }
    }
}
