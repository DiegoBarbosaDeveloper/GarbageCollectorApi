package co.edu.ustavillavo.garbage_collector.service;

import co.edu.ustavillavo.garbage_collector.dto.request.LoginRequest;
import co.edu.ustavillavo.garbage_collector.dto.request.RegisterRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}