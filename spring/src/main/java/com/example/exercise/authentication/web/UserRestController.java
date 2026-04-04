package com.example.exercise.authentication.web;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.exercise.authentication.entity.User;
import com.example.exercise.authentication.exception.UnAuthUserException;
import com.example.exercise.authentication.service.UserService;
import com.example.exercise.web.exception.response.ErrorResponse;

@RestController
@RequestMapping("/api/users/login")
public class UserRestController {

    private final UserService userService;

    public UserRestController(UserService userService) {
        this.userService = userService;
    }
    // ログインAPI
    @PostMapping
    public UserLoginResponse postLogin(@RequestBody @Validated UserLoginRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        UserLoginResponse response = userService.login(user);
        return response;
    }
    // エラーハンドラー
    @ExceptionHandler
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ErrorResponse handleEmployeeNotFound(UnAuthUserException exception) {
        String message = exception.getMessage();
        ErrorResponse errorResponse = new ErrorResponse(message);
        return errorResponse;
    }
}
