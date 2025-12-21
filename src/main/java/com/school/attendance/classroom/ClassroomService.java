package com.school.attendance.classroom;

import com.school.attendance.classroom.dto.request.AddClassroomRequest;
import com.school.attendance.classroom.dto.response.AddClassroomResponse;
import com.school.attendance.classroom.model.Classroom;
import com.school.attendance.config.AuthenticatedUser;
import com.school.attendance.utils.BaseResponse;
import com.school.attendance.utils.SecurityUtil;
import org.springframework.stereotype.Service;

@Service
public class ClassroomService {

    private final ClassroomRepository classroomRepository;

    public ClassroomService(ClassroomRepository classroomRepository) {
        this.classroomRepository = classroomRepository;
    }

    public BaseResponse<AddClassroomResponse> addClassroom(AddClassroomRequest request) {
        AuthenticatedUser authenticatedUser = SecurityUtil.getCurrentUser();
        if (authenticatedUser == null) {
            return new BaseResponse<>("error", "invalid token or expired token", null);
        }

        if (!authenticatedUser.getRole().equalsIgnoreCase("ADMIN")) {
            return new BaseResponse<>("error", "invalid user access", null);
        }

        if (request.getName() == null || request.getName().isBlank()){
            return new BaseResponse<>("error", "Class name is required", null);
        }

        if (classroomRepository.existByName(request.getName())){
            return new BaseResponse<>("error", "Class name has be used", null);
        }

        if (request.getGradeLevel() == null){
            return new BaseResponse<>("error", "Grade level is required", null);
        }

        Classroom classroom = new Classroom();
        classroom.setId(authenticatedUser.getUserId());
        classroom.setTeacherId(request.getTeacherId());
        classroom.setName(request.getName());
        classroom.setGradeLevel(request.getGradeLevel());
        classroomRepository.addClassroom(classroom);

        AddClassroomResponse addClassroomResponse = new AddClassroomResponse();
        addClassroomResponse.setId(classroom.getId());
        addClassroomResponse.setName(classroom.getName());
        addClassroomResponse.setGradeLevel(classroom.getGradeLevel());

        return new BaseResponse<>("success", "Classroom created successfully", addClassroomResponse);
    }


}
