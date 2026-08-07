package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UserDetailsRequestDTO(

    @NotBlank(message = "Name es obligatorio")
    @Pattern(regexp = "^[A-Z]{2,50}$")
    String name,

    @NotBlank(message = "Last Name es obligatorio")
    @Pattern(regexp = "^[A-Z]{2,50}$")
    String lastName,

    @NotBlank(message = "Email es obligatorio")
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")
    String email,

    @NotBlank(message = "Address es obligatorio")
    @Pattern(regexp = "^[A-Za-z0-9\\s\\-]{5,100}$")
    String address,

    @NotBlank(message = "Phone es obligatorio")
    @Pattern(regexp = "^[0-9]{10}$")
    String phone,
    
    @NotBlank(message = "City es obligatorio")
    @Pattern(regexp = "^[A-Za-z\\s]{2,50}$")
    String city
    
) {
}