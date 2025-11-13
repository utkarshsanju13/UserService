package com.UserService.controller;

import com.UserService.dto.*;
import com.UserService.models.Token;
import com.UserService.models.User;
import com.UserService.service.IUserService;
import com.UserService.service.UserServiceImpl;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private IUserService userService;

    public UserController(IUserService userService){
        this.userService = userService;
    }

    @PostMapping("/signin")
    public UserDto signup(@RequestBody UserSignUpDto userSignUpDto){
        User user = userService.signup(userSignUpDto.getName(),
                userSignUpDto.getEmail(),userSignUpDto.getPassword());

        return UserDto.mapUsersDTOToUser(user);
    }

    @PostMapping("/login")
    public TokenDto login(@RequestBody UserLoginDto userLoginDto) throws Exception{
        //need to create token
        Token token = userService.login(userLoginDto.getEmail(), userLoginDto.getPassword());
        return TokenDto.fromToken(token);
    }

    @PostMapping("/login/jwt")
    public String loginWithJWT(@RequestBody UserLoginDto userLoginDto) throws Exception{
        //need to create token
         return userService.loginWithJWT(userLoginDto.getEmail(), userLoginDto.getPassword());

    }

    @GetMapping("/validateToken")
    public TokenDto validateToken(@RequestParam String tokenValue) throws Exception{
        //validate the token
        Token token = userService.ValidateToke(tokenValue);
        return TokenDto.fromToken(token);
    }

    @GetMapping("/hello")
    public void sayhello(){
        System.out.println("Hello");
        System.out.println("DEBUG");
    }

    @PostMapping("/logout")
    public UserLogoutResponseDto logout(@RequestBody UserLogoutDto userLogoutDto){
        //logout -> expire the token created
        return null;
    }


}
