package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 *
 * ProductRequestDTO
 * @param nameProduct
 * @param idCategoryProduct
 * @param stock
 * @param productDetailsRequestDTO
 */

public record ProductRequestDTO(

    @NotBlank(message = "El nombre del producto es obligatorio")
    @Size(max = 70, message = "El nombre del producto no puede tener más de 70 caracteres")
    String nameProduct,

    @NotNull(message = "Categoria es obligatorio")
    @Min(value = 1, message = "El ID del tipo de producto debe ser un número positivo válido")
    Long idCategoryProduct,

    @NotNull(message = "El Stock del producto es obligatorio")
    @Min(value = 0, message = "El Stock del producto debe ser un número positivo válido")
    Integer stock,

    @NotNull(message = "Los detalles del producto son obligatorios")
    @Valid
    ProductDetailsRequestDTO productDetailsRequestDTO

) {}