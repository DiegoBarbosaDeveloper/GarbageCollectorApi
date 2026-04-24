package co.edu.ustavillavo.garbage_collector.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class RouteRequest {

    @NotBlank(message = "El nombre de la ruta es obligatorio")
    @Size(min = 2, max = 120, message = "El nombre de la ruta debe tener entre 2 y 120 caracteres")
    private String name;

    @NotNull(message = "La lista de paradas es obligatoria")
    @NotEmpty(message = "La ruta debe tener al menos una parada")
    private List<Long> stopIds;
}