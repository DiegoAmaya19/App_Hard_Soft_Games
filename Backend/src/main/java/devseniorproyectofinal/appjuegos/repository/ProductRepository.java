package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.Product;
import devseniorproyectofinal.appjuegos.model.enums.TypeProductEnum;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Buscar productos por ID
    Optional<Product> findByIdProduct(Long idProduct);
    
    // Buscar productos por nombre
    Optional<Product> findByNameProduct(String nameProduct);
    
    // Buscar productos por nombre que contiene
    List<Product> findByNameProductContaining(String nameProduct);
    
    // Buscar productos por tipo de producto
    List<Product> findByTypeProductTypeProduct(TypeProductEnum typeProduct);
    
    // Buscar productos por precio
    List<Product> findByProductDetailsPriceGreaterThanEqual(double price);
    
    // Buscar productos por stock
    @Query("SELECT p FROM Product p WHERE p.stock > :stock")
    List<Product> findByStockGreater(@Param("stock") int stock);

    // Buscar todos los productos por stock de manera ascendente
    List<Product> findAllByOrderByStockAsc();

}