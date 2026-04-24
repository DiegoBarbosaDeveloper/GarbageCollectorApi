package co.edu.ustavillavo.garbage_collector.mapper;

import co.edu.ustavillavo.garbage_collector.dto.response.ScheduleResponse;
import co.edu.ustavillavo.garbage_collector.entity.Schedule;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = RouteMapper.class)
public interface ScheduleMapper {

    ScheduleResponse toResponse(Schedule entity);
}