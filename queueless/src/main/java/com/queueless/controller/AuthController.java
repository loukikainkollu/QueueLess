package com.queueless.controller;

import com.queueless.dto.LoginResponse;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody Map<String, String> request
    ) {

        String email = request.get("email");
        String password = request.get("password");

        // ADMIN LOGIN
        if (
                email.equals("loukika@gmail.com")
                        && password.equals("12345")
        ) {

            return new LoginResponse(
                    "dummy-jwt-token",
                    "ADMIN"
            );
        }

        // STUDENT LOGIN
        if (
                email.equals("student@gmail.com")
                        && password.equals("12345")
        ) {

            return new LoginResponse(
                    "dummy-jwt-token",
                    "STUDENT"
            );
        }

        throw new RuntimeException("Invalid Credentials");
    }
}