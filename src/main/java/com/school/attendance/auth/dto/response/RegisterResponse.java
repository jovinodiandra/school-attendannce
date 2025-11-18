package com.school.attendance.auth.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class RegisterResponse {

    private Integer id;
    private String username;
    private String email;

    public RegisterResponse(Integer id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
    }
}
