package com.library.lms.controller;

import com.library.lms.exception.LibraryException;
import com.library.lms.payload.LibraryResponse;
import com.library.lms.payload.UserRequestDTO;
import com.library.lms.payload.UserResponseDTO;
import com.library.lms.service.Interface.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<LibraryResponse<UserResponseDTO>> registerUser(@Valid @RequestBody UserRequestDTO requestDTO) throws LibraryException {
        UserResponseDTO user = userService.registerUser(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(LibraryResponse.successResponse("USER_REGISTERED", user));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<LibraryResponse<UserResponseDTO>> getUserById(@PathVariable Integer userId) throws LibraryException {
        return ResponseEntity.ok(LibraryResponse.successResponse("USER_FETCHED", userService.getUserById(userId)));
    }

    @GetMapping
    public ResponseEntity<LibraryResponse<List<UserResponseDTO>>> getAllUsers() {
        return ResponseEntity.ok(LibraryResponse.successResponse("USERS_FETCHED", userService.getAllUsers()));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<LibraryResponse<UserResponseDTO>> updateUser(@PathVariable Integer userId,
                                                                       @Valid @RequestBody UserRequestDTO requestDTO,
                                                                       @RequestHeader("X-User-Id") Integer requesterId) throws LibraryException {
        UserResponseDTO user = userService.updateUser(userId, requestDTO, requesterId);
        return ResponseEntity.ok(LibraryResponse.successResponse("USER_UPDATED", user));
    }
}