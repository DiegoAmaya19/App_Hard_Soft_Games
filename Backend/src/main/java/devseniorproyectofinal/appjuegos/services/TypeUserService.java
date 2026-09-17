package devseniorproyectofinal.appjuegos.services;

import java.util.List;

import devseniorproyectofinal.appjuegos.model.DTOs.request.TypeUserRequestDTO;
import devseniorproyectofinal.appjuegos.model.entity.TypeUser;

public interface TypeUserService {
    
    TypeUser create(TypeUserRequestDTO typeUser);

    TypeUser findById(Long id);

    List<TypeUser> findByAll();

}
