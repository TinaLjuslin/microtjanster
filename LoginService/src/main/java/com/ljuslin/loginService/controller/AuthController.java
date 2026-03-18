package com.ljuslin.loginService.controller;

import com.ljuslin.loginService.entities.LoginRequest;
import com.ljuslin.loginService.entities.LoginResponse;
import com.ljuslin.loginService.entities.User;
import com.ljuslin.loginService.service.UserService;
import com.ljuslin.shared.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final JwtService jwtService;
    private final UserService userService;

    public AuthController(JwtService jwtService, UserService userService) {
        this.jwtService = jwtService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        if (!userService.validateCredentials(loginRequest.getUsername(),
                loginRequest.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        User user = userService.findByUsername(loginRequest.getUsername());
        String token = jwtService.generateToken(
                user.getUsername(),
                user.getRoles(),
                3_600_000L
        );
        return ResponseEntity.ok(new LoginResponse(token));

    }

}
