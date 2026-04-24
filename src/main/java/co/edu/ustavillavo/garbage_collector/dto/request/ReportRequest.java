package co.edu.ustavillavo.garbage_collector.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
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
public class ReportRequest {

    @NotNull(message = "El reciclador es obligatorio")
    private Long recyclerId;

    private Long routeId;

    private Long vehicleId;

    @NotNull(message = "El residuo es obligatorio")
    private Long residuoId;

    @NotNull(message = "La cantidad es obligatoria")
    @Positive(message = "La cantidad debe ser mayor a cero")
    private BigDecimal quantity;

    @Size(max = 255, message = "Las observaciones no pueden superar 255 caracteres")
    private String observations;
}