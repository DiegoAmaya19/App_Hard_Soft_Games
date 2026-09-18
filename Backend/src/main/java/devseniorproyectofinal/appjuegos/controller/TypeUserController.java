package devseniorproyectofinal.appjuegos.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devseniorproyectofinal.appjuegos.model.DTOs.request.TypeUserRequestDTO;
import devseniorproyectofinal.appjuegos.model.entity.TypeUser;
import devseniorproyectofinal.appjuegos.services.TypeUserService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor 
@RequestMapping("/api/typeuser")
public class TypeUserController {

    private final TypeUserService typeUserService;

    @PostMapping("/create")
    public TypeUser createTypeUser(@RequestBody TypeUserRequestDTO typeUser) {

        return typeUserService.create(typeUser);

    }

}
