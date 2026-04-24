package co.edu.ustavillavo.garbage_collector.controller;

import co.edu.ustavillavo.garbage_collector.dto.response.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/public")
    public ResponseEntity<ApiResponse<Map<String, String>>> publicEndpoint(HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                "Endpoint publico",
                HttpStatus.OK.value(),
                Map.of("message", "Endpoint publico: ideal para login o recursos sin autenticacion"),
                request.getRequestURI()
        ));
    }

    @GetMapping("/user")
    public ResponseEntity<ApiResponse<Map<String, String>>> userEndpoint(HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                "Endpoint autenticado",
                HttpStatus.OK.value(),
                Map.of("message", "Endpoint protegido para usuarios autenticados"),
                request.getRequestURI()
        ));
    }

    @GetMapping("/admin")
    public ResponseEntity<ApiResponse<Map<String, String>>> adminEndpoint(HttpServletRequest request) {
        return ResponseEntity.ok(ApiResponse.success(
                "Endpoint SYSADMIN",
                HttpStatus.OK.value(),
                Map.of("message", "Endpoint protegido para rol SYSADMIN"),
                request.getRequestURI()
        ));
    }
}