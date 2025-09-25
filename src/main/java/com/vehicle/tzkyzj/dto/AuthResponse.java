package com.vehicle.tzkyzj.dto;


import lombok.Data;
import com.vehicle.tzkyzj.entity.Role;

@Data
public class AuthResponse {
    private String token;
    private String username;
    private Role role;
    private String name;
    private String message;

    public AuthResponse() {}

    public AuthResponse(String token, String username, Role role, String name, String message) {
        this.token = token;
        this.username = username;
        this.role = role;
        this.name = name;
        this.message = message;
    }
}
