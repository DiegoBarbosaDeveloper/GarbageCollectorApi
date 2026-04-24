package co.edu.ustavillavo.garbage_collector.service;

import co.edu.ustavillavo.garbage_collector.dto.request.WasteRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.WasteResponse;
import java.util.List;

public interface WasteService {

    WasteResponse create(WasteRequest request);

    List<WasteResponse> findAll();
}