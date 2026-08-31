package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import devseniorproyectofinal.appjuegos.mapper.SupplierMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;
import devseniorproyectofinal.appjuegos.repository.CategoryProductRepository;
import devseniorproyectofinal.appjuegos.repository.SupplierRepository;
import devseniorproyectofinal.appjuegos.services.SupplierService;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierMapper supplierMapper;
    private final CategoryProductRepository categoryProductRepository;
    private final SupplierRepository supplierRepository;

    @Override
    public SupplierResponseDTO createSupplier(SupplierRequestDTO supplierResquest) {

        var entity = supplierMapper.toEntity(supplierResquest);

        supplierResquest.idCategoryProducts()
                .stream()
                .forEach(i -> {

                    entity.addCategoryProduct(categoryProductRepository.findById(i)
                            .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada")));

                });

        return supplierMapper.toResponseDTO(supplierRepository.save(entity));

    }

    @Override
    public SupplierResponseDTO readById(Long id) {

        return supplierMapper.toResponseDTO(supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada")));

    }

    @Override
    public List<SupplierResponseDTO> readByCompany(String company) {

        return supplierRepository.findByCompanyContaining(company)
                .stream()
                .map(supplierMapper::toResponseDTO)
                .toList();

    }

    @Override
    public List<SupplierResponseDTO> readAll() {

        return supplierRepository.findAll()
                .stream()
                .map(supplierMapper::toResponseDTO)
                .toList();

    }

    @Override
    public SupplierResponseDTO update(Long id, SupplierRequestDTO supplierRequets) {

        var entity = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));

        entity.setNit(supplierRequets.nit());

        supplierRequets.idCategoryProducts()
                .stream()
                .forEach(i -> {

                    entity.addCategoryProduct(categoryProductRepository.findById(i)
                            .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada")));

                });

        entity.setContact(supplierRequets.contact());

        entity.setPhoneContact(supplierRequets.phoneContact());

        return supplierMapper.toResponseDTO(supplierRepository.save(entity));

    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }

    @Override
    public Long countUsers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'countUsers'");
    }

}
