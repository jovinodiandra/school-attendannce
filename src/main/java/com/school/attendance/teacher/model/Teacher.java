package com.school.attendance.teacher.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class Teacher {

    private Integer id;
    private Integer userId;
    private String name;
    private String subject;
    private String phone;
    private LocalDate hireDate;
}
