package devseniorproyectofinal.appjuegos.services;

import java.util.List;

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
    Iterable<ProductResponseDTO> readAllProducts();

    // Metodo de Read for name
    ProductResponseDTO readProductByName(String name);

    // Metodo de Read for name that contains
    List<ProductResponseDTO> readProductByNameContaining(String name);

    // Metodo de Read for type product
    List<ProductResponseDTO> readProductByNameCategoryProduct(String categoryProduct);

    // Metodo de Read for price
    List<ProductResponseDTO> readProductByPrice(double price);

    ProductResponseDTO readProductByReference(String reference);

    // Metodo de Read for stock
    List<ProductResponseDTO> readProductByStock(int stock);

    // Metodo de Read All for products
    List<ProductResponseDTO> readProductByStockAsc();

    // Metodo de Update
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO);

    void deleteProduct(String uuid);

}
