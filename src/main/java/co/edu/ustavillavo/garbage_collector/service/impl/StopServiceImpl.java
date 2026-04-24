package co.edu.ustavillavo.garbage_collector.service.impl;

import co.edu.ustavillavo.garbage_collector.dto.request.StopRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.StopResponse;
import co.edu.ustavillavo.garbage_collector.entity.Stop;
import co.edu.ustavillavo.garbage_collector.mapper.StopMapper;
import co.edu.ustavillavo.garbage_collector.repository.StopRepository;
import co.edu.ustavillavo.garbage_collector.service.StopService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StopServiceImpl implements StopService {

    private final StopRepository stopRepository;
    private final StopMapper stopMapper;

    @Override
    @Transactional
    public StopResponse create(StopRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo de parada es obligatorio");
        }
        validateCoordinates(request.getLatitude(), request.getLongitude());

        Stop savedStop = stopRepository.save(stopMapper.toEntity(request));
        return stopMapper.toResponse(savedStop);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StopResponse> findAll() {
        return stopRepository.findAll().stream().map(stopMapper::toResponse).toList();
    }

    private void validateCoordinates(Double latitude, Double longitude) {
        if (latitude == null || latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("La latitud debe estar entre -90 y 90");
        }
        if (longitude == null || longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("La longitud debe estar entre -180 y 180");
        }
    }
}