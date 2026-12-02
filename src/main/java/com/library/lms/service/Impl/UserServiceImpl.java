package com.library.lms.service.Impl;

import com.library.lms.entity.UserEntity;
import com.library.lms.enums.MembershipStatusEnums;
import com.library.lms.exception.LibraryException;
import com.library.lms.mapper.UserMapper;
import com.library.lms.payload.UserRequestDTO;
import com.library.lms.payload.UserResponseDTO;
import com.library.lms.repository.UserRepository;
import com.library.lms.service.Interface.UserService;
import com.library.lms.util.GenericExceptions;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserResponseDTO registerUser(UserRequestDTO requestDTO) throws LibraryException {
        if (userRepository.existsByEmail(requestDTO.getEmail())) {
            throw GenericExceptions.emailAlreadyExists(requestDTO.getEmail());
        }

        UserEntity user = UserEntity.builder()
                .name(requestDTO.getName())
                .email(requestDTO.getEmail())
                .phone(requestDTO.getPhone())
                .membershipStatus(MembershipStatusEnums.ACTIVE)
                .build();

        UserEntity saved = userRepository.save(user);
        return UserMapper.toResponse(saved);
    }

    @Override
    public UserResponseDTO getUserById(Integer userId) throws LibraryException {
        UserEntity user = findUserOrThrow(userId);
        return UserMapper.toResponse(user);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public UserResponseDTO updateUser(Integer userId, UserRequestDTO requestDTO, Integer requesterId) throws LibraryException {
        UserEntity user = findUserOrThrow(userId);

        if (!user.getUserId().equals(requesterId)) {
            throw GenericExceptions.unauthorizedAccess("You are not allowed to update another user's profile");
        }

        if (!user.getEmail().equalsIgnoreCase(requestDTO.getEmail())
                && userRepository.existsByEmail(requestDTO.getEmail())) {
            throw GenericExceptions.emailAlreadyExists(requestDTO.getEmail());
        }

        user.setName(requestDTO.getName());
        user.setEmail(requestDTO.getEmail());
        user.setPhone(requestDTO.getPhone());

        UserEntity updated = userRepository.save(user);
        return UserMapper.toResponse(updated);
    }

    private UserEntity findUserOrThrow(Integer userId) throws LibraryException {
        return userRepository.findById(userId)
                .orElseThrow(() -> GenericExceptions.userNotFound(userId));
    }
}