package com.buntyEcom_BE.buntyEcom_BE.service;

import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.AuthResponseDTO;
import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.LoginRequestDTO;
import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.RegisterRequestDTO;
import jakarta.validation.Valid;

public interface IAuthService {
    AuthResponseDTO registerUser(@Valid RegisterRequestDTO registerRequestDTO);

    AuthResponseDTO loginUser(@Valid LoginRequestDTO loginRequestDTO);
}
