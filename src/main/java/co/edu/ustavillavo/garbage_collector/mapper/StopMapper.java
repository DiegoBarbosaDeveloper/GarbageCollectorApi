package co.edu.ustavillavo.garbage_collector.mapper;

import co.edu.ustavillavo.garbage_collector.dto.request.StopRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.StopResponse;
import co.edu.ustavillavo.garbage_collector.entity.Stop;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StopMapper {

    @Mapping(target = "id", ignore = true)
    Stop toEntity(StopRequest request);

    StopResponse toResponse(Stop stop);
}