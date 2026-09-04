package devseniorproyectofinal.appjuegos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.ProductResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.Product;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ProductMapper {
    
    // Maper para devolver una entidad de un request
    @Mapping(target = "idProduct", ignore = true)
    @Mapping(target = "uuid", ignore = true)
    @Mapping(target = "categoryProduct", ignore = true)
    @Mapping(target = "productDetails", source = "productDetailsRequestDTO")
    @Mapping(target = "productDetails.idProduct", ignore = true)
    @Mapping(target = "productDetails.product", ignore = true)
    Product toEntity(ProductRequestDTO dto);

    // Mapea para devolver un response
    @Mapping(target = "name", source = "nameProduct")
    @Mapping(target = "categoryProduct", source = "categoryProduct.nameCategoryProduct")
    @Mapping(target = "description", source = "productDetails.description")
    @Mapping(target = "price", source = "productDetails.price")
    @Mapping(target = "reference", source = "productDetails.reference")
    ProductResponseDTO toResponseDTO(Product product);

}