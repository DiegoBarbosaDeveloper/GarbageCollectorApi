package co.edu.ustavillavo.garbage_collector.service;

import co.edu.ustavillavo.garbage_collector.dto.request.ScheduleRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ScheduleResponse;
import java.util.List;

public interface ScheduleService {

    ScheduleResponse create(ScheduleRequest request);

    List<ScheduleResponse> findAll();
}