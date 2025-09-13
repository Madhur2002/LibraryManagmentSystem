package service;

import model.User;
import repository.UserRepository;
import java.util.List;

public class UserService {
    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public void addUser(String id, String name, User.Role role) {
        userRepo.save(new User(id, name, role));
        System.out.println("User created with role: " + role);
    }

    public User findUser(String id) {
        return userRepo.findById(id);
    }

    public void listUsers() {
        List<User> users = userRepo.findAll();
        if (users.isEmpty()) System.out.println("No users found.");
        else users.forEach(System.out::println);
    }
}

