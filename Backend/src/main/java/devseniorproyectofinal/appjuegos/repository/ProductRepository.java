package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Buscar productos por ID
    Optional<Product> findByIdProduct(Long idProduct);

    // Buscar productos por UUID
    Optional<Product> findByUuid(UUID uuid);

    // Buscar todos los productos ordenados por nombre de manera ascendente
    List<Product> findAllByOrderByNameProductAsc(Pageable pageable);
    
    // Buscar productos por nombre que contiene
    List<Product> findByNameProductContainingIgnoreCaseOrderByNameProductAsc(String nameProduct, Pageable pageable);
    
    // Buscar productos por tipo de producto
    List<Product> findByCategoryProductNameCategoryProductContainingIgnoreCase(String nameCategoryProduct);
    
    // Buscar productos por precio
    List<Product> findByProductDetailsPriceGreaterThanEqual(double price);

    Optional<Product> findByProductDetailsReference(String reference);
    
    // Buscar productos por stock
    @Query("SELECT p FROM Product p WHERE p.stock > :stock ORDER BY p.stock ASC")
    List<Product> findByStockGreater(@Param("stock") int stock);

    // Buscar todos los productos por stock de manera ascendente
    List<Product> findAllByOrderByStockAsc(Pageable pageable);

    // Metodo para la eliminar por UUID
    void deleteByUuid(UUID uuid);

}