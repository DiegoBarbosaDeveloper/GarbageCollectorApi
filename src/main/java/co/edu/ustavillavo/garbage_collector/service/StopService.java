package co.edu.ustavillavo.garbage_collector.service;

import co.edu.ustavillavo.garbage_collector.dto.request.StopRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.StopResponse;
import java.util.List;

public interface StopService {

    StopResponse create(StopRequest request);

    List<StopResponse> findAll();
}