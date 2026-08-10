package devseniorproyectofinal.appjuegos.model.DTOs.response;

import java.time.Instant;
import java.util.List;

public record OrderResponse (
    
    String nameUser,
    
    Instant dateOrder,
    
    String status,
    
    double totalAmount,
    
    List<OrderDetailsResponseDTO> orderDetailsResponse

){
    
}