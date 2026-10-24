package devseniorproyectofinal.appjuegos.services;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Pageable;

import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.ProductResponseDTO;

public interface ProductService {
    
    // Metodo de Create
    ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO);

    // Metodo de Read for Id
    ProductResponseDTO readProductById(Long id);

    // Metodo de Read for for UUID
    ProductResponseDTO readProductByUuid(String uuid);

    // Metodo de Read All
    Iterable<ProductResponseDTO> readAllProducts(Pageable pageable);

    // Metodo de Read for name that contains
    List<ProductResponseDTO> readProductByName(String name, Pageable pageable);

    // Metodo de Read for type product
    List<ProductResponseDTO> readProductByNameCategoryProduct(String categoryProduct);

    // Metodo de Read for price
    List<ProductResponseDTO> readProductByPrice(double price);

    ProductResponseDTO readProductByReference(String reference);

    // Metodo de Read for stock
    List<ProductResponseDTO> readProductByStock(int stock);

    // Metodo de Read All for products
    List<ProductResponseDTO> readProductByStockAsc(Pageable pageable);

    // Metodo de Update
    ProductResponseDTO updateProduct(UUID uuid, ProductRequestDTO productRequestDTO);

    // Metodo de Delete
    void deleteProduct(String uuid);

    // Metodo para contar la cantidad de productos
    Long countProducts();

}
