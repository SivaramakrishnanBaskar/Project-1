package com.staynest.service;

import com.staynest.dto.request.UserRequestDto;
import com.staynest.dto.response.UserResponseDto;
import com.staynest.enums.UserStatus;
import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserRequestDto dto);
    UserResponseDto getUserById(Integer id);
    List<UserResponseDto> getAllUsers();
    UserResponseDto updateUserStatus(Integer id, UserStatus status);
    void deleteUser(Integer id);
}
