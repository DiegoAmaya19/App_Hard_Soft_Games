package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

// DTO request
public record OrderRequestDTO(

    @NotBlank(message = "Id user es obligatorio")
    Long idUser,
    
    @NotBlank(message = "Status es obligatorio")
    @Pattern(regexp = "^[A-Z]{5,20}$", message = "Falle en el formato")
    String status,

    @NotBlank(message = "OrderDetails es obligatorio")
    OrderDetailsRequestDTO orderDetailsRequestDTO

) {}
