package com.buntyEcom_BE.buntyEcom_BE.dto.authDto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class AuthResponseDTO {
    private String token;
    private Long userId;
    private String role;
}
