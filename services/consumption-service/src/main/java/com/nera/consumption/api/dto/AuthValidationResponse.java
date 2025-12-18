package com.nera.consumption.api.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthValidationResponse {
    private Boolean valid;
    private String deviceId;
    private String companyId;
    private String error;
}
