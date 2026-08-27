package devseniorproyectofinal.appjuegos.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponse;
import devseniorproyectofinal.appjuegos.model.entity.Order;
import devseniorproyectofinal.appjuegos.model.entity.OrderDetails;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface OrderMapper {

    @Mapping(target = "idOrder", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "dateOrderCreated", ignore = true)
    @Mapping(target = "dateOrderEndReview", ignore = true)
    @Mapping(target = "dateOrderSent", ignore = true)
    @Mapping(target = "status", source = "status", defaultValue = "CREADA")
    @Mapping(target = "totalAmount", ignore = true)
    @Mapping(target = "orderDetails", ignore = true)
    Order toEntity(OrderRequestDTO dto);

    @Mapping(target = "idOrder", source = "idOrder")
    @Mapping(target = "fullname", expression = "java(order.getUser().getUserDetails().getName() + \" \" + order.getUser().getUserDetails().getLastName())")
    @Mapping(target = "dateOrderCreated", source = "dateOrderCreated")
    @Mapping(target = "dateOrderEndReview", source = "dateOrderEndReview")
    @Mapping(target = "dateOrderSent", source = "dateOrderSent")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "totalAmount", source = "totalAmount")
    @Mapping(target = "orderDetailsResponse", source = "orderDetails")
    OrderResponse toResponse(Order order);

    @Mapping(target = "nameProduct", source = "product.nameProduct")
    @Mapping(target = "quantity", source = "quantity")
    @Mapping(target = "unitPrice", source = "product.productDetails.price")
    OrderDetailsResponseDTO toOrderDetailsResponseDTO(OrderDetails orderDetails);

}