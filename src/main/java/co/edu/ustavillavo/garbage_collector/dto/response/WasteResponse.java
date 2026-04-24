package co.edu.ustavillavo.garbage_collector.dto.response;

import co.edu.ustavillavo.garbage_collector.enums.WasteCategory;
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
public class WasteResponse {
    private Long id;
    private String name;
    private WasteCategory categoria;
    private String description;
}