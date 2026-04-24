package co.edu.ustavillavo.garbage_collector.dto.response;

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
public class AlertResponse {
    private Long id;
    private String title;
    private String description;
    private String type;
    private String severity;
    private String status;
    private RouteResponse route;
    private UserResponse reporter;
    private LocalDateTime createdAt;
}