package devseniorproyectofinal.appjuegos.model.DTOs.response;

import java.util.List;

import devseniorproyectofinal.appjuegos.model.entity.CategoryProduct;

public record SupplierResponseDTO(

        String nit,
        String company,
        String contact,
        String phoneContact,
        List<CategoryProduct> categoryProducts

) {

}
