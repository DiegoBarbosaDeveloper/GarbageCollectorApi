package co.edu.ustavillavo.garbage_collector.service.impl;

import co.edu.ustavillavo.garbage_collector.dto.request.WasteRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.WasteResponse;
import co.edu.ustavillavo.garbage_collector.entity.Waste;
import co.edu.ustavillavo.garbage_collector.mapper.WasteMapper;
import co.edu.ustavillavo.garbage_collector.repository.WasteRepository;
import co.edu.ustavillavo.garbage_collector.service.WasteService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class WasteServiceImpl implements WasteService {

    private final WasteRepository residuoRepository;
    private final WasteMapper residuoMapper;

    @Override
    @Transactional
    public WasteResponse create(WasteRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("El cuerpo de residuo es obligatorio");
        }

        String normalizedName = request.getName().trim().toLowerCase();
        if (residuoRepository.existsByName(normalizedName)) {
            throw new IllegalArgumentException("El residuo ya existe");
        }

        Waste saved = residuoRepository.save(Waste.builder()
                .name(normalizedName)
                .categoria(request.getCategoria())
                .description(request.getDescription())
                .build());

        return residuoMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WasteResponse> findAll() {
        return residuoRepository.findAll().stream().map(residuoMapper::toResponse).toList();
    }
}