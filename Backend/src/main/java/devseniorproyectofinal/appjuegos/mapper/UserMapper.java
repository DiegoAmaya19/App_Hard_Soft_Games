package devseniorproyectofinal.appjuegos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.request.UserDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.User;
import devseniorproyectofinal.appjuegos.model.entity.UserDetails;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {
    
    // Maper para devolver una entidad de un request
    @Mapping(target = "idUser", ignore = true)
    @Mapping (target = "uuid", ignore = true)
    @Mapping(target = "typeUser.idTypeUser", source = "idTypeUser")
    @Mapping(target = "userDetails", source = "userDetailsRequestDTO")
    @Mapping(target = "userDetails.idUser", ignore = true)
    @Mapping(target = "userDetails.user", ignore = true)
    User toEntity(UserRequestDTO dto);

    // Mapea para devolver un response
    @Mapping(target = "typeUser", source = "typeUser.typeUser")
    @Mapping(target = "userDetailsResponseDTO", source = "userDetails")
    UserResponseDTO toResponseDTO(User user);

    // Mapea de user a userDetails
    @Mapping(target = "idUser", ignore = true)
    @Mapping(target = "user", ignore = true)
    UserDetails toEntityDetails(UserDetailsRequestDTO dto);

    // Mapea de user a userDetails
    @Mapping(target = "name", source = "name")
    @Mapping(target = "lastName", source = "lastName")
    @Mapping(target = "email", source = "email")
    @Mapping(target = "address", source = "address")
    @Mapping(target = "phone", source = "phone")
    @Mapping(target = "city", source = "city")
    UserDetailsResponseDTO toResponseDetailsDTO(UserDetails user);
    
}