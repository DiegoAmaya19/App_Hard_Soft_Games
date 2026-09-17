package devseniorproyectofinal.appjuegos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.TypeUser;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;

@Repository
public interface TypeUserRepository extends JpaRepository<TypeUser, Long> {

    // Buscar por tipo de user
    List<TypeUser> findByTypeUserContainingIgnoreCase(TypeUserEnum type);

}
