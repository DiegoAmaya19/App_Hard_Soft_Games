package devseniorproyectofinal.appjuegos.mapper;

import devseniorproyectofinal.appjuegos.model.DTOs.request.CategoryProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.CategoryProductResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.CategoryProduct;

import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CategoryProductMapper {

    @Mapping(target = "idCategoryProduct", ignore = true)
    CategoryProduct toEntity(CategoryProductRequestDTO dto);

    CategoryProductResponseDTO toResponse(CategoryProduct dto);

}
