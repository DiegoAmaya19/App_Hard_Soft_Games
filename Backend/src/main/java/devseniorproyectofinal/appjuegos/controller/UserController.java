package devseniorproyectofinal.appjuegos.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;
import devseniorproyectofinal.appjuegos.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200") // Permite la URL por defecto de Angular
public class UserController {

    // Inyeccion del servicio de User
    private final UserService userService;

    // Metodo para la creacion del usuario C -> Create
    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> userCreate(@Valid @RequestBody UserRequestDTO userRequestDTO) {

        var userResponseDTO = userService.create(userRequestDTO);

        URI location = MvcUriComponentsBuilder
                .fromMethodCall(
                        MvcUriComponentsBuilder.on(UserController.class)
                                .userReadByUuid(userResponseDTO.uuid().toString()))
                .build()
                .toUri();

        return ResponseEntity.created(location).body(userResponseDTO);
    }

    // Metodo para la lectura de datos del User R -> Read For UUID
    @GetMapping("uuid/{uuid}")
    public ResponseEntity<UserResponseDTO> userReadByUuid(@PathVariable String uuid) {

        return ResponseEntity.ok(userService.readByUuid(uuid));

    }

    // Metodo para la lectura de datos del User R -> Read for ID
    @GetMapping("view/{id}")
    public ResponseEntity<UserResponseDTO> userReadById(@PathVariable Long id) {

        return ResponseEntity.ok(userService.readById(id));

    }

    // Metodo para leer datos del user por el nombre
    @GetMapping("view/username/{username}")
    public ResponseEntity<List<UserResponseDTO>> userReadByUserName(@PathVariable String username) {

        return ResponseEntity.ok(userService.readByUsername(username));

    }

    // Metodo para leer datos del user por el tipo de user
    @GetMapping("view/type/{type}")
    public ResponseEntity<List<UserResponseDTO>> userReadByTypeUser(@PathVariable String type) {

        return ResponseEntity.ok(userService.readByTypeUser(TypeUserEnum.valueOf(type.toUpperCase())));

    }

    // Metodo para leer por name que contiene
    @GetMapping("view/name/{name}")
    public ResponseEntity<List<UserResponseDTO>> userReadByNameContaining(@PathVariable String name) {

        return ResponseEntity.ok(userService.readByName(name));

    }

    // Metodo para leer por last name
    @GetMapping("view/lastname/{lastName}")
    public ResponseEntity<List<UserResponseDTO>> userReadByLastName(@PathVariable String lastName) {

        return ResponseEntity.ok(userService.readByLastName(lastName));

    }

    // Metodo para leer por email
    @GetMapping("view/email/{email}")
    public ResponseEntity<List<UserResponseDTO>> userReadByEmail(@PathVariable String email) {

        return ResponseEntity.ok(userService.readByEmail(email));

    }

    // Metodo para leer por address
    @GetMapping("view/address/{address}")
    public ResponseEntity<List<UserResponseDTO>> userReadByAddress(@PathVariable String address) {

        return ResponseEntity.ok(userService.readByAddress(address));

    }

    // Metodo para leer por city
    @GetMapping("view/city/{city}")
    public ResponseEntity<List<UserResponseDTO>> userReadByCity(@PathVariable String city) {

        return ResponseEntity.ok(userService.readByCity(city));

    }

    // Metodo para la lectura de datos del User R -> ReadAll
    @GetMapping("view/all")
    public List<UserResponseDTO> userReadAll() {
        return userService.readAll();
    }

    // Metodo para la actualizar datos del User U -> Update
    @PutMapping("update/{uuid}")
    public ResponseEntity<UserResponseDTO> userUpdate(@Valid @PathVariable UUID uuid,
            @Valid @RequestBody UserRequestDTO userRequestDTO) {

        var userResponseDTO = userService.update(uuid, userRequestDTO);

        URI location = MvcUriComponentsBuilder
                .fromMethodCall(
                        MvcUriComponentsBuilder.on(UserController.class)
                                .userReadByUuid(userResponseDTO.uuid().toString()))
                .build()
                .toUri();
        
        return ResponseEntity.created(location).body(userResponseDTO);

    }

    // Metodo para eliminar datos del User D -> Delete
    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> userDelete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Metodo para contar el numero de usuarios
    @GetMapping("count")
    public ResponseEntity<Long> countUsers() {
        return ResponseEntity.ok(userService.countUsers());
    }
}
