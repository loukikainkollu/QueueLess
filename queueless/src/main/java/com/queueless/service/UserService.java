package com.queueless.service;

import com.queueless.dto.UserDTO;
import com.queueless.entity.User;

import java.util.List;

public interface UserService {

    User saveUser(User user);

    List<UserDTO> getAllUsers();
}