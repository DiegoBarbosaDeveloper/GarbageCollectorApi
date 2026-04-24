package co.edu.ustavillavo.garbage_collector.controller;

import co.edu.ustavillavo.garbage_collector.dto.request.RecyclingPlantRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ApiResponse;
import co.edu.ustavillavo.garbage_collector.dto.response.RecyclingPlantResponse;
import co.edu.ustavillavo.garbage_collector.service.RecyclingPlantService;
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
@RequestMapping("/api/plantas")
@RequiredArgsConstructor
public class RecyclingPlantController {

    private final RecyclingPlantService plantaService;

    @PostMapping
    public ResponseEntity<ApiResponse<RecyclingPlantResponse>> create(@Valid @RequestBody RecyclingPlantRequest request,
                                                                             HttpServletRequest httpRequest) {
        RecyclingPlantResponse response = plantaService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(
                "Planta creada",
                HttpStatus.CREATED.value(),
                response,
                httpRequest.getRequestURI()
        ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RecyclingPlantResponse>>> findAll(HttpServletRequest httpRequest) {
        return ResponseEntity.ok(ApiResponse.success(
                "Plantas consultadas",
                HttpStatus.OK.value(),
                plantaService.findAll(),
                httpRequest.getRequestURI()
        ));
    }
}