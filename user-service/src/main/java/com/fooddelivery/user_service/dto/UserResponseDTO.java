package com.fooddelivery.user_service.dto;

import lombok.Data;

@Data
public class UserResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String role;

    // Notice: NO password field here!
}