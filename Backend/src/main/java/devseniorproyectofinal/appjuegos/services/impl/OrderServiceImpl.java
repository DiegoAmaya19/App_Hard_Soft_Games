package devseniorproyectofinal.appjuegos.services.impl;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.math.BigDecimal;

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

        // Comvertimos el DTO a entity para poder persistirlo en la base de datos
        Order entity = orderMapper.toEntity(orderRequestDTO);

        // Verificamos que el usuario exista en la base de datos, si no existe lanzamos
        // una excepción
        entity.setUser(userRepository.findById(orderRequestDTO.idUser())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado")));

        // Seteamos la fecha de creación de la orden
        entity.setDateOrder(Instant.now());

        // Para cada detalle de la orden, verificamos que el producto exista en la base
        // de datos, si no existe lanzamos una excepción
        orderRequestDTO.orderDetailsRequestDTO().stream()
                .forEach(i -> {
                    var product = productRepository.findById(i.idProduct()).orElseThrow(
                            () -> new RuntimeException("Producto no encontrado"));

                    // Creamos el OrderDetails como entity para la entity Order
                    OrderDetails orderDetail = new OrderDetails();

                    orderDetail.setOrder(entity);
                    orderDetail.setProduct(product);
                    orderDetail.setQuantity(i.quantity());

                    entity.addOrderDetail(orderDetail);

                });

        // Calculamos el total de la orden sumando el precio de cada producto por la
        // cantidad
        BigDecimal total = entity.getOrderDetails().stream()
                .map(detail -> {
                    BigDecimal price = detail.getProduct().getProductDetails().getPrice();
                    BigDecimal quantity = BigDecimal.valueOf(detail.getQuantity());
                    return price.multiply(quantity);
                })
                .reduce(BigDecimal.ZERO, (a, b) -> a.add(b));

        entity.setTotalAmount(total);

        // Guardamos la orden en la base de datos y convertimos la entity a DTO para
        // devolverla al cliente
        var orderResponse = orderMapper.toResponse(orderRepository.save(entity));

        return orderResponse;

    }

    // Busqueda de todas las ordenes
    @Override
    public List<OrderResponse> readAllOrders() {

        return orderRepository.findAll().stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    // Busqueda por ID Order
    @Override
    public OrderResponse readOrderById(Long id) {

        return orderMapper.toResponse(orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada")));

    }

    @Override
    public List<OrderResponse> readOrderByUserId(Long idUser) {

        return orderRepository.findByUserIdUser(idUser).stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Override
    public List<OrderResponse> readOrderByUserName(String nameUser) {
        
        return orderRepository.findByUserUsernameContaining(nameUser).stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    public List<OrderResponse> getOrdersByDateRange(Instant startDate, Instant endDate) {

        return orderRepository.findByDateOrderBetween(Instant.parse(startDate.toString()), Instant.parse(endDate.toString())).stream()
                .map(orderMapper::toResponse)
                .toList();
    }

}
