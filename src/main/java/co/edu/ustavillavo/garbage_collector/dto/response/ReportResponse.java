package co.edu.ustavillavo.garbage_collector.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportResponse {
    private Long id;
    private UserResponse recycler;
    private RouteResponse route;
    private CollectionVehicleResponse vehicle;
    private WasteResponse waste;
    private BigDecimal quantity;
    private LocalDateTime createdAt;
    private String observations;
}