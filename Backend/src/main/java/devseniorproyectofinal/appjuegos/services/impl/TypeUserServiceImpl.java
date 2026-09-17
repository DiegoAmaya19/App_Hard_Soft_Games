package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import devseniorproyectofinal.appjuegos.model.DTOs.request.TypeUserRequestDTO;
import devseniorproyectofinal.appjuegos.model.entity.TypeUser;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;
import devseniorproyectofinal.appjuegos.repository.TypeUserRepository;
import devseniorproyectofinal.appjuegos.services.TypeUserService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class TypeUserServiceImpl implements TypeUserService {

    private final TypeUserRepository typeUserRepository;

    @Override
    @Transactional
    public TypeUser create(TypeUserRequestDTO typeUser) {
        
        var typeUserEntity = TypeUser.builder()
                .typeUser(TypeUserEnum.valueOf(typeUser.typeUser()))
                .build();

        return typeUserRepository.save(typeUserEntity);

    }

    @Override
    @Transactional
    public TypeUser findById(Long id) {

        var typeUserEntity = typeUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TypeUser", "id", id));

        return typeUserEntity;

    }

    @Override
    @Transactional
    public List<TypeUser> findByAll() {
        
        return typeUserRepository.findAll();
        
    }

}
