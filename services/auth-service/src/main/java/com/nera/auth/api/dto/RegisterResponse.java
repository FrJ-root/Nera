package com.nera.auth.api.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterResponse {

    private String id;
    private String email;
    private String companyId;
    private String token;
}