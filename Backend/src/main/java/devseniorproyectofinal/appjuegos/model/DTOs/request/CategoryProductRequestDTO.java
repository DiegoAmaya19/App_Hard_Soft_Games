package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.NotNull;

public record CategoryProductRequestDTO(

        @NotNull(message = "El nombre de la categoria es obligatorio")
        String nameCategoryProduct,

        @NotNull(message = "La descripcion de la categoria es obligatoria")
        String descriptionCategoryProduct

) {

}
