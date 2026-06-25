package com.huixin.taskmanager.service;

import com.huixin.taskmanager.model.User;
import com.huixin.taskmanager.repository.UserRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository users;

    public AuthService(UserRepository users) {
        this.users = users;
    }

    public Optional<User> login(String username, String password) {
        return users.findByUsername(username)
                .filter(user -> user.getPassword().equals(password));
    }

    public String tokenFor(User user) {
        return "mock-token-" + user.getId() + "-" + user.getUsername();
    }
}
