package com.evsystem.userservice.dto;

import com.evsystem.userservice.model.UserRole;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class RegisterResponse {
    private UUID id;
    private String emailId;
    private String fullName;
    private UserRole role;
    private LocalDateTime createdAt;
}
