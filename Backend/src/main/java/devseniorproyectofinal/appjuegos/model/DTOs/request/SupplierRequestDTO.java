package devseniorproyectofinal.appjuegos.model.DTOs.request;

import java.util.List;

import devseniorproyectofinal.appjuegos.model.entity.CategoryProduct;

public record SupplierRequestDTO(

        String nit,

        List<CategoryProduct> typeProduct

) {
}
