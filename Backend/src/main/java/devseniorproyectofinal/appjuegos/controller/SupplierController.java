package devseniorproyectofinal.appjuegos.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import devseniorproyectofinal.appjuegos.model.DTOs.request.SupplierRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.SupplierResponseDTO;
import devseniorproyectofinal.appjuegos.services.SupplierService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/supplier")
public class SupplierController {

    private final SupplierService supplierService;

    @PostMapping("/create")
    public ResponseEntity<SupplierResponseDTO> createSupplier(@Valid @RequestBody SupplierRequestDTO supplier) {

        var supplierResponseDTO = supplierService.createSupplier(supplier);

        URI location = MvcUriComponentsBuilder
                .fromMethodCall(
                        MvcUriComponentsBuilder.on(SupplierController.class)
                                .readById(supplierResponseDTO.idSupplier()))
                .build()
                .toUri();

        return ResponseEntity.created(location).body(supplierResponseDTO);

    }

    @GetMapping("/id/{id}")
    public ResponseEntity<SupplierResponseDTO> readById(@PathVariable Long id) {

        return ResponseEntity.ok(supplierService.readById(id));

    }

    @GetMapping("/company/{company}")
    public ResponseEntity<List<SupplierResponseDTO>> readByCompany(@PathVariable String company) {

        return ResponseEntity.ok(supplierService.readByCompany(company));

    }

    @GetMapping("/all")
    public ResponseEntity<List<SupplierResponseDTO>> readAll() {

        return ResponseEntity.ok(supplierService.readAll());

    }

    @GetMapping("count")
    public ResponseEntity<Long> countSuppliers() {

        return ResponseEntity.ok(supplierService.countSuppliers());

    }

    @GetMapping("/namecategory/{nameCategory}")
    public ResponseEntity<List<SupplierResponseDTO>> readByNameCategory(@PathVariable String nameCategory) {

        return ResponseEntity.ok(supplierService.readByCategory(nameCategory));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SupplierResponseDTO> update(@PathVariable Long id,
            @RequestBody SupplierRequestDTO supllSupplierRequestDTO) {

        return ResponseEntity.ok(supplierService.update(id, supllSupplierRequestDTO));

    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {

        supplierService.delete(id);

    }

}
