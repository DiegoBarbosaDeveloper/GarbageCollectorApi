package co.edu.ustavillavo.garbage_collector.mapper;

import co.edu.ustavillavo.garbage_collector.dto.request.WasteRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.WasteResponse;
import co.edu.ustavillavo.garbage_collector.entity.Waste;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WasteMapper {

    @Mapping(target = "id", ignore = true)
    Waste toEntity(WasteRequest request);

    WasteResponse toResponse(Waste entity);
}