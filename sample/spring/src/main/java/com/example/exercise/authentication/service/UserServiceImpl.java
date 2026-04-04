package com.example.exercise.authentication.service;

import com.example.exercise.authentication.exception.UnAuthUserException;
import com.example.exercise.authentication.entity.User;
import com.example.exercise.authentication.mapper.UserMapper;
import com.example.exercise.authentication.web.UserLoginResponse;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import io.jsonwebtoken.Jwts;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;
    private final SecretKey secretKey;

    public UserServiceImpl(UserMapper userMapper) {
        this.secretKey = Jwts.SIG.HS256.key().build();
        this.userMapper = userMapper;
    }

    @Override
    public boolean verifyToken(String token){
        try {
            Jwts.parser().verifyWith(secretKey).build().parseSignedClaims(token);
            return true;
        } catch(Exception ex){
            return false;
        }
    }

    @Transactional
    @Override
    public UserLoginResponse login(User user) {
        User loginedUser = userMapper.findByUsernameAndPassword(user);
        if (loginedUser == null) {
            throw new UnAuthUserException("ユーザ名またはパスワードが異なります。");
        } else {
            String jwtToken = Jwts.builder().issuer(loginedUser.getUsername()).signWith(secretKey).compact();
            UserLoginResponse loginInfo = new UserLoginResponse(jwtToken, loginedUser.getUsername());
            return loginInfo;
        }
    }
}
