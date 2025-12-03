package com.buntyEcom_BE.buntyEcom_BE.controller;

import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.AuthResponseDTO;
import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.LoginRequestDTO;
import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.RegisterRequestDTO;
import com.buntyEcom_BE.buntyEcom_BE.service.IAuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final IAuthService iAuthServie;

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> registerUser(@Valid @RequestBody RegisterRequestDTO registerRequestDTO) {
        AuthResponseDTO authResponseDTO = iAuthServie.registerUser(registerRequestDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(authResponseDTO);

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> loginUser(@Valid @RequestBody LoginRequestDTO loginRequestDTO){
        AuthResponseDTO authResponseDTO=iAuthServie.loginUser(loginRequestDTO);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(authResponseDTO);
    }
}
