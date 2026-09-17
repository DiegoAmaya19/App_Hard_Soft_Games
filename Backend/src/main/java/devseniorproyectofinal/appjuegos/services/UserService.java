package devseniorproyectofinal.appjuegos.services;

import java.util.List;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;

public interface UserService {
    
    // Metodo de Create
    UserResponseDTO create(UserRequestDTO userResquest);

    // Metod de Read for uuid
    UserResponseDTO readByUuid(String uuid);

    // Metodo de Read for Id
    UserResponseDTO readById(Long id);

    // Metodo de Read for username
    List<UserResponseDTO> readByUsername(String username);

    // Metodo de Read for type user
    List<UserResponseDTO> readByTypeUser(TypeUserEnum type);

    // Metodo de Read for name
    List<UserResponseDTO> readByName(String name);

    // Metodo de Read for last name
    List<UserResponseDTO> readByLastName(String lastName);

    // Metodo de Read for email
    List<UserResponseDTO> readByEmail(String email);

    // Metodo de Read for address
    List<UserResponseDTO> readByAddress(String address);

    // Metodo de Read for city
    List<UserResponseDTO> readByCity(String city);

    // Metodo de Read for Id, para los detalles del usuario
    UserResponseDTO readUserDetailsById(Long id);

    // Metodo de Read All
    List<UserResponseDTO> readAll();
    
    // Metodo de Update
    UserResponseDTO update(Long id, UserRequestDTO userRequestDTO);

    // Metodo de Delete
    void delete(Long id);

    // Metodo de Count
    Long countUsers();

}
