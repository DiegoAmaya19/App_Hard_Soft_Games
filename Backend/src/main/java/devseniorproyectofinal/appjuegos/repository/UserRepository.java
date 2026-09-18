package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.User;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    //Optional<User> findByUuid(UUID uuid);
    Optional<User> findByUuid(UUID uuid);
    
    // Busqueda por el username del user
    List<User> findByUsernameContainingIgnoreCase(String username);
    
    // Busqueda por el tipo de user
    List<User> findByTypeUserTypeUser(TypeUserEnum typeUser);

    // Busqueda por el nombre del user
    List<User> findByUserDetailsNameContainingIgnoreCase(String name);

    // Busqueda por el apellido del user
    List<User> findByUserDetailsLastNameContainingIgnoreCase(String lastName);

    // Busqueda por el email del user
    List<User> findByUserDetailsEmailContainingIgnoreCase(String email);

    // Busqueda por el Address
    List<User> findByUserDetailsAddressContainingIgnoreCase(String address);

    // Busqueda por la cidad del user
    List<User> findByUserDetailsCityContainingIgnoreCase(String city);

    // Para saber si existe un user por el id de los detalles del user
    Boolean existsByUserDetailsIdUser(Long id);
    
}