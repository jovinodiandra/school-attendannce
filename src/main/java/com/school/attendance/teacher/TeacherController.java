package com.school.attendance.teacher;

import com.school.attendance.dto.response.BaseResponse;
import com.school.attendance.teacher.dto.request.AddTeacherRequest;
import com.school.attendance.teacher.dto.request.UpdateTeacherRequest;
import com.school.attendance.teacher.dto.response.DeleteTeacherResponse;
import com.school.attendance.teacher.dto.response.ListTeacherResponse;
import com.school.attendance.teacher.dto.response.AddTeacherResponse;
import com.school.attendance.teacher.dto.response.UpdateTeacherResponse;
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

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<UpdateTeacherResponse>> updateTeacher(@RequestBody UpdateTeacherRequest request,
                                                                             @PathVariable Integer id) {
        BaseResponse<UpdateTeacherResponse> response = teacherService.updateTeacher(id, request);
        return ResponseEntity.ok(response);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<DeleteTeacherResponse>> deleteTeacher(@PathVariable Integer id) {
        BaseResponse<DeleteTeacherResponse> response = teacherService.deleteTeacher(id);
        return ResponseEntity.ok(response);

    }
}
