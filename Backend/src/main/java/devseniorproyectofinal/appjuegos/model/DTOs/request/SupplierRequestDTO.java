package devseniorproyectofinal.appjuegos.model.DTOs.request;

import java.util.List;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record SupplierRequestDTO(

        @NotBlank(message = "El NIT del proveedor es obligatorio")
        @Size(max = 20, message = "El NIT del proveedor no puede tener más de 20 caracteres")
        String nit,

        @NotNull(message = "Las categorías del proveedor son obligatorias")
        @NotEmpty(message = "El proveedor debe tener al menos una categoría")
        List<@NotNull(message = "El ID de la categoría es obligatorio") @Positive(message = "El ID de la categoría debe ser positivo") Long>
        idCategoryProducts,

        @NotBlank(message = "El nombre de la empresa es obligatorio")
        @Size(max = 100, message = "El nombre de la empresa no puede tener más de 100 caracteres")
        String company,

        @NotBlank(message = "El contacto del proveedor es obligatorio")
        @Size(max = 100, message = "El contacto no puede tener más de 100 caracteres")
        String contact,

        @NotBlank(message = "El teléfono del proveedor es obligatorio")
        @Pattern(regexp = "^[0-9]{10}$", message = "El teléfono debe tener exactamente 10 dígitos")
        String phoneContact

) {

}
