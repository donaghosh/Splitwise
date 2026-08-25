package service;

import entity.Balance;
import factory.EntityFactory;
import repository.BalanceRepository;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class BalanceService {
    private final BalanceRepository balanceRepository;

    public BalanceService(BalanceRepository balanceRepository) {
        this.balanceRepository = balanceRepository;
    }

    public void addBalance(String payerId, String owerId, BigDecimal amount) {
        if (payerId.equals(owerId)) {
            return;
        }
        Balance owerBalance = balanceRepository.findByUserId(owerId);
        if (owerBalance == null) {
            Balance newBalance = EntityFactory.createBalance(owerId, "", new HashMap<>(Map.of(payerId, amount)));
            balanceRepository.save(newBalance);
        } else {
            Map<String, BigDecimal> owedBalances = owerBalance.getOwedBalances();
            if (owedBalances == null) {
                owedBalances = new HashMap<>(Map.of(payerId, amount));
                owerBalance.setOwedBalances(owedBalances);
                balanceRepository.save(owerBalance);
            } else if (owedBalances.containsKey(payerId)) {
                owedBalances.put(payerId, owedBalances.get(payerId).add(amount));
            } else {
                owedBalances.put(payerId, amount);
            }
        }
    }

    public void showBalance(String userId) {
        Balance balance = balanceRepository.findByUserId(userId);
        System.out.printf("Balance for user %s: %n", userId);
        if (balance == null) {
            return;
        }
        balance.getOwedBalances().forEach(
                (user,  balanceAmount) -> System.out.println(user + " " + balanceAmount)
        );
        System.out.println("========================================");
    }

    public Optional<Balance> getBalanceByUser(String userId) {
        return Optional.ofNullable(balanceRepository.findByUserId(userId));
    }
}
