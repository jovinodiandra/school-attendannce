package com.school.attendance.classroom.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddClassroomResponse {

    private Integer id;
    private String major;
    private Integer gradeLevel;
    private String classNumber;
}
