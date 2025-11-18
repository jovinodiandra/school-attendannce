package com.school.attendance.user.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserProfileResponse {

    private Integer id;
    private String username;
    private String email;
    private String role;
}
