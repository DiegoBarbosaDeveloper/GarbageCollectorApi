package co.edu.ustavillavo.garbage_collector.service.impl;

import co.edu.ustavillavo.garbage_collector.dto.request.AlertRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.AlertResponse;
import co.edu.ustavillavo.garbage_collector.entity.Alert;
import co.edu.ustavillavo.garbage_collector.entity.Route;
import co.edu.ustavillavo.garbage_collector.entity.User;
import co.edu.ustavillavo.garbage_collector.mapper.AlertMapper;
import co.edu.ustavillavo.garbage_collector.repository.AlertRepository;
import co.edu.ustavillavo.garbage_collector.repository.RouteRepository;
import co.edu.ustavillavo.garbage_collector.repository.UserRepository;
import co.edu.ustavillavo.garbage_collector.service.AlertService;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AlertServiceImpl implements AlertService {

    private final AlertRepository alertaRepository;
    private final RouteRepository routeRepository;
    private final UserRepository userRepository;
    private final AlertMapper alertaMapper;

    @Override
    @Transactional
    public AlertResponse create(AlertRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo de alerta es obligatorio");
        }

        User reporter = userRepository.findById(request.getReporterId())
                .orElseThrow(() -> new IllegalArgumentException("El reportero no existe"));

        Route route = null;
        if (request.getRouteId() != null) {
            route = routeRepository.findById(request.getRouteId())
                    .orElseThrow(() -> new IllegalArgumentException("La ruta no existe"));
        }

        Alert saved = alertaRepository.save(Alert.builder()
                .title(request.getTitle().trim())
                .description(request.getDescription().trim())
                .type(request.getType().trim())
                .severity(request.getSeverity().trim())
                .status(request.getStatus().trim())
                .route(route)
                .reporter(reporter)
                .createdAt(LocalDateTime.now())
                .build());

        return alertaMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AlertResponse> findAll() {
        return alertaRepository.findAll().stream().map(alertaMapper::toResponse).toList();
    }
}