package devseniorproyectofinal.appjuegos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.CategoryProduct;

@Repository
public interface CategoryProductRepository extends JpaRepository<CategoryProduct, Long> {
    
    List<CategoryProduct> findByNameCategoryProductContainingIgnoreCase(String name);

}
