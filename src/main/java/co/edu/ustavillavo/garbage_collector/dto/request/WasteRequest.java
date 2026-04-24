package co.edu.ustavillavo.garbage_collector.dto.request;

import co.edu.ustavillavo.garbage_collector.enums.WasteCategory;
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
public class WasteRequest {

    @NotBlank(message = "El nombre del residuo es obligatorio")
    @Size(min = 2, max = 120, message = "El nombre del residuo debe tener entre 2 y 120 caracteres")
    private String name;

    @NotNull(message = "La categoria del residuo es obligatoria")
    private WasteCategory categoria;

    @Size(max = 255, message = "La descripcion no puede superar 255 caracteres")
    private String description;
}