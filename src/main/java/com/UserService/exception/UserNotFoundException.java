package com.UserService.exception;

public class UserNotFoundException extends Exception{

    private Long id;
    private String email;

    public UserNotFoundException(String message, Long id) {
        super(message);
        this.id = id;
    }

    public UserNotFoundException(String message,String email) {
        super(message);
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
