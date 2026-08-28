package devseniorproyectofinal.appjuegos.services.impl;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.mapper.CategoryProductMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.CategoryProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.CategoryProductResponseDTO;
import devseniorproyectofinal.appjuegos.repository.CategoryProductRepository;
import devseniorproyectofinal.appjuegos.services.CategoryProductService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CategoryProductServiceImpl implements CategoryProductService {

    private final CategoryProductMapper categoryProductMapper;
    private final CategoryProductRepository categoryProductRepository;

    @Override
    public CategoryProductResponseDTO createCategoryProduct(CategoryProductRequestDTO categoryProductRequestDTO) {

        var entity = categoryProductMapper.toEntity(categoryProductRequestDTO);

        return categoryProductMapper.toResponse(categoryProductRepository.save(entity));

    }

}
