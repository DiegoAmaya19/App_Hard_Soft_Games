package devseniorproyectofinal.appjuegos.services;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponse;

public interface OrderService {
    
    //Metodo de Create
    OrderResponse createOrder(OrderRequestDTO orderRequestDTO);

    // Metodo de Read for Id
    // void readOrderById(Long id);

    // // Metodo de Read for status
    // void readOrderByStatus(String status);

    // Metodo de Read All
    void readAllOrders();

}
