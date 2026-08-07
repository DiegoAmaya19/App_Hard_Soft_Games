package devseniorproyectofinal.appjuegos.model.DTOs.response;

public record ProductResponseDTO(

    String name,

    String typeProduct,
    
    String description,

    double price,

    int stock,

    String reference
    
) {}
