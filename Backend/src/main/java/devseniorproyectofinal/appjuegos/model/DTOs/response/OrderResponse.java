package devseniorproyectofinal.appjuegos.model.DTOs.response;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderResponse (

    Long idOrder,
    
    String fullname,
    
    Instant dateOrderCreated,

    Instant dateOrderEndReview,

    Instant dateOrderSent,
    
    String status,
    
    BigDecimal totalAmount,
    
    List<OrderDetailsResponseDTO> orderDetailsResponse

){
    
}