package com.school.attendance.teacher;

import com.school.attendance.dto.response.BaseResponse;
import com.school.attendance.teacher.dto.request.AddTeacherRequest;
import com.school.attendance.teacher.dto.response.ListTeacherResponse;
import com.school.attendance.teacher.dto.response.AddTeacherResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping()
    public ResponseEntity<BaseResponse<AddTeacherResponse>> addTeacher(@Valid @RequestBody AddTeacherRequest request) {
        BaseResponse<AddTeacherResponse> response = teacherService.addTeacher(request);
        return ResponseEntity.ok(response);

    }

    @GetMapping()
    public ResponseEntity<BaseResponse<ListTeacherResponse>> listTeacher() {
        BaseResponse<ListTeacherResponse> response = teacherService.listTeacher();
        return ResponseEntity.ok(response);

    }
}
