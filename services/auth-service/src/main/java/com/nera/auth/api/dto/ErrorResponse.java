package com.nera.auth.api.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

    private String message;
    private String error;
    private Long timestamp;

    public ErrorResponse(String message) {
        this.message = message;
        this.error = message;
        this.timestamp = System.currentTimeMillis();
    }
}

