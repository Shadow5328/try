package com.coreinventory.controller;

import com.coreinventory.dto.AuthDtos.*;
import com.coreinventory.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<Map<String,String>> signup(@RequestBody SignupRequest request) {
        authService.signup(request);
        return ResponseEntity.ok(Map.of("message", "Signup successful"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Map<String,String>> forgot(@RequestBody ForgotPasswordRequest request) {
        return ResponseEntity.ok(Map.of("otp", authService.forgotPassword(request)));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Map<String,String>> reset(@RequestBody ResetPasswordRequest request) {
        authService.resetPassword(request);
        return ResponseEntity.ok(Map.of("message", "Password reset successful"));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String,String>> logout() {
        return ResponseEntity.ok(Map.of("message", "Logout handled client-side by dropping JWT"));
    }
}
