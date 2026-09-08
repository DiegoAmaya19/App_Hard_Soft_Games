package devseniorproyectofinal.appjuegos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.Supplier;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    Supplier findByNit(String nit);

    List<Supplier> findByCategoryProductsNameCategoryProductContainingIgnoreCase(String nameProduct);
    
    List<Supplier> findByCompanyContainingIgnoreCase(String company);

    List<Supplier> findByContactContainingIgnoreCase(String contact);

}
