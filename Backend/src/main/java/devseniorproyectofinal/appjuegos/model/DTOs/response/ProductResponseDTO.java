package devseniorproyectofinal.appjuegos.model.DTOs.response;

import java.util.UUID;

public record ProductResponseDTO(

    UUID uuid,

    String nameProduct,

    String categoryProduct,
    
    String description,

    double price,

    int stock,

    String reference
    
) {}
