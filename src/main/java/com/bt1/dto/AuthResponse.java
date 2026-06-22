package com.bt1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String accessToken;
    private String refreshToken; // Refresh token can be added later if needed, but per requirements we return it
}
