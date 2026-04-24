package co.edu.ustavillavo.garbage_collector.controller;

import co.edu.ustavillavo.garbage_collector.dto.request.WasteRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ApiResponse;
import co.edu.ustavillavo.garbage_collector.dto.response.WasteResponse;
import co.edu.ustavillavo.garbage_collector.service.WasteService;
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
@RequestMapping("/api/residuos")
@RequiredArgsConstructor
public class WasteController {

    private final WasteService residuoService;

    @PostMapping
    public ResponseEntity<ApiResponse<WasteResponse>> create(@Valid @RequestBody WasteRequest request,
                                                               HttpServletRequest httpRequest) {
        WasteResponse response = residuoService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(
                "Residuo creado",
                HttpStatus.CREATED.value(),
                response,
                httpRequest.getRequestURI()
        ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<WasteResponse>>> findAll(HttpServletRequest httpRequest) {
        return ResponseEntity.ok(ApiResponse.success(
                "Residuos consultados",
                HttpStatus.OK.value(),
                residuoService.findAll(),
                httpRequest.getRequestURI()
        ));
    }
}