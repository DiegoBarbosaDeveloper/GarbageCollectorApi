package co.edu.ustavillavo.garbage_collector.mapper;

import co.edu.ustavillavo.garbage_collector.dto.request.RecyclingPlantRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.RecyclingPlantResponse;
import co.edu.ustavillavo.garbage_collector.entity.RecyclingPlant;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RecyclingPlantMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "vehicles", ignore = true)
    RecyclingPlant toEntity(RecyclingPlantRequest request);

    RecyclingPlantResponse toResponse(RecyclingPlant entity);
}