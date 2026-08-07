package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import devseniorproyectofinal.appjuegos.model.entity.TypeProduct;
import devseniorproyectofinal.appjuegos.model.enums.TypeProductEnum;

public interface TypeProductRepository extends JpaRepository<TypeProduct, Long> {
    
    // Buscar id de type Product por ID
    Optional<TypeProduct> findById(Long id);

    // Buscar por tipo de product
    Optional<TypeProduct> findByTypeProduct(TypeProductEnum type);

    // Buscar todos los type products
    List<TypeProduct> findAll();
    
}
