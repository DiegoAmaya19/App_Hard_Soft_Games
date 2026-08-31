package devseniorproyectofinal.appjuegos.services.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import devseniorproyectofinal.appjuegos.mapper.SupplierMapper;
import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.CategoryProduct;
import devseniorproyectofinal.appjuegos.model.entity.Supplier;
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
    public SupplierResponseDTO createSupplier(SupplierRequestDTO supplierRequest) {

        // 1. Obtener la lista de IDs solicitados
        List<Long> categoryIds = supplierRequest.idCategoryProducts();

        // 2. Buscar todas las categorías existentes en la BD de una sola consulta
        List<CategoryProduct> categories = categoryProductRepository.findAllById(categoryIds);

        // 3. Validar si faltó alguna categoría por encontrar
        if (categories.size() != categoryIds.size()) {
            throw new ResourceNotFoundException("Una o más categorías no fueron encontradas en la base de datos");
        }

        // 4. Mapear DTO a Entidad Supplier
        Supplier supplier = supplierMapper.toEntity(supplierRequest);

        // 5. Asignar las categorías encontradas al Supplier
        supplier.setCategoryProducts(categories);

        // 6. Guardar el proveedor (JPA insertará en 'supplier' y en la tabla intermedia
        // 'supplier_category_product')
        Supplier savedSupplier = supplierRepository.save(supplier);

        // 7. Retornar el DTO de respuesta
        return supplierMapper.toResponseDTO(savedSupplier);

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

        // var entity = supplierRepository.findById(id)
        // .orElseThrow(() -> new ResourceNotFoundException("Categoria no encontrada"));

        // entity.setNit(supplierRequets.nit());

        // supplierRequets.idCategoryProducts()
        // .stream()
        // .forEach(i -> {

        // entity.addCategoryProduct(categoryProductRepository.findById(i)
        // .orElseThrow(() -> new ResourceNotFoundException("Categoria no
        // encontrada")));

        // });

        // entity.setContact(supplierRequets.contact());

        // entity.setPhoneContact(supplierRequets.phoneContact());

        return null;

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
