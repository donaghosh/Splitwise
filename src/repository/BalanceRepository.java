package repository;

import entity.Balance;

public class BalanceRepository extends InMemoryRepository<String, Balance> {

    @Override
    String getId(Balance balance) {
        return balance.getId();
    }

    public Balance findByUserId(String userId) {
        return store.values()
                .stream()
                .filter(b -> b.getUserId().equals(userId))
                .findFirst()
                .orElse(null);
    }
}
