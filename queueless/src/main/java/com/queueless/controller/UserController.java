package com.queueless.controller;

import com.queueless.entity.User;
import com.queueless.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.queueless.dto.UserDTO;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User saveUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }
}