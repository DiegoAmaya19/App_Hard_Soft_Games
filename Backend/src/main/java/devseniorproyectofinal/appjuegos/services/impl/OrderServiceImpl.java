package devseniorproyectofinal.appjuegos.services.impl;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import devseniorproyectofinal.appjuegos.mapper.OrderMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponse;
import devseniorproyectofinal.appjuegos.model.entity.Order;
import devseniorproyectofinal.appjuegos.model.entity.OrderDetails;
import devseniorproyectofinal.appjuegos.model.entity.Product;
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
    public int getAvailableStock(Long idProduct) {

        var entity = this.productRepository.findById(idProduct)
                .orElseThrow(() -> new ResourceNotFoundException("Producto", "id", idProduct));

        return entity.getStock();
    }

    @Override
    @Transactional
    public OrderResponse createOrder(OrderRequestDTO orderRequestDTO) {

        // Comvertimos el DTO a entity para poder persistirlo en la base de datos
        Order entity = orderMapper.toEntity(orderRequestDTO);

        // Asignamos Status por inicial
        entity.setStatus(OrderStatusEnum.CREADA);

        // Verificamos que el usuario exista en la base de datos
        // si no existe lanzamos una excepción
        entity.setUser(userRepository.findById(orderRequestDTO.idUser())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", orderRequestDTO.idUser())));

        // Seteamos la fecha de creación de la orden
        entity.setDateOrderCreated(Instant.now());

        // 1. Extraemos todos los IDs de los ordersDetails
        Set<Long> productIds = orderRequestDTO.orderDetailsRequestDTO().stream()
                .map(dto -> dto.idProduct())
                .collect(Collectors.toSet());

        // 2. Traemos todos los productos en UNA SOLA consulta SQL (WHERE id IN (...))
        Map<Long, Product> productMap = productRepository.findAllById(productIds)
                .stream()
                .collect(Collectors.toMap(product -> product.getIdProduct(), p -> p));

        // 3. Validamos que estén todos
        if (productMap.size() != productIds.size()) {
            throw new ResourceNotFoundException("Uno o más productos no fueron encontrados");
        }

        // 5. Construimos los detalles
        orderRequestDTO.orderDetailsRequestDTO()
                .forEach(i -> {

                    if (productMap.get(i.idProduct()).getStock() < i.quantity()) {
                        throw new IllegalArgumentException("El Stock no es suficiente");
                    }

                    Product product = productMap.get(i.idProduct());

                    product.setStock(productMap.get(i.idProduct()).getStock() - i.quantity());
                    
                    entity.addOrderDetail(
                            OrderDetails.builder()
                                    .order(entity)
                                    .product(product)
                                    .quantity(i.quantity())
                                    .build());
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
        return orderMapper.toResponse(orderRepository.save(entity));

    }

    // Busqueda de todas las ordenes
    @Override
    @Transactional
    public List<OrderResponse> readAllOrders() {

        return orderRepository.findAll().stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    // Busqueda por ID Order
    @Override
    @Transactional
    public OrderResponse readOrderById(Long id) {

        return orderMapper.toResponse(orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order","id",id)));

    }

    @Override
    @Transactional
    public List<OrderResponse> readOrderByUserId(Long idUser) {

        return orderRepository.findByUserIdUser(idUser).stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public List<OrderResponse> readOrderByName(String name) {

        return orderRepository.findByUserNameOrLastName(name).stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional // TODO revisar con el Frontend
    public List<OrderResponse> getOrdersByDateRange(Instant startDate, Instant endDate) {

        return orderRepository
                .findByDateOrderCreatedBetween(startDate, endDate)
                .stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional // TODO revisar con el Frontend
    public List<OrderResponse> getOrdersByDateEndReviewRange(Instant startDate, Instant endDate) {

        return orderRepository
                .findByDateOrderEndReviewBetween(startDate, endDate)
                .stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional // TODO revisar con el Frontend
    public List<OrderResponse> getOrdersByDateSentRange(Instant startDate, Instant endDate) {

        return orderRepository
                .findByDateOrderSentBetween(startDate, endDate)
                .stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional
    public List<OrderResponse> readOrderByStatus(String status) {

        OrderStatusEnum statusEnum;

        try {
            statusEnum = OrderStatusEnum.valueOf(status);
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException("Valor no válido: " + status);
        }

        return orderRepository.findByStatus(statusEnum).stream()
                .map(orderMapper::toResponse)
                .toList();

    }

    @Override
    @Transactional
    public OrderResponse updateOrderStatusToApproved(Long id) {

        // Verificamos y obtenemos la order por id
        var entity = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El id de la orden no existe en la BD"));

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

        // Verificamos y obtenemos la order por id
        var entity = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El id de la orden no existe en la BD"));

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
    @Transactional
    public OrderResponse updateOrderStatusToSent(Long id) {

        // Vericamos y obtenemos la order por id
        var entity = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("El id de la orden no existe en la BD"));

        if (entity.getStatus() == OrderStatusEnum.APROBADA) {

            entity.setStatus(OrderStatusEnum.ENVIADA);

            entity.setDateOrderSent(Instant.now());

            return orderMapper.toResponse(orderRepository.save(entity));

        } else if (entity.getStatus() == OrderStatusEnum.CREADA) {

            throw new IllegalArgumentException(
                    "Esta orden no se puede enviar porque aun no se revisa, solo esta "
                            + entity.getStatus().toString());
        } else {

            throw new IllegalArgumentException(
                    "Esta orden no se puede editar, ya que se encuentra " + entity.getStatus().toString());

        }

    }

    @Override
    @Transactional
    public List<OrderResponse> readOrderByNameProduct(String nameProduct) {

        return orderRepository.findByOrderDetailsProductNameProductContaining(nameProduct)
                .stream()
                .map(orderMapper::toResponse)
                .toList();

    }

}
