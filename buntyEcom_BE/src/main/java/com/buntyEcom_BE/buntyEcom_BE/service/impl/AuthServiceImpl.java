package com.buntyEcom_BE.buntyEcom_BE.service.impl;

import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.AuthResponseDTO;
import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.LoginRequestDTO;
import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.RegisterRequestDTO;
import com.buntyEcom_BE.buntyEcom_BE.entity.User;
import com.buntyEcom_BE.buntyEcom_BE.enums.Roles;
import com.buntyEcom_BE.buntyEcom_BE.exception.UserAlreadyExistsException;
import com.buntyEcom_BE.buntyEcom_BE.mapper.UserMapper;
import com.buntyEcom_BE.buntyEcom_BE.repository.UserRepository;
import com.buntyEcom_BE.buntyEcom_BE.security.service.JwtService;
import com.buntyEcom_BE.buntyEcom_BE.service.IAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements IAuthService {
    private final UserRepository userRepository;

    private final JwtService jwtService;

    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponseDTO registerUser(RegisterRequestDTO registerRequestDTO) {
        Optional<User> userOptional = userRepository.findByEmail(registerRequestDTO.getEmail());
        if (userOptional.isPresent()) {
            throw new UserAlreadyExistsException("Email already in use " + registerRequestDTO.getEmail());
        }

        User user = UserMapper.mapToUser(registerRequestDTO, new User());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRole(Roles.USER);
        user.setEnabled(true);

        userRepository.save(user);

        String token = jwtService.generateToken(user);

        return new AuthResponseDTO(token, user.getId(), user.getRole().name());
    }

    @Override
    public AuthResponseDTO loginUser(LoginRequestDTO loginRequestDTO) {
        User user=userRepository.findByEmail(loginRequestDTO.getEmail()).orElseThrow(
                ()->new UsernameNotFoundException("Invalid Email/Password "+loginRequestDTO.getEmail())
        );
       if(!passwordEncoder.matches(loginRequestDTO.getPassword(), user.getPassword())){
            throw new UsernameNotFoundException("Invalid Email/Password "+loginRequestDTO.getEmail());
        }

        userRepository.save(user);

        String token = jwtService.generateToken(user);

        return new AuthResponseDTO(token, user.getId(), user.getRole().name());



    }
}

