package com.school.attendance.auth;

import com.school.attendance.auth.dto.request.LoginRequest;
import com.school.attendance.auth.dto.request.RegisterRequest;
import com.school.attendance.dto.response.BaseResponse;
import com.school.attendance.auth.dto.response.LoginResponse;
import com.school.attendance.auth.dto.response.RegisterResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<BaseResponse<RegisterResponse>> register(@RequestBody RegisterRequest request) {
        BaseResponse<RegisterResponse> response = authService.register(request);
       return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<BaseResponse<LoginResponse>> login(@RequestBody LoginRequest request) {
        BaseResponse<LoginResponse> response = authService.login(request);
        return ResponseEntity.ok(response);
    }
}
