package devseniorproyectofinal.appjuegos.model.DTOs.request;

import java.util.List;

public record SupplierRequestDTO(

        String nit,
        List<Long> idCategoryProducts,
        String company,
        String contact,
        String phoneContact

) {

}
