package com.school.attendance.classroom.dto.response;

import com.school.attendance.classroom.model.Classroom;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ListClassroomResponse {

    private List<ListClassrooms> ListClassrooms = new ArrayList<>();

    @Getter
    @Setter
    public static class  ListClassrooms{
    private Integer id;
    private String major;
    private Integer gradeLevel;
    private String classNumber;
    }
}
