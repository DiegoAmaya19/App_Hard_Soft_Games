package devseniorproyectofinal.appjuegos.model.DTOs.request;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

// DTO request
public record OrderRequestDTO(

    @NotNull(message = "Id user es obligatorio")
    Long idUser,

    @NotEmpty(message = "OrderDetails es obligatorio")
    @Valid
    List<OrderDetailsRequestDTO> orderDetailsRequestDTO

) {}
