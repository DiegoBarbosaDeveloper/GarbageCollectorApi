package co.edu.ustavillavo.garbage_collector.service.impl;

import co.edu.ustavillavo.garbage_collector.dto.request.RouteRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.RouteResponse;
import co.edu.ustavillavo.garbage_collector.entity.Route;
import co.edu.ustavillavo.garbage_collector.entity.Stop;
import co.edu.ustavillavo.garbage_collector.mapper.RouteMapper;
import co.edu.ustavillavo.garbage_collector.repository.RouteRepository;
import co.edu.ustavillavo.garbage_collector.repository.StopRepository;
import co.edu.ustavillavo.garbage_collector.service.RouteService;
import java.util.HashSet;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RouteServiceImpl implements RouteService {

    private final RouteRepository routeRepository;
    private final StopRepository stopRepository;
    private final RouteMapper routeMapper;

    @Override
    @Transactional
    public RouteResponse create(RouteRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo de ruta es obligatorio");
        }
        if (request.getStopIds() == null || request.getStopIds().isEmpty()) {
            throw new IllegalArgumentException("La ruta debe tener al menos una parada");
        }
        if (request.getStopIds().size() != new HashSet<>(request.getStopIds()).size()) {
            throw new IllegalArgumentException("La lista de paradas no debe tener IDs duplicados");
        }

        List<Stop> stops = stopRepository.findAllById(request.getStopIds());
        if (stops.size() != request.getStopIds().size()) {
            throw new IllegalArgumentException("Una o mas paradas no existen");
        }

        Route savedRoute = routeRepository.save(Route.builder()
                .name(request.getName().trim())
                .stops(stops)
                .build());

        return routeMapper.toResponse(savedRoute);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RouteResponse> findAll() {
        return routeRepository.findAll().stream().map(routeMapper::toResponse).toList();
    }
}