package com.UserService.exception;

import com.UserService.dto.exceptionDtos.InvalidTokenExceptionDto;
import com.UserService.dto.exceptionDtos.UserNotFoundExceptionDto;
import com.UserService.dto.exceptionDtos.UserNotLoggedInExceptionDto;
import com.UserService.dto.exceptionDtos.WrongPasswordExceptionDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<UserNotFoundExceptionDto> handleUserNotFoundException(UserNotFoundException ex){

        UserNotFoundExceptionDto userNotFoundExceptionDto = new UserNotFoundExceptionDto();
        userNotFoundExceptionDto.setEmail(ex.getEmail());
        userNotFoundExceptionDto.setMessage(ex.getMessage());

        return new ResponseEntity<>(userNotFoundExceptionDto, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(WrongPasswordException.class)
    public ResponseEntity<WrongPasswordExceptionDto> handleWrongPasswordException(WrongPasswordException ex){

        WrongPasswordExceptionDto wrongPasswordExceptionDto = new WrongPasswordExceptionDto();
        wrongPasswordExceptionDto.setMessage(ex.getMessage());

        return new ResponseEntity<>(wrongPasswordExceptionDto,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserNotLoggedInException.class)
    public ResponseEntity<UserNotLoggedInExceptionDto> handleUserNotLoggedInException(UserNotLoggedInException ex){

        UserNotLoggedInExceptionDto userNotLoggedInExceptionDto = new UserNotLoggedInExceptionDto();
        userNotLoggedInExceptionDto.setMessage(ex.getMessage());

        return new ResponseEntity<>(userNotLoggedInExceptionDto,HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<InvalidTokenExceptionDto> handleUnauthorizeToken(InvalidTokenException ex){
        InvalidTokenExceptionDto invalidTokenExceptionDto = new InvalidTokenExceptionDto();
        invalidTokenExceptionDto.setMessage(ex.getMessage());

        return new ResponseEntity<>(invalidTokenExceptionDto,HttpStatus.UNAUTHORIZED);
    }
}
