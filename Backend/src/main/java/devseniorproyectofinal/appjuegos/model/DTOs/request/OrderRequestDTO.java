package devseniorproyectofinal.appjuegos.model.DTOs.request;

import java.util.List;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

// DTO request
public record OrderRequestDTO(

    @NotNull(message = "Id user es obligatorio")
    Long idUser,
    
    @NotBlank(message = "Status es obligatorio")
    @Pattern(regexp = "^[A-Z]{5,20}$", message = "Falla en el formato")
    String status,

    @NotBlank(message = "OrderDetails es obligatorio")
    List<OrderDetailsRequestDTO> orderDetailsRequestDTO

) {}
