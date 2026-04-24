package co.edu.ustavillavo.garbage_collector.mapper;

import co.edu.ustavillavo.garbage_collector.dto.response.ReportResponse;
import co.edu.ustavillavo.garbage_collector.entity.Report;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {UserMapper.class, RouteMapper.class, CollectionVehicleMapper.class, WasteMapper.class})
public interface ReportMapper {

    @Mapping(target = "waste", source = "residuo")
    ReportResponse toResponse(Report entity);
}