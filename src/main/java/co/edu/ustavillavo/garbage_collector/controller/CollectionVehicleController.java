package co.edu.ustavillavo.garbage_collector.controller;

import co.edu.ustavillavo.garbage_collector.dto.request.CollectionVehicleRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ApiResponse;
import co.edu.ustavillavo.garbage_collector.dto.response.CollectionVehicleResponse;
import co.edu.ustavillavo.garbage_collector.service.CollectionVehicleService;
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
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class CollectionVehicleController {

    private final CollectionVehicleService collectionVehicleService;

    @PostMapping
    public ResponseEntity<ApiResponse<CollectionVehicleResponse>> create(@Valid @RequestBody CollectionVehicleRequest request,
                                                                         HttpServletRequest httpRequest) {
        CollectionVehicleResponse response = collectionVehicleService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(
                "Vehiculo creado",
                HttpStatus.CREATED.value(),
                response,
                httpRequest.getRequestURI()
        ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CollectionVehicleResponse>>> findAll(HttpServletRequest httpRequest) {
        return ResponseEntity.ok(ApiResponse.success(
                "Vehiculos consultados",
                HttpStatus.OK.value(),
                collectionVehicleService.findAll(),
                httpRequest.getRequestURI()
        ));
    }
}