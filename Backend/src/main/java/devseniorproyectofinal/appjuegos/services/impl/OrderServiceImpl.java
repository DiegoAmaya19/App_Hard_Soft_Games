package devseniorproyectofinal.appjuegos.services.impl;

import java.time.Instant;
import java.util.List;
import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.mapper.OrderMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponse;
import devseniorproyectofinal.appjuegos.model.entity.Order;
import devseniorproyectofinal.appjuegos.model.entity.OrderDetails;
import devseniorproyectofinal.appjuegos.model.enums.OrderStatusEnum;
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
        entity.setDateOrderCreated(Instant.now());

        // Para cada detalle de la orden, verificamos que el producto exista en la base
        // de datos, si no existe lanzamos una excepción
        orderRequestDTO.orderDetailsRequestDTO().stream()
                .forEach(i -> {
                    var product = productRepository.findById(i.idProduct()).orElseThrow(
                            () -> new RuntimeException("Producto con id " + i.idProduct() + " no encontrado"));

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

        try {
            return orderMapper.toResponse(orderRepository.save(entity));
        } catch (Exception e) {
            e.getMessage();
            return null;
        }

    }

    // Busqueda de todas las ordenes
    @Override
    @Transactional
    public List<OrderResponse> readAllOrders() {

        return orderRepository.findAll().stream()
                .map(t -> {
                    try {
                        return orderMapper.toResponse(t);
                    } catch (Exception e) {
                        e.getMessage();
                        return null;
                    }
                })
                .toList();

    }

    // Busqueda por ID Order
    @Override
    @Transactional
    public OrderResponse readOrderById(Long id) {

        return orderMapper.toResponse(orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada")));

    }

    @Override
    @Transactional
    public List<OrderResponse> readOrderByUserId(Long idUser) {

        if (orderRepository.findByUserIdUser(idUser).isEmpty()) {
            throw new RuntimeException("Este usuario no tiene ordenes registradas");
        }

        return orderRepository.findByUserIdUser(idUser).stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<OrderResponse> readOrderByName(String nameUser) {

        if (orderRepository.findByUserNameOrLastName(nameUser).isEmpty()) {
            throw new RuntimeException();
        }

        return orderRepository.findByUserNameOrLastName(nameUser).stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional // TODO
    public List<OrderResponse> getOrdersByDateRange(Instant startDate, Instant endDate) {

        return orderRepository
                .findByDateOrderCreatedBetween(Instant.parse(startDate.toString()), Instant.parse(endDate.toString()))
                .stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional // TODO
    public List<OrderResponse> getOrdersByDateEndReviewRange(Instant startDate, Instant endDate) {

        return orderRepository
                .findByDateOrderEndReviewBetween(Instant.parse(startDate.toString()), Instant.parse(endDate.toString()))
                .stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional // TODO
    public List<OrderResponse> getOrdersByDateSentRange(Instant startDate, Instant endDate) {

        return orderRepository
                .findByDateOrderSentBetween(Instant.parse(startDate.toString()), Instant.parse(endDate.toString()))
                .stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional // TODO
    public List<OrderResponse> readOrderByStatus(String status) {

        if (orderRepository.findByStatus(OrderStatusEnum.valueOf(status)).isEmpty()) {
            throw new RuntimeException("Lista de ordenes vacia no coincide con valor " + status);
        }

        return orderRepository.findByStatus(OrderStatusEnum.valueOf(status)).stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional
    public OrderResponse updateOrderStatusToApproved(Long id) {

        // Verificamos y obtenemos la order por id
        var entity = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El id de la orden no existe en la BD"));

        if (entity.getStatus() == OrderStatusEnum.CREADA) {

            entity.setStatus(OrderStatusEnum.APROBADA);

            entity.setDateOrderEndReview(Instant.now());

            return orderMapper.toResponse(orderRepository.save(entity));

        } else {

            throw new IllegalArgumentException(
                    "Esta orden no se puede editar, ya se encuentra " + entity.getStatus().toString());

        }

    }

    @Override
    @Transactional
    public OrderResponse updateOrderStatusToRejected(Long id) {

        // Vericamos y obtenemos la order por id
        var entity = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El id de la orden no existe en la BD"));

        if (entity.getStatus() == OrderStatusEnum.CREADA || entity.getStatus() == OrderStatusEnum.APROBADA) {

            entity.setStatus(OrderStatusEnum.RECHAZADA);

            entity.setDateOrderEndReview(Instant.now());

            return orderMapper.toResponse(orderRepository.save(entity));

        } else {

            throw new IllegalArgumentException(
                    "Esta orden no se puede editar, ya que se encuentra " + entity.getStatus().toString());

        }

    }

    @Override
    public OrderResponse updateOrderStatusToSent(Long id) {

        // Vericamos y obtenemos la order por id
        var entity = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("El id de la orden no existe en la BD"));

        if (entity.getStatus() == OrderStatusEnum.APROBADA) {

            entity.setStatus(OrderStatusEnum.ENVIADA);

            entity.setDateOrderEndReview(Instant.now());

            return orderMapper.toResponse(orderRepository.save(entity));

        } else if (entity.getStatus() == OrderStatusEnum.CREADA) {

            throw new IllegalArgumentException(
                    "Esta orden no se puede enviar porque aun no se revisa solo esta " + entity.getStatus().toString());
        } else {

            throw new IllegalArgumentException(
                    "Esta orden no se puede editar, ya que se encuentra " + entity.getStatus().toString());

        }

    }

    @Override
    @Transactional
    public List<OrderResponse> readOrderByNameProduct(String nameProduct) {

        if (orderRepository.findByOrderDetailsProductNameProductContaining(nameProduct).isEmpty()) {

            throw new RuntimeException("Nombre del producto sin relacion asociada");

        }

        return orderRepository.findByOrderDetailsProductNameProductContaining(nameProduct)
                .stream()
                .map(orderMapper::toResponse)
                .toList();

    }

}
