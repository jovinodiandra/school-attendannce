package com.school.attendance.teacher.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateTeacherRequest {

    private String subject;
    private String phone;
    private String name;
}
