package com.example.exercise.authentication.exception;

public class UnAuthUserException extends RuntimeException {

    public UnAuthUserException(String message) {
        super(message);
    }
}
