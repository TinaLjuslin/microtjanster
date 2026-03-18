package com.ljuslin.loginService.service;

import com.ljuslin.loginService.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private List<User> users = List.of(
            new User("tomas", "pass", List.of("ADMIN", "USER")),
            new User("jerry", "pass", List.of("USER")),
            new User("vic", "pass", List.of("ADMIN"))
    );
    public User findByUsername(String username) {
        return users.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }
    public boolean validateCredentials(String username, String password) {
        User user = findByUsername(username);
        return user != null && user.getPassword().equals(password);
    }

}
