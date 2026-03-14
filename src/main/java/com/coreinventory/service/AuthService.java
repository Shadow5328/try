package com.coreinventory.service;

import com.coreinventory.dto.AuthDtos.*;

public interface AuthService {
    void signup(SignupRequest request);
    AuthResponse login(LoginRequest request);
    String forgotPassword(ForgotPasswordRequest request);
    void resetPassword(ResetPasswordRequest request);
}
