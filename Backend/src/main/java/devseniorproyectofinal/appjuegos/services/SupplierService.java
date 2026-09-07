package devseniorproyectofinal.appjuegos.services;

import java.util.List;

import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;

public interface SupplierService {

    // Metodo de Create
    SupplierResponseDTO createSupplier(SupplierRequestDTO supplierRequest);

    // Metodo de Read for Id
    SupplierResponseDTO readById(Long id);

    // Metodo de Read for Nit
    SupplierResponseDTO readByNit(String nit);

    // Metodo de Read for username
    List<SupplierResponseDTO> readByCompany(String company);

    // Metodo de Read for Contact
    List<SupplierResponseDTO> readByContact(String contact);

    // Metodo de Raad All
    List<SupplierResponseDTO> readAll();

    // Metodo de Count
    Long countSuppliers();

    // Metodo de Read for CategoryProduct
    List<SupplierResponseDTO> readByCategory(String nameProduct);

    // Metodo for Update
    SupplierResponseDTO update(Long id, SupplierRequestDTO supplierRequest);

    // Metodo de Delete
    void delete(Long id);

    List<Long> idsCategories();

}
