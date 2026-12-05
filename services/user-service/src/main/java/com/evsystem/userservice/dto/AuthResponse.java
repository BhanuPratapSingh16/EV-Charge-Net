package com.evsystem.userservice.dto;

import com.evsystem.userservice.model.UserRole;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class AuthResponse {
    private UUID id;
    private String emailId;
    private String accessToken;
    private String refreshToken;
    private String fullName;
    private LocalDateTime createdAt;
    private UserRole role;
}
