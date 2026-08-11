package devseniorproyectofinal.appjuegos.services.impl;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.mapper.OrderMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponse;
import devseniorproyectofinal.appjuegos.model.entity.Order;
import devseniorproyectofinal.appjuegos.model.entity.OrderDetails;
import devseniorproyectofinal.appjuegos.repository.OrderRepository;
import devseniorproyectofinal.appjuegos.repository.ProductRepository;
import devseniorproyectofinal.appjuegos.repository.UserRepository;
import devseniorproyectofinal.appjuegos.services.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

        private final UserRepository userRepository;
        private final OrderRepository orderRepository;
        private final OrderMapper orderMapper;
        private final ProductRepository productRepository;

        @Override
        @Transactional
        public OrderResponse createOrder(OrderRequestDTO orderRequestDTO) {

                Order entity = orderMapper.toEntity(orderRequestDTO);

                entity.setUser(userRepository.findById(orderRequestDTO.idUser())
                                .orElseThrow(() -> new RuntimeException("Usuario no encontrado")));

                entity.setDateOrder(Instant.now());

                orderRequestDTO.orderDetailsRequestDTO().stream()
                                .forEach(i -> {
                                        var product = productRepository.findById(i.idProduct()).orElseThrow(
                                                        () -> new RuntimeException("Usuario no encontrado"));
                                        
                                        OrderDetails orderDetail = orderMapper.toOrderDetailsEntity(i);

                                        orderDetail.setOrder(entity);
                                        orderDetail.setProduct(product);
                                        
                                        entity.addOrderDetail(orderDetail);

                                });

                entity.setTotalAmount(entity.getOrderDetails().stream()
                                .mapToDouble(detail -> detail.getQuantity()
                                                * (detail.getProduct().getProductDetails().getPrice()).doubleValue())
                                .sum());

                var orderResponse = orderMapper.toResponse(orderRepository.save(entity));

                return orderResponse;

        }

        @Override
        public void readAllOrders() {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'readAllOrders'");
        }

}
