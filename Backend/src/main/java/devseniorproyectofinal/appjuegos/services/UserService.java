package devseniorproyectofinal.appjuegos.services;

import java.util.List;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;

public interface UserService {
    
    // Metodo de Create
    UserResponseDTO create(UserRequestDTO userResquest);

    // Metodo de Read for Id
    UserResponseDTO readById(Long id);

    // Metodo de Read for username
    UserResponseDTO readByUsername(String username);

    // Metodo de Read for type user
    List<UserResponseDTO> readByTypeUser(TypeUserEnum type);

    // Metodo de Read for name
    List<UserDetailsResponseDTO> readByName(String name);

    // Metodo de Read for last name
    List<UserDetailsResponseDTO> readByLastName(String lastName);

    // Metodo de Read for email
    UserDetailsResponseDTO readByEmail(String email);

    // Metodo de Read for city
    List<UserDetailsResponseDTO> readByCity(String city);

    // Metodo de Read for name that contains
    List<UserDetailsResponseDTO> readByNameContaining(String name);

    // Metodo de Read for Id, para los detalles del usuario
    UserDetailsResponseDTO readUserDetailsById(Long id);

    // Metodo de Read All
    List<UserResponseDTO> readAll();
    
    // Metodo de Update
    UserDetailsResponseDTO update(Long id, UserRequestDTO userRequestDTO);

    // Metodo de Delete
    void delete(Long id);

    // Metodo de Count
    Long countUsers();

}
