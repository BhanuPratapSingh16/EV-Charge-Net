package com.evsystem.userservice.service;

import com.evsystem.userservice.dto.LoginRequest;
import com.evsystem.userservice.dto.LoginResponse;
import com.evsystem.userservice.dto.RegisterRequest;
import com.evsystem.userservice.dto.RegisterResponse;
import com.evsystem.userservice.model.User;
import com.evsystem.userservice.model.UserRole;
import com.evsystem.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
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

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmailId(request.getEmailId()).orElseThrow(() -> new RuntimeException("User does not exist! Try signup!"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return LoginResponse.builder()
                .id(user.getId())
                .emailId(user.getEmailId())
                .fullName(user.getFullName())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
