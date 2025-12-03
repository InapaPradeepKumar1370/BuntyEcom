package com.buntyEcom_BE.buntyEcom_BE.mapper;

import com.buntyEcom_BE.buntyEcom_BE.dto.authDto.RegisterRequestDTO;
import com.buntyEcom_BE.buntyEcom_BE.entity.User;

public class UserMapper {
    public static User mapToUser(RegisterRequestDTO registerRequestDTO, User user) {
        user.setName(registerRequestDTO.getName());
        user.setEmail(registerRequestDTO.getEmail());
        user.setPhoneNumber(registerRequestDTO.getPhoneNumber());
        user.setGender(registerRequestDTO.getGender());
        user.setPassword(registerRequestDTO.getPassword());

        return user;
    }
}
