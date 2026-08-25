package repository;

import entity.Expense;

public class ExpenseRepository extends InMemoryRepository<String, Expense>{
    @Override
    String getId(Expense expense) {
        return expense.getId();
    }
}
