package com.school.attendance.classroom.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class UpdateClassroomRequest {

    private String major;
    private Integer gradeLevel;
    private String classNumber;

}
