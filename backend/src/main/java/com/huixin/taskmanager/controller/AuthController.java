package com.huixin.taskmanager.controller;

import com.huixin.taskmanager.dto.AuthDtos.LoginRequest;
import com.huixin.taskmanager.dto.AuthDtos.LoginResponse;
import com.huixin.taskmanager.model.User;
import com.huixin.taskmanager.repository.UserRepository;
import com.huixin.taskmanager.service.AuthService;
import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserRepository users;

    public AuthController(AuthService authService, UserRepository users) {
        this.authService = authService;
        this.users = users;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        User user = authService.login(request.getUsername(), request.getPassword())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));
        return new LoginResponse(authService.tokenFor(user), user);
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public LoginResponse register(@Valid @RequestBody LoginRequest request) {
        users.findByUsername(request.getUsername()).ifPresent(u -> {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username exists");
        });
        User user = users.save(new User(request.getUsername(), request.getPassword(), request.getUsername(), "INTERN"));
        return new LoginResponse(authService.tokenFor(user), user);
    }
}
