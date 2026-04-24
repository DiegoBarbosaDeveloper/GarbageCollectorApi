package co.edu.ustavillavo.garbage_collector.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
public class CollectionVehicleRequest {

    @NotBlank(message = "La placa es obligatoria")
    @Size(min = 5, max = 15, message = "La placa debe tener entre 5 y 15 caracteres")
    private String plate;

    @NotNull(message = "La capacidad es obligatoria")
    @Positive(message = "La capacidad debe ser mayor a cero")
    private Double capacity;

    @NotNull(message = "La planta de aprovechamiento es obligatoria")
    private Long plantaAprovechamientoId;

    @NotNull(message = "La lista de recicladores es obligatoria")
    @NotEmpty(message = "Debe existir al menos un reciclador")
    private List<Long> recyclerIds;

    @NotNull(message = "La lista de rutas es obligatoria")
    @NotEmpty(message = "Debe existir al menos una ruta")
    private List<Long> routeIds;
}