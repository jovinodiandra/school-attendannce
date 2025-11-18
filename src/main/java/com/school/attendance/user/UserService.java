package com.school.attendance.user;

import com.school.attendance.auth.model.Users;
import com.school.attendance.config.AuthenticatedUser;
import com.school.attendance.dto.response.BaseResponse;
import com.school.attendance.user.dto.response.UserProfileResponse;
import com.school.attendance.util.SecurityUtil;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public BaseResponse<UserProfileResponse> profile() {
        AuthenticatedUser authenticatedUser = SecurityUtil.getCurrentUser();
        if (authenticatedUser == null){
            return new BaseResponse<>("error", "User not found", null );
        }

        Users users = userRepository.findById(authenticatedUser.getUserId());
        if (users == null){
            return new BaseResponse<>("error", "user not found", null);
        }

        UserProfileResponse userProfileResponse = new UserProfileResponse();
        userProfileResponse.setId(users.getId());
        userProfileResponse.setUsername(users.getUsername());
        userProfileResponse.setEmail(users.getEmail());
        userProfileResponse.setRole(users.getRole());
        return new BaseResponse<>("success", "User profile", userProfileResponse);
    }
}
