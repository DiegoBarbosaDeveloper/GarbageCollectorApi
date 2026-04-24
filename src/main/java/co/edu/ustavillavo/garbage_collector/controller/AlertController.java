package co.edu.ustavillavo.garbage_collector.controller;

import co.edu.ustavillavo.garbage_collector.dto.request.AlertRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.AlertResponse;
import co.edu.ustavillavo.garbage_collector.dto.response.ApiResponse;
import co.edu.ustavillavo.garbage_collector.service.AlertService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/alertas")
@RequiredArgsConstructor
public class AlertController {

    private final AlertService alertaService;

    @PostMapping
    public ResponseEntity<ApiResponse<AlertResponse>> create(@Valid @RequestBody AlertRequest request,
                                                             HttpServletRequest httpRequest) {
        AlertResponse response = alertaService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(
                "Alerta creada",
                HttpStatus.CREATED.value(),
                response,
                httpRequest.getRequestURI()
        ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AlertResponse>>> findAll(HttpServletRequest httpRequest) {
        return ResponseEntity.ok(ApiResponse.success(
                "Alertas consultadas",
                HttpStatus.OK.value(),
                alertaService.findAll(),
                httpRequest.getRequestURI()
        ));
    }
}