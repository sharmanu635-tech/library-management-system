package com.library.lms.service.Interface;

import com.library.lms.exception.LibraryException;
import com.library.lms.payload.UserRequestDTO;
import com.library.lms.payload.UserResponseDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO registerUser(UserRequestDTO requestDTO) throws LibraryException;
    UserResponseDTO getUserById(Integer userId) throws LibraryException;
    List<UserResponseDTO> getAllUsers();
    UserResponseDTO updateUser(Integer userId, UserRequestDTO requestDTO, Integer requesterId) throws LibraryException;
}