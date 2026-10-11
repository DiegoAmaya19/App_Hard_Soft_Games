package devseniorproyectofinal.appjuegos.model.DTOs.response;

import java.util.UUID;

public record ProductResponseDTO(

    UUID uuid, // UUID del producto

    String nameProduct, // Nombre del producto

    String categoryProduct, // Nombre de la categoría del producto
    
    String description, // Descripción del producto

    double price, // Precio del producto

    int stock, // Cantidad de stock del producto

    String reference // Referencia del producto
    
) {}
