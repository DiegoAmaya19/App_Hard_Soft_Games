package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import devseniorproyectofinal.appjuegos.mapper.ProductMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.ProductResponseDTO;
import devseniorproyectofinal.appjuegos.repository.CategoryProductRepository;
import devseniorproyectofinal.appjuegos.repository.ProductRepository;
import devseniorproyectofinal.appjuegos.services.ProductService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

/**
 * @author Diego Amaya
 * @version 1.0
 * @since 2026-03-09
 *        ProductServiceImpl
 */

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryProductRepository categoryProductRepository;

    @Override
    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO productRequestDTO) {

        var productEntity = productMapper.toEntity(productRequestDTO);

        var categoryProduct = categoryProductRepository.findById(productRequestDTO.idCategoryProduct())
                .orElseThrow(() -> new ResourceNotFoundException("CategoryProduct", "id",
                        productRequestDTO.idCategoryProduct()));

        productEntity.getProductDetails().setProduct(productEntity);

        productEntity.setCategoryProduct(categoryProduct);

        var entitySaved = productRepository.save(productEntity);

        return productMapper.toResponseDTO(entitySaved);

    }

    @Override
    @Transactional
    public ProductResponseDTO readProductById(Long id) {

        var entity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toResponseDTO(entity);

    }

    @Override
    @Transactional
    public ProductResponseDTO readProductByUuid(String uuid) {

        var entity = productRepository.findByUuid(UUID.fromString(uuid))
                .orElseThrow(() -> new ResourceNotFoundException("Product", "uuid", uuid));

        return productMapper.toResponseDTO(entity);
    }

    @Override
    @Transactional
    public Iterable<ProductResponseDTO> readAllProducts() {

        var entities = productRepository.findAllByOrderByStockAsc();

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public ProductResponseDTO readProductByName(String name) {

        var entity = productRepository.findByNameProduct(name)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        return productMapper.toResponseDTO(entity);

    }

    @Override
    @Transactional
    public List<ProductResponseDTO> readProductByNameContaining(String name) {

        var entities = productRepository.findByNameProductContainingOrderByNameProductAsc(name);

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<ProductResponseDTO> readProductByNameCategoryProduct(String categoryProduct) {

        var entities = productRepository.findByCategoryProductNameCategoryProductContainingIgnoreCase(categoryProduct);

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<ProductResponseDTO> readProductByPrice(double price) {

        var entities = productRepository.findByProductDetailsPriceGreaterThanEqual(price);

        if (entities.isEmpty()) {
            throw new RuntimeException("Product not found");
        }

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    public ProductResponseDTO readProductByReference(String reference) {

        return productRepository.findByProductDetailsReference(reference)
                .map(productMapper::toResponseDTO)
                .orElseThrow(
                        () -> new ResourceNotFoundException("Producto no encontrado con la referencia: " + reference));
    }

    @Override
    @Transactional
    public List<ProductResponseDTO> readProductByStock(int stock) {

        var entities = productRepository.findByStockGreater(stock);

        if (entities.isEmpty()) {
            throw new ResourceNotFoundException("Productos no encontrado con stock mayor a: " + stock);
        }

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<ProductResponseDTO> readProductByStockAsc() {

        var entities = productRepository.findAllByOrderByStockAsc();

        return entities.stream()
                .map(productMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO productRequestDTO) {

        var productEntity = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "id", id));

        productEntity.setNameProduct(productRequestDTO.nameProduct());

        productEntity.setUuid(UUID.randomUUID());

        var categoryProduct = categoryProductRepository.findById(productRequestDTO.idCategoryProduct())
                .orElseThrow(() -> new ResourceNotFoundException("CategoryProduct", "id",
                        productRequestDTO.idCategoryProduct()));

        productEntity.setCategoryProduct(categoryProduct);
        productEntity.setStock(productRequestDTO.stock());
        productEntity.getProductDetails().setDescription(productRequestDTO.productDetailsRequestDTO().description());
        productEntity.getProductDetails().setPrice(productRequestDTO.productDetailsRequestDTO().price());
        productEntity.getProductDetails().setReference(productRequestDTO.productDetailsRequestDTO().reference());

        var updateEntity = productRepository.save(productEntity);

        return productMapper.toResponseDTO(updateEntity);

    }

    @Override
    @Transactional
    public void deleteProduct(String uuid) {

        productRepository.deleteByUuid(UUID.fromString(uuid));

    }

}