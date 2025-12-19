package com.nera.auth.api.dto;

import com.nera.auth.domain.enums.Role;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

    private String id;
    private String email;
    private String firstName;
    private String lastName;
    private String fullName;
    private String companyId;
    private String companyName;
    private Role role;
    private String apiKey;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime lastLogin;
}