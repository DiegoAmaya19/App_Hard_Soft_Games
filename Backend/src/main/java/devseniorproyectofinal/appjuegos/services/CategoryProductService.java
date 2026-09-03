package devseniorproyectofinal.appjuegos.services;

import java.util.List;

import devseniorproyectofinal.appjuegos.model.DTOs.request.CategoryProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.CategoryProductResponseDTO;

public interface CategoryProductService {

    // Metodo de Create
    CategoryProductResponseDTO createCategoryProduct(CategoryProductRequestDTO categoryProductRequestDTO);
    
    // Metodo de Read All
    List<CategoryProductResponseDTO> readAllCategoryProduct();

    // Metodo de Read for Id
    CategoryProductResponseDTO readCategoryProductById(Long id);

    // Metodo de Read for UserName
    List<CategoryProductResponseDTO> readOrderByName(String nameCategory);

    // Metodo de Update
    CategoryProductResponseDTO update(Long id, CategoryProductRequestDTO category);

    // Metodo de Delete
    void delete(Long id);

}
