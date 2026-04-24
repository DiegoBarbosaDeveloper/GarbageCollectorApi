package co.edu.ustavillavo.garbage_collector.service.impl;

import co.edu.ustavillavo.garbage_collector.dto.request.CollectionVehicleRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.CollectionVehicleResponse;
import co.edu.ustavillavo.garbage_collector.entity.CollectionVehicle;
import co.edu.ustavillavo.garbage_collector.entity.Route;
import co.edu.ustavillavo.garbage_collector.entity.RecyclingPlant;
import co.edu.ustavillavo.garbage_collector.entity.User;
import co.edu.ustavillavo.garbage_collector.enums.UserRole;
import co.edu.ustavillavo.garbage_collector.mapper.CollectionVehicleMapper;
import co.edu.ustavillavo.garbage_collector.repository.CollectionVehicleRepository;
import co.edu.ustavillavo.garbage_collector.repository.RecyclingPlantRepository;
import co.edu.ustavillavo.garbage_collector.repository.RouteRepository;
import co.edu.ustavillavo.garbage_collector.repository.UserRepository;
import co.edu.ustavillavo.garbage_collector.service.CollectionVehicleService;
import java.util.HashSet;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CollectionVehicleServiceImpl implements CollectionVehicleService {

    private final CollectionVehicleRepository vehicleRepository;
    private final RecyclingPlantRepository plantaRepository;
    private final UserRepository userRepository;
    private final RouteRepository routeRepository;
    private final CollectionVehicleMapper vehicleMapper;

    @Override
    @Transactional
    public CollectionVehicleResponse create(CollectionVehicleRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo de vehiculo es obligatorio");
        }
        if (vehicleRepository.existsByPlate(request.getPlate().trim().toUpperCase())) {
            throw new IllegalArgumentException("La placa ya existe");
        }
        if (request.getRecyclerIds().size() != new HashSet<>(request.getRecyclerIds()).size()) {
            throw new IllegalArgumentException("La lista de recicladores no debe tener IDs duplicados");
        }
        if (request.getRouteIds().size() != new HashSet<>(request.getRouteIds()).size()) {
            throw new IllegalArgumentException("La lista de rutas no debe tener IDs duplicados");
        }

        RecyclingPlant planta = plantaRepository.findById(request.getPlantaAprovechamientoId())
            .orElseThrow(() -> new IllegalArgumentException("La planta de aprovechamiento no existe"));

        List<User> recyclers = userRepository.findAllById(request.getRecyclerIds());
        if (recyclers.size() != request.getRecyclerIds().size()) {
            throw new IllegalArgumentException("Uno o mas recicladores no existen");
        }
        boolean allRecyclers = recyclers.stream().allMatch(user -> user.getRole() == UserRole.RECYCLER);
        if (!allRecyclers) {
            throw new IllegalArgumentException("Todos los usuarios en recyclers deben tener rol RECYCLER");
        }

        List<Route> routes = routeRepository.findAllById(request.getRouteIds());
        if (routes.size() != request.getRouteIds().size()) {
            throw new IllegalArgumentException("Una o mas rutas no existen");
        }

        CollectionVehicle saved = vehicleRepository.save(CollectionVehicle.builder()
                .plate(request.getPlate().trim().toUpperCase())
                .capacity(request.getCapacity())
            .plantaAprovechamiento(planta)
                .recyclers(recyclers)
                .routes(routes)
                .build());

        return vehicleMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CollectionVehicleResponse> findAll() {
        return vehicleRepository.findAll().stream().map(vehicleMapper::toResponse).toList();
    }
}