package co.edu.ustavillavo.garbage_collector.service;

import co.edu.ustavillavo.garbage_collector.dto.request.CollectionVehicleRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.CollectionVehicleResponse;
import java.util.List;

public interface CollectionVehicleService {

    CollectionVehicleResponse create(CollectionVehicleRequest request);

    List<CollectionVehicleResponse> findAll();
}