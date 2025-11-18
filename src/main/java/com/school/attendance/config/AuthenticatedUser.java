package com.school.attendance.config;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthenticatedUser {

    private String username;
    private String email;
    private Integer userId;
    private String role;
}
