package devseniorproyectofinal.appjuegos.model.DTOs.response;

public record OrderDetailsResponseDTO(

    String nameProduct,

    int quantity,

    double unitPrice

) {

}