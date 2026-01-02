package com.permission.example.exception;

public class ConfirmTokenExpiredException extends RuntimeException {
    public ConfirmTokenExpiredException(String message) {
        super(message);
    }
}
