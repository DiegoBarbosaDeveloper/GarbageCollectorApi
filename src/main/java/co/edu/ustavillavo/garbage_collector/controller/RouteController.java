package co.edu.ustavillavo.garbage_collector.controller;

import co.edu.ustavillavo.garbage_collector.dto.request.RouteRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ApiResponse;
import co.edu.ustavillavo.garbage_collector.dto.response.RouteResponse;
import co.edu.ustavillavo.garbage_collector.service.RouteService;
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
@RequestMapping("/api/routes")
@RequiredArgsConstructor
public class RouteController {

    private final RouteService routeService;

    @PostMapping
    public ResponseEntity<ApiResponse<RouteResponse>> create(@Valid @RequestBody RouteRequest request,
                                                             HttpServletRequest httpRequest) {
        RouteResponse response = routeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(
                "Ruta creada",
                HttpStatus.CREATED.value(),
                response,
                httpRequest.getRequestURI()
        ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RouteResponse>>> findAll(HttpServletRequest httpRequest) {
        return ResponseEntity.ok(ApiResponse.success(
                "Rutas consultadas",
                HttpStatus.OK.value(),
                routeService.findAll(),
                httpRequest.getRequestURI()
        ));
    }
}