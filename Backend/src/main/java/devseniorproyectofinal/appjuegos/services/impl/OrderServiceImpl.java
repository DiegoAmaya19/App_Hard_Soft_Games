package devseniorproyectofinal.appjuegos.services.impl;

import java.time.Instant;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.entity.Order;
import devseniorproyectofinal.appjuegos.model.enums.OrderStatusEnum;
import devseniorproyectofinal.appjuegos.repository.UserRepository;
import devseniorproyectofinal.appjuegos.services.OrderService;

public class OrderServiceImpl implements OrderService {

    private final UserRepository userRepository;

    @Override
    public Order createOrder(OrderRequestDTO orderRequestDTO) {

        var entity = new Order().builder()
                .user(userRepository.findById(orderRequestDTO.idUser())
                        .orElseThrow(() -> new RuntimeException("User not found")))
                .dateOrder(Instant.now())
                .status(OrderStatusEnum.valueOf(orderRequestDTO.status().toUpperCase()))
                .totalAmount(orderRequestDTO.orderDetailsRequestDTO().quantity() * orderRequestDTO.orderDetailsRequestDTO().price())
                .orderDetails(orderRequestDTO.orderDetailsRequestDTO())
                .build();

        return entity;

    }

    @Override
    public void readAllOrders() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'readAllOrders'");
    }

}
