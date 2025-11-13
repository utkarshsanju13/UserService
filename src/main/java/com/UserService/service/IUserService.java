package com.UserService.service;


import com.UserService.exception.UserNotFoundException;
import com.UserService.models.Token;
import com.UserService.models.User;

public interface IUserService {
    //Don't use DTO -> use DTO at controller layer

    public User signup(String name,String email, String password);

    public Token login(String email, String password) throws Exception;

    public String loginWithJWT(String email, String password) throws Exception;

    public Token ValidateToke(String tokenValue) throws Exception;

    public User logout(String email) throws Exception;
}
