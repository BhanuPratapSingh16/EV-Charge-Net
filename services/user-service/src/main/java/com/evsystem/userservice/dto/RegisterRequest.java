package com.evsystem.userservice.dto;

import com.evsystem.userservice.model.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Email is required")
    @Email(message = "Please enter valid email")
    private String emailId;

    @NotBlank(message = "Name cannot be empty")
    private String fullName;

    @Size(min = 8, max = 20)
    private String password;

    private UserRole role;
}
