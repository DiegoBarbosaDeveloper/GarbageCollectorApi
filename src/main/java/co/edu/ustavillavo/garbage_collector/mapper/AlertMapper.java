package co.edu.ustavillavo.garbage_collector.mapper;

import co.edu.ustavillavo.garbage_collector.dto.request.AlertRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.AlertResponse;
import co.edu.ustavillavo.garbage_collector.entity.Alert;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserMapper.class, RouteMapper.class})
public interface AlertMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "route", ignore = true)
    @Mapping(target = "reporter", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Alert toEntity(AlertRequest request);

    AlertResponse toResponse(Alert entity);
}