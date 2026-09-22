package devseniorproyectofinal.appjuegos.model.DTOs.response;

import java.util.UUID;

public record UserResponseDTO (

    UUID uuid,

    String username,

    String typeUser,

    UserDetailsResponseDTO userDetailsResponseDTO

) {
    
}
