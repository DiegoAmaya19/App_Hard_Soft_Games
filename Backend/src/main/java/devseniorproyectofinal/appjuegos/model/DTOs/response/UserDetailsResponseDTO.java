package devseniorproyectofinal.appjuegos.model.DTOs.response;

public record UserDetailsResponseDTO(

    String name,

    String lastName,

    String email,

    String address,

    String phone,

    String city

) {
}
