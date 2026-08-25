package factory;

import entity.Balance;
import entity.Expense;
import entity.Group;
import entity.User;
import enums.SplitType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class EntityFactory {
    public static User createUser(String name, String email, String phone) {
        return new User(UUID.randomUUID().toString(), name, email, phone);
    }

    public static Group createGroup(String name, String description, List<User> users) {
        return new Group(UUID.randomUUID().toString(), name, description, users);
    }

    public static Expense createExpense(String description, BigDecimal amount, String groupId, SplitType splitType, Map<String, BigDecimal> userSplit, String payerId) {
        return new Expense(UUID.randomUUID().toString(), description, amount, LocalDateTime.now().toString(), splitType, groupId, payerId, userSplit);
    }

    public static Balance createBalance(String userId, String groupId, Map<String, BigDecimal> owedBalances) {
        return new Balance(UUID.randomUUID().toString(), userId, groupId, owedBalances);
    }
}
