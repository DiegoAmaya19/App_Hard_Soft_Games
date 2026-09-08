package devseniorproyectofinal.appjuegos.model.DTOs.response;

import java.util.List;

public record SupplierResponseDTO(

        Long idSupplier,
        String nit,
        String company,
        String contact,
        String phoneContact,
        List<CategoryProductResponseDTO> categoryProducts

) {

}
