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
    UserResponseDTO toResponseDTO(User user);

    // // Mapea de user a userDetails
    // @Mapping(target = "name", source = "userDetails.name")
    // @Mapping(target = "lastName", source = "userDetails.lastName")
    // @Mapping(target = "email", source = "userDetails.email")
    // @Mapping(target = "address", source = "userDetails.address")
    // @Mapping(target = "phone", source = "userDetails.phone")
    // @Mapping(target = "city", source = "userDetails.city")
    UserDetails toEntityDetails(UserDetailsRequestDTO dto);

    // Mapea de user a userDetails
    @Mapping(target = "name", source = "userDetails.name")
    @Mapping(target = "lastName", source = "userDetails.lastName")
    @Mapping(target = "email", source = "userDetails.email")
    @Mapping(target = "address", source = "userDetails.address")
    @Mapping(target = "phone", source = "userDetails.phone")
    @Mapping(target = "city", source = "userDetails.city")
    UserDetailsResponseDTO toResponseDetailsDTO(User user);



}