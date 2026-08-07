package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.User;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Busqueda por el id del user
    Optional<User> findById(Long id);
    
    // Busqueda por el username del user
    Optional<User> findByUsername(String username);
    
    // Busqueda por el tipo de user
    List<User> findByTypeUserTypeUser(TypeUserEnum typeUser);

    // Busqueda por el nombre del user
    List<User> findByUserDetailsName(String name);

    // Busqueda por el apellido del user
    List<User> findByUserDetailsLastName(String lastName);

    // Busqueda por el email del user
    Optional<User> findByUserDetailsEmail(String email);

    // Busqueda por la cidad del user
    List<User> findByUserDetailsCity(String city);

    // Busqueda por nombre que contiene
    List<User> findByUserDetailsNameContaining(String name);

    // Busqueda de todos los users
    List<User> findAll();

    // Para saber si existe un user por el id de los detalles del user
    Boolean existsByUserDetailsIdUser(Long id);
}