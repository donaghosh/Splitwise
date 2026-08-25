package service;

import entity.User;
import exception.UserAlreadyExistsException;
import factory.EntityFactory;
import repository.UserRepository;

import java.util.Optional;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String name, String email, String phone) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if (userOptional.isPresent()) {
            throw new UserAlreadyExistsException("User already exists");
        }
        User user = EntityFactory.createUser(name, email, phone);
        userRepository.save(user);
        return user;
    }
}
