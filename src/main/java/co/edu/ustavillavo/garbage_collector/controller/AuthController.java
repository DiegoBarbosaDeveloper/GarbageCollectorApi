package co.edu.ustavillavo.garbage_collector.controller;

import co.edu.ustavillavo.garbage_collector.dto.request.LoginRequest;
import co.edu.ustavillavo.garbage_collector.dto.request.RegisterRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ApiResponse;
import co.edu.ustavillavo.garbage_collector.dto.response.AuthResponse;
import co.edu.ustavillavo.garbage_collector.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request,
                                                              HttpServletRequest httpRequest) {
        AuthResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(
                "Registro exitoso",
                HttpStatus.CREATED.value(),
                response,
                httpRequest.getRequestURI()
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request,
                                                           HttpServletRequest httpRequest) {
        try {
            AuthResponse response = authService.login(request);
            return ResponseEntity.ok(ApiResponse.success(
                    "Login correcto",
                    HttpStatus.OK.value(),
                    response,
                    httpRequest.getRequestURI()
            ));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.error(
                            "No autorizado",
                            HttpStatus.UNAUTHORIZED.value(),
                            java.util.List.of(ex.getMessage()),
                            httpRequest.getRequestURI()
                    ));
        }
    }
}