package com.UserService.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLogoutResponseDto {

    private String logoutResponse;

    public String getLogoutResponse() {
        return logoutResponse;
    }

    public void setLogoutResponse(String logoutResponse) {
        this.logoutResponse = logoutResponse;
    }
}
