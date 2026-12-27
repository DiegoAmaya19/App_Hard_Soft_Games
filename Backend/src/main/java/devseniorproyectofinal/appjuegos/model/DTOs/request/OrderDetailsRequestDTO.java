package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record OrderDetailsRequestDTO (

    @NotNull(message = "Id product es obligatorio")
    Long idProduct,

    @NotNull(message = "Quantity es obligatorio")
    @Min(1)
    Integer quantity

) {
    
}