package co.edu.ustavillavo.garbage_collector.service;

import co.edu.ustavillavo.garbage_collector.dto.request.RouteRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.RouteResponse;
import java.util.List;

public interface RouteService {

    RouteResponse create(RouteRequest request);

    List<RouteResponse> findAll();
}