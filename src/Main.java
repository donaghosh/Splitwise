import dto.ParticipantInput;
import entity.Balance;
import entity.Expense;
import entity.Group;
import entity.User;
import enums.SplitType;
import factory.SplitFactoryProvider;
import repository.BalanceRepository;
import repository.ExpenseRepository;
import repository.GroupRepository;
import repository.UserRepository;
import service.BalanceService;
import service.ExpenseService;
import service.GroupService;
import service.UserService;
import strategy.EqualSplitStrategy;
import utils.ExpenseValidator;

import java.math.BigDecimal;
import java.util.List;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        UserRepository userRepository = new UserRepository();
        UserService userService = new UserService(userRepository);

        User user1 = userService.createUser("Kundan", "test1@gmail.com", "123456789");
        User user2 = userService.createUser("Dona", "test2@gmail.com", "123456789");
        System.out.println("User1: " + user1.getId());
        System.out.println("User2: " + user2.getId());

        GroupRepository groupRepository = new GroupRepository();
        GroupService groupService = new GroupService(groupRepository);

        Group group = groupService.createGroup("group1", "group1 description", List.of(user1, user2));
        System.out.println("Group: " + group.getId());

        ExpenseRepository expenseRepository = new ExpenseRepository();
        BalanceRepository balanceRepository = new BalanceRepository();
        SplitFactoryProvider splitFactoryProvider = new SplitFactoryProvider(List.of(new EqualSplitStrategy()));
        BalanceService balanceService = new BalanceService(balanceRepository);
        ExpenseValidator expenseValidator = new ExpenseValidator(groupRepository);
        ExpenseService expenseService = new ExpenseService(expenseRepository, balanceService, splitFactoryProvider, expenseValidator, groupRepository);

        List<ParticipantInput> participants = List.of(new ParticipantInput(user1.getId(), null), new ParticipantInput(user2.getId(), null));
        expenseService.createExpense("expense for group 1", BigDecimal.valueOf(100), group.getId(), SplitType.EQUAL, participants, user1.getId());

        balanceService.showBalance(user1.getId());
        balanceService.showBalance(user2.getId());
    }
}