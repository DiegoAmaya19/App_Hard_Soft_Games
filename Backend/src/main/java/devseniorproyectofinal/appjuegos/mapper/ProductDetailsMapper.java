package devseniorproyectofinal.appjuegos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.entity.ProductDetails;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductDetailsMapper {

    // Mapea el ProductDetailsRequestDTO a ProductDetails
    @Mapping(target = "idProduct", ignore = true)
    @Mapping(target = "product", ignore = true)
    ProductDetails toProductDetails(ProductDetailsRequestDTO productDetailsRequestDTO);

}
