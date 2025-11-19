package com.school.attendance.teacher.dto.request;

import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class AddTeacherRequest {

    private Integer userId;
    private String name;
    private String subject;

    @Pattern(
            regexp = "^(\\+62|0)[0-9]{9,15}$",
            message = "Phone must be valid"
    )
    private String phone;
    private LocalDate hireDate;
}
