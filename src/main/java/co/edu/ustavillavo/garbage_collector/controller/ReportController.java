package co.edu.ustavillavo.garbage_collector.controller;

import co.edu.ustavillavo.garbage_collector.dto.request.ReportRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ApiResponse;
import co.edu.ustavillavo.garbage_collector.dto.response.ReportResponse;
import co.edu.ustavillavo.garbage_collector.service.ReportService;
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
@RequestMapping("/api/reportes")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reporteService;

    @PostMapping
    public ResponseEntity<ApiResponse<ReportResponse>> create(@Valid @RequestBody ReportRequest request,
                                                               HttpServletRequest httpRequest) {
        ReportResponse response = reporteService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(
                "Reporte creado",
                HttpStatus.CREATED.value(),
                response,
                httpRequest.getRequestURI()
        ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ReportResponse>>> findAll(HttpServletRequest httpRequest) {
        return ResponseEntity.ok(ApiResponse.success(
                "Reportes consultados",
                HttpStatus.OK.value(),
                reporteService.findAll(),
                httpRequest.getRequestURI()
        ));
    }
}