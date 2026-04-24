package co.edu.ustavillavo.garbage_collector.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.time.LocalTime;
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
public class ScheduleRequest {

    @NotNull(message = "La ruta es obligatoria")
    private Long routeId;

    @NotNull(message = "La lista de horas de salida es obligatoria")
    @NotEmpty(message = "Debe existir al menos una hora de salida")
    private List<LocalTime> departureTimes;
}