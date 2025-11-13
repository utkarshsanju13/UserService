package com.UserService.repository;

import com.UserService.models.Token;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.Optional;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {

    @Override
    Token save(Token token);

    Optional<Token> findByUserId(Long id);

    Optional<Token> findByTokenValueAndExpiryAtGreaterThan(String tokenValue, Date date);
}
