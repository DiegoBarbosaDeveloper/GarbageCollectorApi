package co.edu.ustavillavo.garbage_collector.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class AlertRequest {

    @NotBlank(message = "El titulo de la alerta es obligatorio")
    @Size(min = 3, max = 120, message = "El titulo debe tener entre 3 y 120 caracteres")
    private String title;

    @NotBlank(message = "La descripcion de la alerta es obligatoria")
    @Size(min = 5, max = 500, message = "La descripcion debe tener entre 5 y 500 caracteres")
    private String description;

    @NotBlank(message = "El tipo de alerta es obligatorio")
    @Size(min = 3, max = 30, message = "El tipo debe tener entre 3 y 30 caracteres")
    private String type;

    @NotBlank(message = "La severidad es obligatoria")
    @Size(min = 3, max = 30, message = "La severidad debe tener entre 3 y 30 caracteres")
    private String severity;

    @NotBlank(message = "El estado es obligatorio")
    @Size(min = 3, max = 20, message = "El estado debe tener entre 3 y 20 caracteres")
    private String status;

    private Long routeId;

    @NotNull(message = "El reportero es obligatorio")
    private Long reporterId;
}