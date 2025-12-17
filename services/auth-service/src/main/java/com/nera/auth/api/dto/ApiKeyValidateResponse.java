package com.nera.auth.api.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiKeyValidateResponse {

    private Boolean valid;
    private String deviceId;
    private String companyId;
    private String error;
}