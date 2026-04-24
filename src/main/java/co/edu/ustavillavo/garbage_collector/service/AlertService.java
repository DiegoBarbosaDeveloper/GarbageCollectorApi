package co.edu.ustavillavo.garbage_collector.service;

import co.edu.ustavillavo.garbage_collector.dto.request.AlertRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.AlertResponse;
import java.util.List;

public interface AlertService {

    AlertResponse create(AlertRequest request);

    List<AlertResponse> findAll();
}