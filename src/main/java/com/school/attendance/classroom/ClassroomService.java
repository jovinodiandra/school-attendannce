package com.school.attendance.classroom;

import com.school.attendance.classroom.dto.request.AddClassroomRequest;
import com.school.attendance.classroom.dto.request.UpdateClassroomRequest;
import com.school.attendance.classroom.dto.response.AddClassroomResponse;
import com.school.attendance.classroom.dto.response.DeleteClassroomResponse;
import com.school.attendance.classroom.dto.response.ListClassroomResponse;
import com.school.attendance.classroom.dto.response.UpdateClassroomResponse;
import com.school.attendance.classroom.model.Classroom;
import com.school.attendance.config.AuthenticatedUser;
import com.school.attendance.teacher.dto.response.UpdateTeacherResponse;
import com.school.attendance.utils.BaseResponse;
import com.school.attendance.utils.SecurityUtil;
import org.springframework.stereotype.Service;

import java.util.List;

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

        if (request.getName() == null || request.getName().isBlank()) {
            return new BaseResponse<>("error", "Class name is required", null);
        }

        if (classroomRepository.existByName(request.getName())) {
            return new BaseResponse<>("error", "Class name has be used", null);
        }

        if (request.getGradeLevel() == null) {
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


    public BaseResponse<ListClassroomResponse> listClassroom() {
        AuthenticatedUser authenticatedUser = SecurityUtil.getCurrentUser();
        if (authenticatedUser == null) {
            return new BaseResponse<>("error", "Invalid or expired token", null);
        }

        if (!authenticatedUser.getRole().equalsIgnoreCase("ADMIN")) {
            return new BaseResponse<>("error", "Invalid user access", null);
        }

        List<Classroom> classroomList = classroomRepository.findAll();
        ListClassroomResponse listClassroomResponse = new ListClassroomResponse();
        for (Classroom classroom : classroomList) {
            ListClassroomResponse.ListClassrooms listClassrooms = new ListClassroomResponse.ListClassrooms();
            listClassrooms.setId(classroom.getId());
            listClassrooms.setName(classroom.getName());
            listClassrooms.setGradeLevel(classroom.getGradeLevel());
            listClassroomResponse.getListClassrooms().add(listClassrooms);
        }

        return new BaseResponse<>("success", "Classrooms fetched successfully", listClassroomResponse);

    }

    public BaseResponse<UpdateClassroomResponse> updateTeacher(UpdateClassroomRequest request, Integer id) {
        AuthenticatedUser authenticatedUser = SecurityUtil.getCurrentUser();
        if (authenticatedUser == null) {
            return new BaseResponse<>("error", "Invalid or expired token", null);
        }

        if (!authenticatedUser.getRole().equalsIgnoreCase("ADMIN")) {
            return new BaseResponse<>("error", "Invalid user access", null);
        }

        if (request.getName() == null){
            return new BaseResponse<>("error", "Class name is required", null);
        }

        if (request.getGradeLevel() == null){
            return new BaseResponse<>("error", "Grade level is required", null);
        }

        Classroom classroom = classroomRepository.findById(id);
        if (classroom == null) {
            return new BaseResponse<>("error", "id not found", null);
        }


        classroom.setId(authenticatedUser.getUserId());
        classroom.setName(request.getName());
        classroom.setGradeLevel(request.getGradeLevel());

        classroomRepository.updateClassroom(classroom);

        UpdateClassroomResponse updateClassroomResponse = new UpdateClassroomResponse();
        updateClassroomResponse.setId(classroom.getId());
        updateClassroomResponse.setName(classroom.getName());
        updateClassroomResponse.setGradeLevel(classroom.getGradeLevel());

        return new BaseResponse<>("success", "Classroom updated successfully", updateClassroomResponse);
    }

    public BaseResponse<DeleteClassroomResponse> deleteClassroom(Integer id) {
        AuthenticatedUser authenticatedUser = SecurityUtil.getCurrentUser();
        if (authenticatedUser == null) {
            return new BaseResponse<>("error", "Invalid or expired token", null);
        }

        if (!authenticatedUser.getRole().equalsIgnoreCase("ADMIN")) {
            return new BaseResponse<>("error", "Invalid user access", null);
        }


        boolean existById = classroomRepository.existById(id);
        if (!existById){
            return new BaseResponse<>("error", "Id not found", null);
        }

        classroomRepository.deleteClassroom(id);

        DeleteClassroomResponse deleteClassroomResponse = new DeleteClassroomResponse();
        deleteClassroomResponse.setId(id);

        return new BaseResponse<>("success", "Classroom deleted successfully", deleteClassroomResponse);
    }

}
