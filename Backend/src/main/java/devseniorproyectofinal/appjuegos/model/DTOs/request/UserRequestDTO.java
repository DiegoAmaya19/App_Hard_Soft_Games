package devseniorproyectofinal.appjuegos.model.DTOs.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record UserRequestDTO(

    @NotBlank(message = "User name es obligatorio")
    @Pattern(regexp = "^[a-zA-Z1-9]{2,50}$")
    String username,

    @NotBlank(message = "Password es obligatorio")
    @Pattern(regexp = "^[a-zA-Z0-9@$._!#]{8,15}$")
    String password,

    @NotNull(message = "Type user es obligatorio")
    Long idTypeUser,

    @NotNull(message = "Es obligatorio los detalles del usuario")
    UserDetailsRequestDTO userDetailsRequestDTO

) {}