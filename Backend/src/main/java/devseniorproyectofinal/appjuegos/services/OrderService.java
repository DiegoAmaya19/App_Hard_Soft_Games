package devseniorproyectofinal.appjuegos.services;

import java.sql.SQLException;
import java.time.Instant;
import java.util.List;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponse;

public interface OrderService {

    // Metodo de Read All
    List<OrderResponse> readAllOrders();
    
    // Metodo de Create
    OrderResponse createOrder(OrderRequestDTO orderRequestDTO);

    // Metodo de Read for Id
    OrderResponse readOrderById(Long id);

    // Metodo de Read for UserId
    List<OrderResponse> readOrderByUserId(Long idUser);

    // Metodo de Read for UserName
    List<OrderResponse> readOrderByUserName(String nameUser);

    // Metodo de Read for dateOrder
    List<OrderResponse> getOrdersByDateRange(Instant startDate, Instant endDate);

    // Metodo de Read for status
    List<OrderResponse> readOrderByStatus(String status);

}
