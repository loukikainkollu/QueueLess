package com.queueless.service.impl;

import com.queueless.entity.User;
import com.queueless.repository.UserRepository;
import com.queueless.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import com.queueless.dto.UserDTO;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

   @Override
public List<UserDTO> getAllUsers() {

    return userRepository.findAll()
            .stream()
            .map(user -> new UserDTO(
                    user.getId(),
                    user.getName(),
                    user.getEmail(),
                    user.getRole()
            ))
            .toList();
}
}