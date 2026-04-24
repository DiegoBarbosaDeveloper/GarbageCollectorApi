package co.edu.ustavillavo.garbage_collector.mapper;

import co.edu.ustavillavo.garbage_collector.dto.response.RouteResponse;
import co.edu.ustavillavo.garbage_collector.entity.Route;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = StopMapper.class)
public interface RouteMapper {

    RouteResponse toResponse(Route route);
}