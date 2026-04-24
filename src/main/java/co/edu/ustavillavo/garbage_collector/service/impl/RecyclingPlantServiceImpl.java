package co.edu.ustavillavo.garbage_collector.service.impl;

import co.edu.ustavillavo.garbage_collector.dto.request.RecyclingPlantRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.RecyclingPlantResponse;
import co.edu.ustavillavo.garbage_collector.entity.RecyclingPlant;
import co.edu.ustavillavo.garbage_collector.mapper.RecyclingPlantMapper;
import co.edu.ustavillavo.garbage_collector.repository.RecyclingPlantRepository;
import co.edu.ustavillavo.garbage_collector.service.RecyclingPlantService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RecyclingPlantServiceImpl implements RecyclingPlantService {

    private final RecyclingPlantRepository plantaRepository;
    private final RecyclingPlantMapper plantaMapper;

    @Override
    @Transactional
    public RecyclingPlantResponse create(RecyclingPlantRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo de planta es obligatorio");
        }

        String normalizedName = request.getName().trim().toLowerCase();
        if (plantaRepository.existsByName(normalizedName)) {
            throw new IllegalArgumentException("La planta ya existe");
        }

        RecyclingPlant saved = plantaRepository.save(RecyclingPlant.builder()
            .name(normalizedName)
            .address(request.getAddress().trim())
            .latitude(request.getLatitude())
            .longitude(request.getLongitude())
            .build());

        return plantaMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<RecyclingPlantResponse> findAll() {
        return plantaRepository.findAll().stream().map(plantaMapper::toResponse).toList();
    }
}