package co.edu.ustavillavo.garbage_collector.service.impl;

import co.edu.ustavillavo.garbage_collector.dto.request.ScheduleRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ScheduleResponse;
import co.edu.ustavillavo.garbage_collector.entity.Route;
import co.edu.ustavillavo.garbage_collector.entity.Schedule;
import co.edu.ustavillavo.garbage_collector.mapper.ScheduleMapper;
import co.edu.ustavillavo.garbage_collector.repository.RouteRepository;
import co.edu.ustavillavo.garbage_collector.repository.ScheduleRepository;
import co.edu.ustavillavo.garbage_collector.service.ScheduleService;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository schenduleRepository;
    private final RouteRepository routeRepository;
    private final ScheduleMapper schenduleMapper;

    @Override
    @Transactional
    public ScheduleResponse create(ScheduleRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo de schendule es obligatorio");
        }
        if (request.getDepartureTimes().size() != new HashSet<>(request.getDepartureTimes()).size()) {
            throw new IllegalArgumentException("No se permiten horas de salida duplicadas");
        }

        Route route = routeRepository.findById(request.getRouteId())
                .orElseThrow(() -> new IllegalArgumentException("La ruta no existe"));

        List<LocalTime> departureTimes = request.getDepartureTimes().stream().sorted().toList();

        Schedule saved = schenduleRepository.save(Schedule.builder()
                .route(route)
                .departureTimes(departureTimes)
                .build());

        return schenduleMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ScheduleResponse> findAll() {
        return schenduleRepository.findAll().stream().map(schenduleMapper::toResponse).toList();
    }
}