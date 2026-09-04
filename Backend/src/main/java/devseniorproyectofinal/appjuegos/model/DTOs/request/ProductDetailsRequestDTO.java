package devseniorproyectofinal.appjuegos.model.DTOs.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductDetailsRequestDTO(

    @NotBlank(message = "La descripción del producto es obligatoria")
    String description,

    @NotNull(message = "El precio del producto es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor que cero")
    @Digits(integer = 8, fraction = 2, message = "El precio tiene un formato incorrecto (máximo 8 enteros y 2 decimales)")
    BigDecimal price,

    @NotBlank(message = "La referencia del producto es obligatoria")
    String reference

) {

}
