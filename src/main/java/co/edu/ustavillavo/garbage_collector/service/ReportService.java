package co.edu.ustavillavo.garbage_collector.service;

import co.edu.ustavillavo.garbage_collector.dto.request.ReportRequest;
import co.edu.ustavillavo.garbage_collector.dto.response.ReportResponse;
import java.util.List;

public interface ReportService {

    ReportResponse create(ReportRequest request);

    List<ReportResponse> findAll();
}