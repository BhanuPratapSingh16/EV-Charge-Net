package com.evsystem.userservice.security;

import com.evsystem.userservice.model.User;
import com.evsystem.userservice.model.UserRole;
import lombok.Getter;
import org.springframework.security.core.userdetails.UserDetails;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.UUID;

public class CustomUserDetails implements UserDetails {
    private final String emailId;
    private final String password;
    @Getter
    private String fullName;
    @Getter
    private LocalDateTime createdAt;
    @Getter
    private UUID id;
    @Getter
    private UserRole role;

    public CustomUserDetails(User user){
        this.emailId = user.getEmailId();
        this.password = user.getPassword();
        this.id = user.getId();
        this.fullName = user.getFullName();
        this.createdAt = user.getCreatedAt();
        this.role = user.getRole();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.emptyList();
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return emailId;
    }

}
