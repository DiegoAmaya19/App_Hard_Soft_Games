package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import devseniorproyectofinal.appjuegos.mapper.UserMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.User;
import devseniorproyectofinal.appjuegos.model.entity.UserDetails;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;
import devseniorproyectofinal.appjuegos.repository.TypeUserRepository;
import devseniorproyectofinal.appjuegos.repository.UserRepository;
import devseniorproyectofinal.appjuegos.services.UserService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final TypeUserRepository typeUserRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional
    public UserResponseDTO create(UserRequestDTO userResquest) {

        // Hacemos el mapeo para la cracion de la entidad
        var userEntity = userMapper.toEntity(userResquest);

        // Asigno directamente el TypeUser
        userEntity.setTypeUser(typeUserRepository.findById(userResquest.idTypeUser())
                .orElseThrow(() -> new RuntimeException("El id es incorrecto")));

        // Registramos los detalles del user
        var userDetails = userEntity.getUserDetails();

        // Asociamos el user con el userDetails
        userDetails.setUser(userEntity);

        // Asociamos el userDetails con el user
        userEntity.setUserDetails(userDetails);

        // En este punto se puede encriptar la contraseña

        // Creamos el usuario y guardamos el retorno de esta funcion
        var savedUser = userRepository.save(userEntity);

        // Hacemos el mapeo para el DTO response y retornamos
        return userMapper.toResponseDTO(savedUser);

    }

    @Override
    @Transactional
    public UserResponseDTO readById(Long id) {

        // Recibimos el user neto
        var userResponse = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "Id",id));

        // Mapeamos y retornamos el response
        return userMapper.toResponseDTO(userResponse);
    }

    @Override
    @Transactional
    public UserResponseDTO readByUuid(String uuid) {

        // var userEntity = userRepository.findByUuid(UUID.fromString(uuid))
        //         .orElseThrow(() -> new ResourceNotFoundException("User", "UUID", uuid));

        return null;

    }

    @Override
    @Transactional
    public List<UserResponseDTO> readByUsername(String username) {

        var users = userRepository.findByUsernameContainingIgnoreCase(username);

        return users.stream()
                .map(userMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<UserResponseDTO> readByTypeUser(TypeUserEnum type) {

        var users = userRepository.findByTypeUserTypeUserContainingIgnoreCase(type);

        return users.stream()
                .map(userMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<UserResponseDTO> readByName(String name) {

        var users = userRepository.findByUserDetailsNameContainingIgnoreCase(name);
        return users.stream()
                .map(userMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<UserResponseDTO> readByLastName(String lastName) {

        var users = userRepository.findByUserDetailsLastNameContainingIgnoreCase(lastName);

        return users.stream()
                .map(userMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<UserResponseDTO> readByEmail(String email) {

        var users = userRepository.findByUserDetailsEmailContainingIgnoreCase(email);

        return users.stream()
                .map(userMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<UserResponseDTO> readByAddress(String address) {

        var users = userRepository.findByUserDetailsAddressContainingIgnoreCase(address);

        return users.stream()
                .map(userMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<UserResponseDTO> readByCity(String city) {

        var users = userRepository.findByUserDetailsCityContainingIgnoreCase(city);

        return users.stream()
                .map(userMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public UserResponseDTO readUserDetailsById(Long id) {

        var user = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Error en el Id"));

        return userMapper.toResponseDTO(user);

    }

    @Override
    @Transactional
    public List<UserResponseDTO> readAll() {

        List<User> listUsers = userRepository.findAll();

        return listUsers.stream()
                .map(userMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public UserResponseDTO update(Long id, UserRequestDTO userRequestDTO) {

        var userToUpdate = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error en el Id"));

        // Actualizamos los campos del usuario
        userToUpdate.setUsername(userRequestDTO.username());
        userToUpdate.setPassword(userRequestDTO.password());

        userToUpdate.setTypeUser(typeUserRepository.findById(userRequestDTO.idTypeUser())
                .orElseThrow(() -> new RuntimeException("El id del tipo de usuario es incorrecto")));

        if (!userRepository.existsByUserDetailsIdUser(id)) {
            userToUpdate.setUserDetails(new UserDetails());
        }

        var userDetails = userToUpdate.getUserDetails();
        var userDetailsDto = userRequestDTO.userDetailsRequestDTO();

        // actualizacion de los datos de los detalles del user
        userDetails.setName(userDetailsDto.name());
        userDetails.setLastName(userDetailsDto.lastName());
        userDetails.setEmail(userDetailsDto.email());
        userDetails.setAddress(userDetailsDto.address());
        userDetails.setPhone(userDetailsDto.phone());
        userDetails.setCity(userDetailsDto.city());
        userDetails.setUser(userToUpdate);

        userToUpdate.setUserDetails(userDetails);

        // Guardamos el usuario actualizado
        var updatedUser = userRepository.save(userToUpdate);

        // Retornamos el usuario actualizado mapeado a DTO response
        return userMapper.toResponseDTO(updatedUser);

    }

    @Override
    @Transactional
    public void delete(Long id) {

        var userToDelete = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error en el Id"));

        userRepository.delete(userToDelete);

    }

    @Override
    @Transactional
    public Long countUsers() {
        return userRepository.count();
    }

}
