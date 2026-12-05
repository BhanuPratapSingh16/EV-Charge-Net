package com.evsystem.userservice.service;

import com.evsystem.userservice.dto.*;
import com.evsystem.userservice.model.User;
import com.evsystem.userservice.model.UserRole;
import com.evsystem.userservice.repository.UserRepository;
import com.evsystem.userservice.security.CustomUserDetails;
import com.evsystem.userservice.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public RegisterResponse register(RegisterRequest request){
        if(userRepository.existsByEmailId(request.getEmailId())){
            throw new RuntimeException("User already exists with email id");
        }

        if(request.getRole() == UserRole.ADMIN){
            throw new RuntimeException("Invalid role");
        }

        User user = User.builder()
                .emailId(request.getEmailId())
                .fullName(request.getFullName())
                .createdAt(LocalDateTime.now())
                .role(request.getRole())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();
        User savedUser = userRepository.save(user);

        return RegisterResponse.builder()
                .id(savedUser.getId())
                .emailId(savedUser.getEmailId())
                .fullName(savedUser.getFullName())
                .role(savedUser.getRole())
                .createdAt(savedUser.getCreatedAt())
                .build();
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmailId(), request.getPassword()));

        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();

        String accessToken = jwtService.generateAccessToken(customUserDetails);
        String refreshToken = jwtService.generateRefreshToken(customUserDetails);

        return AuthResponse.builder()
                .id(customUserDetails.getId())
                .emailId(customUserDetails.getUsername())
                .fullName(customUserDetails.getFullName())
                .role(customUserDetails.getRole())
                .createdAt(customUserDetails.getCreatedAt())
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
}
