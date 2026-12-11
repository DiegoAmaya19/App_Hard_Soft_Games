package devseniorproyectofinal.appjuegos.model.DTOs.request;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

// DTO request
public record OrderRequestDTO(

    @NotNull(message = "Id user es obligatorio")
    Long idUser,

    @NotBlank(message = "OrderDetails es obligatorio")
    List<OrderDetailsRequestDTO> orderDetailsRequestDTO

) {}
