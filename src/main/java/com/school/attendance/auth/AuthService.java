package com.school.attendance.auth;

import com.school.attendance.auth.model.Users;
import com.school.attendance.auth.dto.request.LoginRequest;
import com.school.attendance.auth.dto.request.RegisterRequest;
import com.school.attendance.utils.BaseResponse;
import com.school.attendance.auth.dto.response.LoginResponse;
import com.school.attendance.auth.dto.response.RegisterResponse;
import com.school.attendance.utils.JwtUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Service
public class AuthService {

    private final AuthRepository authRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
    private final JwtUtils jwtUtils;


    public AuthService(AuthRepository authRepository, JwtUtils jwtUtils) {
        this.authRepository = authRepository;
        this.jwtUtils = jwtUtils;
    }

    public BaseResponse<RegisterResponse> register(RegisterRequest request) {
        if (request.getEmail() == null || request.getPassword() == null || request.getRole() == null) {
            return new BaseResponse<>("error", "email, password, role are required", null);
        }

        try {
            Users existing = authRepository.findByUsername(request.getUsername());
            Users email = authRepository.findByEmail(request.getEmail());
            if (existing != null) {
                return new BaseResponse<>("error", "username already taken", null);
            }
            if (email != null) {
                return new BaseResponse<>("error", "email already taken", null);
            }
        } catch (Exception ignore) {
            return new BaseResponse<>("error", "Something wrong", null);
        }

        Users newUser = new Users();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail().toLowerCase());
        newUser.setPassword(bCryptPasswordEncoder.encode(request.getPassword()));
        newUser.setRole(request.getRole().toUpperCase());
        newUser.setCreatedAt(Timestamp.valueOf(LocalDateTime.now()));
        newUser.setUpdatedAt(Timestamp.valueOf(LocalDateTime.now()));
        newUser.setIsDeleted(0);
        int result = authRepository.register(newUser);
        if (result > 0) {
            RegisterResponse response = new RegisterResponse(
                    newUser.getId(),
                    newUser.getUsername(),
                    newUser.getEmail()
            );

            return new BaseResponse<>("success", "User registered successfully", response);
        } else {
            return new BaseResponse<>("error", "Register failed", null);
        }

    }

    public BaseResponse<LoginResponse> login(LoginRequest request) {
        if (request.getEmail() == null || request.getPassword() == null) {
            return new BaseResponse<>("error", "email, password are required", null);
        }

        Users existing = authRepository.findByEmail(request.getEmail());

        if(existing == null){
            return new BaseResponse<>("error", "User not found", null);
        }

        if (request.getEmail() != null && bCryptPasswordEncoder.matches(request.getPassword(), existing.getPassword())) {
            String token = jwtUtils.generateToken(existing.getId(), existing.getEmail(), existing.getRole(), existing.getUsername());
            LoginResponse loginResponse = new LoginResponse();
            loginResponse.setToken(token);
            return new BaseResponse<>("success", "User login successfully", loginResponse);
        } else {
            return new BaseResponse<>("error", "Login failed", null);
        }
    }
}
