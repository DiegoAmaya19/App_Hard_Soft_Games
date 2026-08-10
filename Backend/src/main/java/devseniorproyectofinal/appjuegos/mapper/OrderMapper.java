package devseniorproyectofinal.appjuegos.mapper;

import org.mapstruct.Mapping;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponse;
import devseniorproyectofinal.appjuegos.model.entity.Order;
import devseniorproyectofinal.appjuegos.model.entity.OrderDetails;

public interface OrderMapper {
    
    @Mapping(target = "idOrder", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "dateOrder", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "orderDetails", ignore = true)
    Order toEntity(OrderRequestDTO dto);

    @Mapping(target = "nameUser", source = "user.userDetails.name")
    @Mapping(target = "dateOrder", source = "dateOrder")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "totalAmount", source = "totalAmount")
    @Mapping(target = "orderDetailsResponse", source = "orderDetails")
    OrderResponse toResponse(Order order);

    @Mapping(target = "nameProduct", source = "product.nameProduct")
    @Mapping(target = "quantity", source = "quantity")
    @Mapping(target = "unitPrice", source = "product.productDetails.price")
    OrderDetailsResponseDTO toOrderDetailsResponseDTO(OrderDetails orderDetails);
    
}