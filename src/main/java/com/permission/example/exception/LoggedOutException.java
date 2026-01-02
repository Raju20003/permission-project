package com.permission.example.exception;

public class LoggedOutException extends RuntimeException {
    public LoggedOutException(String message) {
        super(message);
    }
}
