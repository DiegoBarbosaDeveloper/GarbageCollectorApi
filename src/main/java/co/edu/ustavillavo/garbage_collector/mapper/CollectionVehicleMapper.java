package co.edu.ustavillavo.garbage_collector.mapper;

import co.edu.ustavillavo.garbage_collector.dto.response.CollectionVehicleResponse;
import co.edu.ustavillavo.garbage_collector.entity.CollectionVehicle;
import org.mapstruct.Mapping;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {UserMapper.class, RouteMapper.class, RecyclingPlantMapper.class})
public interface CollectionVehicleMapper {

    @Mapping(target = "plant", source = "plantaAprovechamiento")
    CollectionVehicleResponse toResponse(CollectionVehicle entity);
}