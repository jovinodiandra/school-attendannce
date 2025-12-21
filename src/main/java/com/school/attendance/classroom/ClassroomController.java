package com.school.attendance.classroom;

import com.school.attendance.classroom.dto.request.AddClassroomRequest;
import com.school.attendance.classroom.dto.response.AddClassroomResponse;
import com.school.attendance.utils.BaseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/classroom")
@RestController
public class ClassroomController {

    private final ClassroomService classroomService;

    public ClassroomController(ClassroomService classroomService) {
        this.classroomService = classroomService;
    }

    @PostMapping()
    public ResponseEntity<BaseResponse<AddClassroomResponse>> addClassroom(@RequestBody AddClassroomRequest request) {
        BaseResponse<AddClassroomResponse> response = classroomService.addClassroom(request);
        return ResponseEntity.ok(response);

    }
}
