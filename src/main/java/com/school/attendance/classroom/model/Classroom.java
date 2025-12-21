package com.school.attendance.classroom.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Classroom {

    private Integer id;
    private Integer teacherId;
    private String name;
    private Integer gradeLevel;
}
