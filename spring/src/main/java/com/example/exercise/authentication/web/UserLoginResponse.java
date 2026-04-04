package com.example.exercise.authentication.web;

public class UserLoginResponse {

    private String accessToken;

    private String username;

    public UserLoginResponse(String accessToken, String username) {
        this.accessToken = accessToken;
        this.username = username;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getUsername() {
        return username;
    }

}
