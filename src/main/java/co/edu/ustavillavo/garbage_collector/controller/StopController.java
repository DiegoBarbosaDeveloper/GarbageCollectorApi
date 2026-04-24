package co.edu.ustavillavo.garbage_collector.controller;

import co.edu.ustavillavo.garbage_collector.dto.request.StopRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ApiResponse;
import co.edu.ustavillavo.garbage_collector.dto.response.StopResponse;
import co.edu.ustavillavo.garbage_collector.service.StopService;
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
@RequestMapping("/api/stops")
@RequiredArgsConstructor
public class StopController {

    private final StopService stopService;

    @PostMapping
    public ResponseEntity<ApiResponse<StopResponse>> create(@Valid @RequestBody StopRequest request,
                                                            HttpServletRequest httpRequest) {
        StopResponse response = stopService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(
                "Parada creada",
                HttpStatus.CREATED.value(),
                response,
                httpRequest.getRequestURI()
        ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StopResponse>>> findAll(HttpServletRequest httpRequest) {
        return ResponseEntity.ok(ApiResponse.success(
                "Paradas consultadas",
                HttpStatus.OK.value(),
                stopService.findAll(),
                httpRequest.getRequestURI()
        ));
    }
}