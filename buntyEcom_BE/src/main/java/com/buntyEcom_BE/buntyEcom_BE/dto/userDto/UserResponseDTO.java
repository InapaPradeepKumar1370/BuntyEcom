package com.buntyEcom_BE.buntyEcom_BE.dto.userDto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String gender;
    @Enumerated(EnumType.STRING)
    private String role;
    private LocalDateTime createdAt;
}
