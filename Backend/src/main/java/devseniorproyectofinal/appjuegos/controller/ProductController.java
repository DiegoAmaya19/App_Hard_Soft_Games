package devseniorproyectofinal.appjuegos.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.ProductResponseDTO;
import devseniorproyectofinal.appjuegos.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductController {

    private final ProductService productService;

    // Metodo para la creacion de un producto C -> Create
    @PostMapping("/register")
    public ResponseEntity<ProductResponseDTO> registerProduct(@Valid @RequestBody ProductRequestDTO productRequestDTO) {

        var productResponseDTO = productService.createProduct(productRequestDTO);

        URI location = MvcUriComponentsBuilder
                .fromMethodCall(
                        MvcUriComponentsBuilder.on(ProductController.class)
                                .productReadByUuid(productResponseDTO.uuid().toString()))
                .build()
                .toUri();

        return ResponseEntity.created(location).body(productResponseDTO);
    }

    // Metodo para la lectura de datos del Product R -> Read for UUID
    @GetMapping("/uuid/{uuid}")
    public ResponseEntity<ProductResponseDTO> productReadByUuid(@PathVariable String uuid) {
        return ResponseEntity.ok(productService.readProductByUuid(uuid));
    }

    // Metodo para la lectura de todos los productos R -> Read All
    @GetMapping("/all")
    public ResponseEntity<Iterable<ProductResponseDTO>> productReadAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(productService.readAllProducts(pageable));
    }

    // Metodo para la lectura de datos del Product R -> Read for Name Containing
    @GetMapping("/name")
    public ResponseEntity<List<ProductResponseDTO>> productReadByNameContaining(
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("nameProduct").ascending());

        var products = productService.readProductByName(name, pageable);
        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }

    // Metodo para la lectura de datos del product R -> Read for Category Product
    @GetMapping("/categoryproduct/{categoryProduct}")
    public ResponseEntity<List<ProductResponseDTO>> productReadByCategoryProduct(@PathVariable String categoryProduct) {

        return ResponseEntity.ok(productService.readProductByNameCategoryProduct(categoryProduct));

    }

    // Metodo para la lectura de datos del product R -> Read for Price
    @GetMapping("/price/{price}")
    public ResponseEntity<List<ProductResponseDTO>> productReadByPrice(@PathVariable double price) {

        var products = productService.readProductByPrice(price);

        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(products);

    }

    // Metodo para la lectura de datos del product R -> Read for Reference
    @GetMapping("/reference/{reference}")
    public ResponseEntity<ProductResponseDTO> productReadByReference(@PathVariable String reference) {

        return ResponseEntity.ok(productService.readProductByReference(reference));

    }

    // Metodo para la lectura de datos del product R -> Read for Stock
    @GetMapping("/stock/{stock}")
    public ResponseEntity<List<ProductResponseDTO>> productReadByStock(@PathVariable int stock) {

        var products = productService.readProductByStock(stock);

        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(products);

    }

    // Metodo para la lectura de datos del product R -> Read for Stock orden
    // Ascendente
    @GetMapping("/stock/asc")
    public ResponseEntity<List<ProductResponseDTO>> productReadByStockAsc(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        var products = productService.readProductByStockAsc(pageable);

        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(products);

    }

    // Metodo para la actualizacion de un producto U -> Update
    @PutMapping("/update/{uuid}")
    public ResponseEntity<ProductResponseDTO> productUpdate(@PathVariable String uuid,
            @Valid @RequestBody ProductRequestDTO productRequestDTO) {

        var productResponseDTO = productService.updateProduct(UUID.fromString(uuid), productRequestDTO);

        URI location = MvcUriComponentsBuilder
                .fromMethodCall(
                        MvcUriComponentsBuilder.on(ProductController.class)
                                .productReadByUuid(productResponseDTO.uuid().toString()))
                .build()
                .toUri();

        return ResponseEntity.created(location).body(productResponseDTO);

    }

    // Metodo para la eliminacion de un producto D -> Delete
    @DeleteMapping("/delete/{uuid}")
    public ResponseEntity<Void> productDelete(@PathVariable String uuid) {

        productService.deleteProduct(uuid);

        return ResponseEntity.noContent().build();

    }

    @GetMapping("/count")
    public ResponseEntity<Long> countProducts() {
        Long count = productService.countProducts();
        return ResponseEntity.ok(count);
    }

}