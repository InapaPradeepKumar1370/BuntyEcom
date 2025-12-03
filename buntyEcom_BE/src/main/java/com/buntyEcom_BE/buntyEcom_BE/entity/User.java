package com.buntyEcom_BE.buntyEcom_BE.entity;

import com.buntyEcom_BE.buntyEcom_BE.enums.Roles;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User extends BasicAuth {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String gender;
    private String password;
    @Enumerated(EnumType.STRING)
    private Roles role;
    private boolean enabled;
}
