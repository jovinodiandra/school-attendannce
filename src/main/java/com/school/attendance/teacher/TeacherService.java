package com.school.attendance.teacher;

import com.school.attendance.auth.model.Users;
import com.school.attendance.config.AuthenticatedUser;
import com.school.attendance.dto.response.BaseResponse;
import com.school.attendance.teacher.dto.request.AddTeacherRequest;
import com.school.attendance.teacher.dto.request.UpdateTeacherRequest;
import com.school.attendance.teacher.dto.response.DeleteTeacherResponse;
import com.school.attendance.teacher.dto.response.ListTeacherResponse;
import com.school.attendance.teacher.dto.response.AddTeacherResponse;
import com.school.attendance.teacher.dto.response.UpdateTeacherResponse;
import com.school.attendance.teacher.model.Teacher;
import com.school.attendance.user.UserRepository;
import com.school.attendance.util.SecurityUtil;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final UserRepository userRepository;


    public TeacherService(TeacherRepository teacherRepository, UserRepository userRepository) {
        this.teacherRepository = teacherRepository;
        this.userRepository = userRepository;
    }

    public BaseResponse<AddTeacherResponse> addTeacher(AddTeacherRequest request) {
        AuthenticatedUser authenticatedUser = SecurityUtil.getCurrentUser();
        if (authenticatedUser == null) {
            return new BaseResponse<>("Error", "Invalid or expired token", null);
        }

        if (!authenticatedUser.getRole().equalsIgnoreCase("ADMIN")) {
            return new BaseResponse<>("Error", "Invalid user access", null);
        }

        if (request.getName() == null || request.getName().isBlank()) {
            return new BaseResponse<>("Error", "name is required", null);
        }

        Users usersId = userRepository.findById(authenticatedUser.getUserId());
        if (usersId == null) {
            return new BaseResponse<>("Error", "User ID is required", null);
        }

        Teacher teacher = new Teacher();
        teacher.setName(request.getName());
        teacher.setUserId(usersId.getId());
        teacher.setSubject(request.getSubject());
        teacher.setPhone(request.getPhone());
        teacher.setHireDate(request.getHireDate());
        teacherRepository.addTeacher(teacher);

        AddTeacherResponse teacherResponse = new AddTeacherResponse();
        teacherResponse.setId(usersId.getId());
        teacherResponse.setName(teacher.getName());
        teacherResponse.setSubject(teacher.getSubject());

        return new BaseResponse<>("Success", "Teacher added successfully", teacherResponse);
    }

    public BaseResponse<ListTeacherResponse> listTeacher() {
        AuthenticatedUser authenticatedUser = SecurityUtil.getCurrentUser();

        if (authenticatedUser == null) {
            return new BaseResponse<>("Error", "Invalid or expired token", null);
        }

        if (!authenticatedUser.getRole().equalsIgnoreCase("ADMIN")) {
            return new BaseResponse<>("Error", "Invalid user access", null);
        }

        List<Teacher> teachers = teacherRepository.findAll();
        ListTeacherResponse listTeacherResponse = new ListTeacherResponse();
        for (Teacher teacher : teachers) {
            ListTeacherResponse.TeacherList listTeacher = new ListTeacherResponse.TeacherList();
            listTeacher.setId(teacher.getId());
            listTeacher.setName(teacher.getName());
            listTeacher.setSubject(teacher.getSubject());
            listTeacherResponse.getListTeacher().add(listTeacher);
        }
        return new BaseResponse<>("Success", "Teachers fetched successfully", listTeacherResponse);
    }

    public BaseResponse<UpdateTeacherResponse> updateTeacher(Integer id, UpdateTeacherRequest request) {
        AuthenticatedUser authenticatedUser = SecurityUtil.getCurrentUser();

        if (authenticatedUser == null) {
            return new BaseResponse<>("Error", "Invalid or expired token", null);
        }

        if (!authenticatedUser.getRole().equalsIgnoreCase("ADMIN")) {
            return new BaseResponse<>("Error", "Invalid user access", null);
        }

        if (request.getSubject() == null || request.getSubject().isBlank()) {
            return new BaseResponse<>("Error", "Subject is required", null);
        }

        if (request.getPhone() == null || request.getPhone().isBlank()) {
            return new BaseResponse<>("Error", "Phone is required", null);
        }

        if (request.getName() == null || request.getName().isBlank()) {
            return new BaseResponse<>("Error", "name is required", null);
        }

        Teacher teacher = teacherRepository.findById(id);
        if (teacher == null) {
            return new BaseResponse<>("Error", "Teacher not found", null);
        }

        teacher.setName(request.getName());
        teacher.setSubject(request.getSubject());
        teacher.setPhone(request.getPhone());

        teacherRepository.updateTeacher(teacher);

        UpdateTeacherResponse updateTeacherResponse = new UpdateTeacherResponse();
        updateTeacherResponse.setId(teacher.getId());
        updateTeacherResponse.setSubject(teacher.getSubject());
        updateTeacherResponse.setName(teacher.getName());

        return new BaseResponse<>("Success", "Teacher updated successfully", updateTeacherResponse);
    }

    public BaseResponse<DeleteTeacherResponse> deleteTeacher(Integer id){
        AuthenticatedUser authenticatedUser = SecurityUtil.getCurrentUser();

        if (authenticatedUser == null){
            return  new BaseResponse<>("Error", "Invalid or expired token", null);
        }

        if (!authenticatedUser.getRole().equalsIgnoreCase("ADMIN")){
            return  new BaseResponse<>("Error", "Invalid user access", null);
        }

        boolean idExist = teacherRepository.isIdExist(id);
        if (!idExist){
            return new BaseResponse<>("Error", "Teacher not found", null);
        }


        teacherRepository.deleteTeacher(id);

        DeleteTeacherResponse deleteTeacherResponse = new DeleteTeacherResponse();
        deleteTeacherResponse.setId(id);

        return new BaseResponse<>("Success", "Teacher deleted successfully", deleteTeacherResponse);
    }

}
