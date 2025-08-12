package com.handleException.handler;

public class UserDefinedException extends RuntimeException {
    public UserDefinedException(String msg) {
        super(msg);
    }
}
