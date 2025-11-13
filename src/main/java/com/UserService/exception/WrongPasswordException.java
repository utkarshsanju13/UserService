package com.UserService.exception;

public class WrongPasswordException extends Exception{

    public WrongPasswordException(String message) {
        super(message);
    }

}
