package repository;

import entity.User;

import java.util.Optional;

public class UserRepository extends InMemoryRepository<String, User>{
    @Override
    String getId(User user) {
        return user.getId();
    }

    public Optional<User> findByEmail(String email) {
        return store.values().stream().filter(user -> user.getEmail().equals(email)).findFirst();
    }
}
