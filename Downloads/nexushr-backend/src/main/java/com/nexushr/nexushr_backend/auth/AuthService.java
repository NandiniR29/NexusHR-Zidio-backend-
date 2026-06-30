package com.nexushr.nexushr_backend.auth;

public interface AuthService {

    String register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

}