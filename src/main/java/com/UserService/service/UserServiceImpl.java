package com.UserService.service;

import com.UserService.exception.InvalidTokenException;
import com.UserService.exception.UserNotFoundException;
import com.UserService.exception.UserNotLoggedInException;
import com.UserService.exception.WrongPasswordException;
import com.UserService.models.Token;
import com.UserService.models.User;
import com.UserService.repository.TokenRepository;
import com.UserService.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.swing.text.html.Option;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Optional;
import java.util.Random;

@Service
public class UserServiceImpl implements IUserService{

    private UserRepository userRepository;
    private BCryptPasswordEncoder encoder;
    private TokenRepository tokenRepository;

    public UserServiceImpl(UserRepository userRepository, BCryptPasswordEncoder encoder, TokenRepository tokenRepository){
        this.userRepository = userRepository;
        this.encoder = encoder;
        this.tokenRepository = tokenRepository;
    }

    @Override
    public User signup(String name,String email, String password) {
        //Check whether user exist or not

        Optional<User> user = userRepository.findByEmail(email);
        if(user.isPresent()){
            //Throw exception that the user already present
            return user.get();
        }

        User newUser = new User();
        newUser.setEmail(email);
        newUser.setName(name);
        newUser.setPassword(encoder.encode(password));
        //add spring starter security to add BCryptPasswordEncoder
        //create a bean using configuration class of BCryptPasswordEncoder
        //Add securityFilter as this spring security add authenticate to every API

        return userRepository.save(newUser);
    }

    @Override
    public Token login(String email, String password) throws Exception {

        Optional<User> user = userRepository.findByEmail(email);
        if(!user.isPresent()){
            //TODO : throw exception user need to login
            throw new UserNotFoundException("User not found : Please SignIn first",email);
        }

        // Password check
        boolean checkPassword = encoder.matches(password, user.get().getPassword());
        if(!checkPassword){
            throw new WrongPasswordException("Please enter the correct password");
        }

        //Validating existing token is active
        Optional<Token> existingToken = tokenRepository.findByUserId(user.get().getId());
        if( existingToken.isPresent() && existingToken.get().isActive()){
            existingToken.get().setActive(false);
            tokenRepository.save(existingToken.get());
        }

        Token newToken = createNewToken(user.get());
        tokenRepository.save(newToken);
        return newToken;
    }

    @Override
    public String loginWithJWT(String email, String password) throws Exception {

        /* Unsigned JWT token */
        String header = "{\"alg\":\"HS256\"}";
        String payload = "{\n" +
                "  \"userId\": \"12345\",\n" +
                "  \"roles\": [\"ADMIN\", \"USER\"],\n" +
                "  \"email\": \"utkarsh@gmail.com\"\n" +
                "}";

        byte[] payloadBytes = payload.getBytes(StandardCharsets.UTF_8);

        //It will create only A.B (unsigned JWT token)
        String token = Jwts.builder().content(payloadBytes).compact();

//        return token;

        /* Signed JWT token */
        //Key defined
        SecretKey secretKey = Keys.hmacShaKeyFor("thisIsASecretKeyForJwtDemo1234567890".getBytes());


        String signedToken = Jwts.builder()
                .setHeaderParam("alg","HS256")
//                .setHeaderParam("typ","JWT")
                .claim("userId","12345")
                .claim("roles",new String[]{"ADMIN","USER"})
                .claim("email","utkarshsanj13@gmail.com")
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
        return signedToken;
    }

    @Override
    public Token ValidateToke(String tokenValue) throws Exception {
        //TODO : what exactly validate token method do

        Optional<Token> token = tokenRepository.findByTokenValueAndExpiryAtGreaterThan(tokenValue,new Date());
        if(!token.isPresent()){
            throw new InvalidTokenException("Token is invalid");
        }
        return token.get();
    }

    @Override
    public User logout(String email) throws Exception {

        Optional<User> user = userRepository.findByEmail(email);

        if(!user.isPresent()){
            throw new UserNotFoundException("Email is not found : Logout is failed",email);
        }

        Optional<Token> existingToken = tokenRepository.findByUserId(user.get().getId());

        if(!existingToken.isPresent()){
            throw new UserNotLoggedInException("User is not logged in");
        }

        existingToken.get().setActive(false);
        tokenRepository.save(existingToken.get());

        return user.get();
    }

    private Token createNewToken(User user){
        String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder str = new StringBuilder(20);
        Random random = new Random();

        for(int i = 0; i < 20; i++){
            int index = random.nextInt(CHARACTERS.length());
            str.append(CHARACTERS.charAt(index));
        }

        LocalDate localDate = LocalDate.now().plusDays(30);
        Date expireDate = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

        Token token = new Token();
        token.setTokenValue(str.toString());
        token.setExpiryAt(expireDate);
        token.setUser(user);
        token.setActive(true);

        return token;
    }
}
