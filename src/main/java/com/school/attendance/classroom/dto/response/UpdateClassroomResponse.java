package com.school.attendance.classroom.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateClassroomResponse {

    private Integer id;
    private String major;
    private Integer gradeLevel;
    private String classNumber;
}
