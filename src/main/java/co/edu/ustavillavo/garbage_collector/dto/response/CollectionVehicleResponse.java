package co.edu.ustavillavo.garbage_collector.dto.response;

import java.util.List;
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
public class CollectionVehicleResponse {
    private Long id;
    private String plate;
    private Double capacity;
    private RecyclingPlantResponse plant;
    private List<UserResponse> recyclers;
    private List<RouteResponse> routes;
}