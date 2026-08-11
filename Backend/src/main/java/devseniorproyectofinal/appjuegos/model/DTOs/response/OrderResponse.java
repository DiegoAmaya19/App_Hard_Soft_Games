package devseniorproyectofinal.appjuegos.model.DTOs.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse (
    
    String nameUser,
    
    Instant dateOrder,
    
    String status,
    
    BigDecimal totalAmount,
    
    List<OrderDetailsResponseDTO> orderDetailsResponse

){
    
}