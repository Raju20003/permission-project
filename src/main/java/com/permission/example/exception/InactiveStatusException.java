package com.permission.example.exception;

public class InactiveStatusException extends RuntimeException {
    public InactiveStatusException(String message) {
        super(message);
    }
}
