package co.edu.ustavillavo.garbage_collector.service.impl;

import co.edu.ustavillavo.garbage_collector.dto.request.ReportRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ReportResponse;
import co.edu.ustavillavo.garbage_collector.entity.CollectionVehicle;
import co.edu.ustavillavo.garbage_collector.entity.Report;
import co.edu.ustavillavo.garbage_collector.entity.Waste;
import co.edu.ustavillavo.garbage_collector.entity.Route;
import co.edu.ustavillavo.garbage_collector.entity.User;
import co.edu.ustavillavo.garbage_collector.enums.UserRole;
import co.edu.ustavillavo.garbage_collector.mapper.ReportMapper;
import co.edu.ustavillavo.garbage_collector.repository.CollectionVehicleRepository;
import co.edu.ustavillavo.garbage_collector.repository.ReportRepository;
import co.edu.ustavillavo.garbage_collector.repository.WasteRepository;
import co.edu.ustavillavo.garbage_collector.repository.RouteRepository;
import co.edu.ustavillavo.garbage_collector.repository.UserRepository;
import co.edu.ustavillavo.garbage_collector.service.ReportService;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final ReportRepository reporteRepository;
    private final UserRepository userRepository;
    private final RouteRepository routeRepository;
    private final CollectionVehicleRepository vehicleRepository;
    private final WasteRepository residuoRepository;
    private final ReportMapper reporteMapper;

    @Override
    @Transactional
    public ReportResponse create(ReportRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo del reporte es obligatorio");
        }

        User recycler = userRepository.findById(request.getRecyclerId())
                .orElseThrow(() -> new IllegalArgumentException("El reciclador no existe"));
        if (recycler.getRole() != UserRole.RECYCLER) {
            throw new IllegalArgumentException("El usuario debe tener rol RECYCLER");
        }

        Waste residuo = residuoRepository.findById(request.getResiduoId())
                .orElseThrow(() -> new IllegalArgumentException("El residuo no existe"));

        Route route = null;
        if (request.getRouteId() != null) {
            route = routeRepository.findById(request.getRouteId())
                    .orElseThrow(() -> new IllegalArgumentException("La ruta no existe"));
        }

        CollectionVehicle vehicle = null;
        if (request.getVehicleId() != null) {
            vehicle = vehicleRepository.findById(request.getVehicleId())
                    .orElseThrow(() -> new IllegalArgumentException("El vehiculo no existe"));
        }

        Report saved = reporteRepository.save(Report.builder()
                .recycler(recycler)
                .route(route)
                .vehicle(vehicle)
                .residuo(residuo)
                .quantity(request.getQuantity())
                .createdAt(LocalDateTime.now())
                .observations(request.getObservations())
                .build());

        return reporteMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReportResponse> findAll() {
        return reporteRepository.findAll().stream().map(reporteMapper::toResponse).toList();
    }
}