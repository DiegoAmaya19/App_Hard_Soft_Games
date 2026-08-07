package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.*;

// DTO request
public record OrderRequestDTO(

    @NotBlank(message = "Date es obligatorio")
    Long idUser,
    
    @NotBlank(message = "Status es obligatorio")
    @Pattern(regexp = "^[A-Z]{5,20}$", message = "Falle en el formato")
    String status,

    @NotBlank(message = "TotalAmount es obligatorio")
    Double totalAmount

) {}
