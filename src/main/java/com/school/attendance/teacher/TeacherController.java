package com.school.attendance.teacher;

import com.school.attendance.dto.response.BaseResponse;
import com.school.attendance.teacher.dto.request.TeacherRequest;
import com.school.attendance.teacher.dto.response.TeacherResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping()
    public ResponseEntity<BaseResponse<TeacherResponse>> addTeacher(@Valid @RequestBody TeacherRequest request){
        BaseResponse<TeacherResponse> response = teacherService.addTeacher(request);
        return ResponseEntity.ok(response);

    }
}
