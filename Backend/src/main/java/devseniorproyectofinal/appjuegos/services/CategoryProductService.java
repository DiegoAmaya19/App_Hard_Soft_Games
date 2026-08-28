package devseniorproyectofinal.appjuegos.services;

import devseniorproyectofinal.appjuegos.model.DTOs.request.CategoryProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.CategoryProductResponseDTO;

public interface CategoryProductService {

    // Metodo de Read All
    // List<OrderResponse> readAllOrders();

    // Metodo de Create
    CategoryProductResponseDTO createCategoryProduct(CategoryProductRequestDTO categoryProductRequestDTO);

    // // Metodo de Read for Id
    // OrderResponse readOrderById(Long id);

    // // Metodo de Read for UserId
    // List<OrderResponse> readOrderByUserId(Long idUser);

    // // Metodo de Read for UserName
    // List<OrderResponse> readOrderByName(String nameUser);

    // // Metodo de Read for dateOrder
    // List<OrderResponse> getOrdersByDateRange(Instant startDate, Instant endDate);

    // List<OrderResponse> getOrdersByDateEndReviewRange(Instant startDate, Instant
    // endDate);

    // List<OrderResponse> getOrdersByDateSentRange(Instant startDate, Instant
    // endDate);

    // // Metodo de Read for status
    // List<OrderResponse> readOrderByStatus(String status);

    // // Metodo de Read for NameProduct
    // List<OrderResponse> readOrderByNameProduct(String nameProduct);

    // // Metodo Cambio de estado a APROVADO
    // OrderResponse updateOrderStatusToApproved(Long id);

    // // Metodo Cambio de estado a RECHAZADO
    // OrderResponse updateOrderStatusToRejected(Long id);

    // // Metodo Cambio de estado a ENVIADA
    // OrderResponse updateOrderStatusToSent(Long id);

}
