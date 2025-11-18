package com.school.attendance.user;


import com.school.attendance.dto.response.BaseResponse;
import com.school.attendance.user.dto.response.UserProfileResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/mee")
    public ResponseEntity<BaseResponse<UserProfileResponse>> profile(){
        BaseResponse<UserProfileResponse> response = userService.profile();
        return ResponseEntity.ok(response);
    }
}
