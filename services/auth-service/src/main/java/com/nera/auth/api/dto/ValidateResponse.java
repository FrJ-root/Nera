package com.nera.auth.api.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ValidateResponse {

    private Boolean valid;
    private String userId;
    private String companyId;
    private String role;
    private String error;
}