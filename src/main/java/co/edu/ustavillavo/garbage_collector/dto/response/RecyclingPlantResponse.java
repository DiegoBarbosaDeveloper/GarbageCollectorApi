package co.edu.ustavillavo.garbage_collector.dto.response;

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
public class RecyclingPlantResponse {
    private Long id;
    private String name;
    private String address;
    private Double latitude;
    private Double longitude;
}