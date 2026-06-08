package com.fooddelivery.user_service.service;

import com.fooddelivery.user_service.dto.*;
import java.util.List;

public interface UserService {

    UserResponseDTO registerUser(UserRequestDTO requestDTO);

    UserResponseDTO getUserById(Long id);

    List<UserResponseDTO> getAllUsers();

    void deleteUser(Long id);

    LoginResponseDTO login(LoginRequestDTO requestDTO);
}