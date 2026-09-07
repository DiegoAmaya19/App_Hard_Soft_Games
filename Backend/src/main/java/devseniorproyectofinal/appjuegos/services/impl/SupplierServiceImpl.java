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
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierMapper supplierMapper;
    private final CategoryProductRepository categoryProductRepository;
    private final SupplierRepository supplierRepository;

    @Override
    @Transactional
    public SupplierResponseDTO createSupplier(SupplierRequestDTO supplierRequest) {

        // 1. Obtener la lista de IDs solicitados
        List<Long> categoryIds = supplierRequest.idCategoryProducts();

        // 2. Buscar todas las categorías existentes en la BD de una sola consulta
        List<CategoryProduct> categories = categoryProductRepository.findAllById(categoryIds);

        // 3. Validar si faltó alguna categoría por encontrar
        if (categories.size() != categoryIds.size()) {
            throw new ResourceNotFoundException("CategoryProduct", "idCategoryProduct", categoryIds);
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
    @Transactional
    public SupplierResponseDTO readById(Long id) {

        return supplierMapper.toResponseDTO(supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier", "id", id)));

    }

    @Override
    @Transactional
    public SupplierResponseDTO readByNit(String nit) {

        Supplier supplier = supplierRepository.findByNit(nit);
        if (supplier == null) {
            throw new ResourceNotFoundException("Supplier", "Nit", nit);
        }

        return supplierMapper.toResponseDTO(supplier);

    }

    @Override
    @Transactional
    public List<SupplierResponseDTO> readByCompany(String company) {

        return supplierRepository.findByCompanyContainingIgnoreCase(company)
                .stream()
                .map(supplierMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<SupplierResponseDTO> readByContact(String contact) {

        return supplierRepository.findByContactContainingIgnoreCase(contact)
                .stream()
                .map(supplierMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public List<SupplierResponseDTO> readAll() {

        return supplierRepository.findAll()
                .stream()
                .map(supplierMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public Long countSuppliers() {

        return supplierRepository.count();

    }

    @Override
    @Transactional
    public SupplierResponseDTO update(Long id, SupplierRequestDTO supplierRequest) {

        var entity = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Supplier", "id", id));

        entity.setNit(supplierRequest.nit());

        List<Long> categoryIds = supplierRequest.idCategoryProducts();

        List<CategoryProduct> categories = categoryProductRepository.findAllById(categoryIds);

        // Validar si faltó alguna categoría por encontrar
        if (categories.size() != categoryIds.size()) {
            throw new ResourceNotFoundException("CategoryProduct", "idCategoryProduct", categoryIds);
        }

        entity.setCategoryProducts(categories);

        entity.setCompany(supplierRequest.company());

        entity.setContact(supplierRequest.contact());

        entity.setPhoneContact(supplierRequest.phoneContact());

        var entitySave = supplierRepository.save(entity);

        return supplierMapper.toResponseDTO(entitySave);

    }

    @Override
    @Transactional
    public List<SupplierResponseDTO> readByCategory(String nameProduct) {

        return supplierRepository.findByCategoryProductsNameCategoryProductContainingIgnoreCase(nameProduct).stream()
                .map(supplierMapper::toResponseDTO)
                .toList();

    }

    @Override
    @Transactional
    public void delete(Long id) {

        supplierRepository.deleteById(id);

    }

    @Override
    public List<Long> idsCategories() {

        return supplierRepository.findAll().stream()
                .flatMap(supplier -> supplier.getCategoryProducts().stream())
                .filter(category -> category != null)
                .map(category -> category.getIdCategoryProduct())
                .distinct()
                .toList();
    }

}
