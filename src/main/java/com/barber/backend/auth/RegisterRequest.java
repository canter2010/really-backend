package com.barber.backend.auth;

import com.barber.backend.user.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    private String username;
    private String password;
    private String name;
    private String ci;
    private long telefono;
    private String email;
    private Role role;
}
