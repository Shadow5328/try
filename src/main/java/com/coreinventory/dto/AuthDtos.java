package com.coreinventory.dto;

import com.coreinventory.model.entity.Role;
import lombok.Data;

public class AuthDtos {
    @Data
    public static class SignupRequest { private String name; private String email; private String password; private Role role; }
    @Data
    public static class LoginRequest { private String email; private String password; }
    @Data
    public static class ForgotPasswordRequest { private String email; }
    @Data
    public static class ResetPasswordRequest { private String email; private String otp; private String newPassword; }
    @Data
    public static class AuthResponse { private String token; private String email; private String role; }
}
