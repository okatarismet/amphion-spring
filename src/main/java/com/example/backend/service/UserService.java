package com.example.backend.service;

import com.example.backend.dao.UserRepository;
import com.example.backend.dto.UserRegisterRequest;
import com.example.backend.dto.UserResponse;
import com.example.backend.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserResponse register(UserRegisterRequest request){

        User user = new User();
        return user;
    }
}
