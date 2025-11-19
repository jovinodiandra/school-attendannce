package com.school.attendance.teacher.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class ListTeacherResponse {

    private List<TeacherList> listTeacher = new ArrayList<>();

    @Getter
    @Setter
    public static class TeacherList {
        private Integer id;
        private String name;
        private String subject;
    }

}
