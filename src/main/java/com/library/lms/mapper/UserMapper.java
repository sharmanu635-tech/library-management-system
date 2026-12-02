package com.library.lms.mapper;

import com.library.lms.entity.UserEntity;
import com.library.lms.payload.UserResponseDTO;

public class UserMapper {

    private UserMapper() {
    }

    public static UserResponseDTO toResponse(UserEntity user) {
        return UserResponseDTO.builder()
                .userId(user.getUserId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .membershipStatus(user.getMembershipStatus().name())
                .build();
    }
}