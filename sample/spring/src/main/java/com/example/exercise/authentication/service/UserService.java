package com.example.exercise.authentication.service;

import com.example.exercise.authentication.entity.User;
import com.example.exercise.authentication.web.UserLoginResponse;

public interface UserService {

    boolean verifyToken(String token);
    UserLoginResponse login(User user);
    
}
