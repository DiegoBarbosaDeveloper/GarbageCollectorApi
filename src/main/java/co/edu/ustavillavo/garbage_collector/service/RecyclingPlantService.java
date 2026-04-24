package co.edu.ustavillavo.garbage_collector.service;

import co.edu.ustavillavo.garbage_collector.dto.request.RecyclingPlantRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.RecyclingPlantResponse;
import java.util.List;

public interface RecyclingPlantService {

    RecyclingPlantResponse create(RecyclingPlantRequest request);

    List<RecyclingPlantResponse> findAll();
}