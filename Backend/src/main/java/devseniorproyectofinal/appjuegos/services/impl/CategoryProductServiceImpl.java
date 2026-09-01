package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import devseniorproyectofinal.appjuegos.mapper.CategoryProductMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.CategoryProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.CategoryProductResponseDTO;
import devseniorproyectofinal.appjuegos.repository.CategoryProductRepository;
import devseniorproyectofinal.appjuegos.services.CategoryProductService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CategoryProductServiceImpl implements CategoryProductService {

    private final CategoryProductMapper categoryProductMapper;
    private final CategoryProductRepository categoryProductRepository;

    @Override
    @Transactional
    public CategoryProductResponseDTO createCategoryProduct(CategoryProductRequestDTO categoryProductRequestDTO) {

        var entity = categoryProductMapper.toEntity(categoryProductRequestDTO);

        return categoryProductMapper.toResponse(categoryProductRepository.save(entity));

    }

    @Override
    @Transactional
    public List<CategoryProductResponseDTO> readAllCategoryProduct() {

        return categoryProductRepository.findAll().stream()
                .map(categoryProductMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional
    public List<CategoryProductResponseDTO> readOrderByName(String nameCategory) {

        return categoryProductRepository.findByNameCategoryProductContaining(nameCategory).stream()
                .map(categoryProductMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional
    public CategoryProductResponseDTO update(Long id, CategoryProductRequestDTO category) {

        var entity = categoryProductRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));

        entity.setNameCategoryProduct(category.nameCategoryProduct());

        entity.setDescriptionCategoryProduct(category.descriptionCategoryProduct());

        return categoryProductMapper.toResponse(entity);

    }

    @Override
    @Transactional
    public void delete(Long id) {
        
        

    }

}
