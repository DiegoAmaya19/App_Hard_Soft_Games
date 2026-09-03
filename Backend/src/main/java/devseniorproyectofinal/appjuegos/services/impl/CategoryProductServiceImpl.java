package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.exceptions.CategoryInUseException;
import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import devseniorproyectofinal.appjuegos.mapper.CategoryProductMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.CategoryProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.CategoryProductResponseDTO;
import devseniorproyectofinal.appjuegos.repository.CategoryProductRepository;
import devseniorproyectofinal.appjuegos.services.CategoryProductService;
import devseniorproyectofinal.appjuegos.services.SupplierService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CategoryProductServiceImpl implements CategoryProductService {

    private final CategoryProductMapper categoryProductMapper;
    private final CategoryProductRepository categoryProductRepository;
    private final SupplierService supplierService;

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
    public CategoryProductResponseDTO readCategoryProductById(Long id) {

        var entity = categoryProductRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));

        return categoryProductMapper.toResponse(entity);

    }

    @Override
    @Transactional
    public List<CategoryProductResponseDTO> readOrderByName(String nameCategory) {

        return categoryProductRepository.findByNameCategoryProductContainingIgnoreCase(nameCategory).stream()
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

        var listaIds = supplierService.IdsCategories();

        if (listaIds.contains(id)) {
            throw new CategoryInUseException("El id no se puede eliminar porque esta en uso");
        } else {
            categoryProductRepository.deleteById(id);
        }

    }

}
