package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.TypeUser;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;

@Repository
public interface TypeUserRepository extends JpaRepository<TypeUser,Long>{
    
    // Buscar id de type User por ID
    Optional<TypeUser> findById(Long id);

    // Buscar por tipo de user
    Optional<TypeUser> findByTypeUser(TypeUserEnum type);

    // Buscar todos los type users
    List<TypeUser> findAll();

}
