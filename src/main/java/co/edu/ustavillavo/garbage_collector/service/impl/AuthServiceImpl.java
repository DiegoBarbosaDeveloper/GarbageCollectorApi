package co.edu.ustavillavo.garbage_collector.service.impl;

import co.edu.ustavillavo.garbage_collector.dto.request.LoginRequest;
import co.edu.ustavillavo.garbage_collector.dto.request.RegisterRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.AuthResponse;
import co.edu.ustavillavo.garbage_collector.entity.User;
import co.edu.ustavillavo.garbage_collector.enums.UserRole;
import co.edu.ustavillavo.garbage_collector.mapper.UserMapper;
import co.edu.ustavillavo.garbage_collector.repository.UserRepository;
import co.edu.ustavillavo.garbage_collector.security.JwtTokenService;
import co.edu.ustavillavo.garbage_collector.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final JwtTokenService jwtTokenService;

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo de registro es obligatorio");
        }
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("El username ya esta en uso");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("El email ya esta en uso");
        }

        User savedUser = userRepository.save(User.builder()
                .username(request.getUsername().trim())
                .email(request.getEmail().trim().toLowerCase())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(UserRole.CITIZEN)
                .build());

        AuthResponse response = userMapper.toAuthResponse(savedUser);
        response.setMessage("Registro exitoso");
        response.setToken(jwtTokenService.generateToken(savedUser));
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo de login es obligatorio");
        }

        User user = userRepository.findByUsernameOrEmail(request.getUsernameOrEmail(), request.getUsernameOrEmail())
                .orElseThrow(() -> new IllegalArgumentException("Credenciales invalidas"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Credenciales invalidas");
        }

        AuthResponse response = userMapper.toAuthResponse(user);
        response.setMessage("Login correcto");
        response.setToken(jwtTokenService.generateToken(user));
        return response;
    }
}