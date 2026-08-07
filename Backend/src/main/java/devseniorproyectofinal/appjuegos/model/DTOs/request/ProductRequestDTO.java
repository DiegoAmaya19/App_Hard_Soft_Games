package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record ProductRequestDTO(

    @NotBlank(message = "Name product es obligatorio")
    @Pattern(regexp = "^[\\p{L}a-zA-Z0-9 ]{2,50}$")
    String nameProduct,

    @NotNull(message = "Type product es obligatorio")
    @Min(value = 1, message = "El ID del tipo de producto debe ser un número positivo válido")
    Long idTypeProduct,

    @NotNull(message = "El Stock del producto es obligatorio")
    @Min(value = 1, message = "El Stock del producto debe ser un número positivo válido")
    int stock,

    @NotNull(message = "Los detalles del producto son obligatorios")
    ProductDetailsResquestDTO productDetailsRequestDTO

) {}