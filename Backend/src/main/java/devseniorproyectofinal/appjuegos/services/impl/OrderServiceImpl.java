package devseniorproyectofinal.appjuegos.services.impl;

import java.time.Instant;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.entity.Order;
import devseniorproyectofinal.appjuegos.model.entity.OrderDetails;
import devseniorproyectofinal.appjuegos.model.enums.OrderStatusEnum;
import devseniorproyectofinal.appjuegos.repository.OrderRepository;
import devseniorproyectofinal.appjuegos.repository.UserRepository;
import devseniorproyectofinal.appjuegos.services.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

        private final UserRepository userRepository;
        private final OrderRepository orderRepository;

        @Override
        @Transactional
        public Order createOrder(OrderRequestDTO orderRequestDTO) {

                // Order entity = Order.builder()
                //                 .user(userRepository.findById(orderRequestDTO.idUser())
                //                                 .orElseThrow(() -> new RuntimeException("User not found")))
                //                 .dateOrder(Instant.now())
                //                 .status(OrderStatusEnum.valueOf(orderRequestDTO.status().toUpperCase()))
                //                 .totalAmount(orderRequestDTO.orderDetailsRequestDTO().quantity() * orderRequestDTO.orderDetailsRequestDTO().price())
                //                 .build();

                // OrderDetails orderDetails = OrderDetails.builder()
                //                 .idProduct(orderRequestDTO.orderDetailsRequestDTO().idProduct())
                //                 .quantity(orderRequestDTO.orderDetailsRequestDTO().quantity())
                //                 .price(orderRequestDTO.orderDetailsRequestDTO().price())
                //                 .build();

                // // Establecer la relación bidireccional
                // orderDetails.setOrder(entity);
                // entity.setOrderDetails(orderDetails);

                // return orderRepository.save(entity);

                return null; // Placeholder return statement, replace with actual implementation

        }

        @Override
        public void readAllOrders() {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'readAllOrders'");
        }

}
