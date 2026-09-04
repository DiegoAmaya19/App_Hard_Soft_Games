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

import devseniorproyectofinal.appjuegos.model.DTOs.request.ProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.ProductResponseDTO;
import devseniorproyectofinal.appjuegos.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products")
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

    // Metodo para la lectura de datos del Product R -> Read for ID
    @GetMapping("view/{id}")
    public ResponseEntity<ProductResponseDTO> productReadById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.readProductById(id));
    }

    // Metodo para la lectura de datos del Product R -> Read for UUID
    @GetMapping("view/uuid/{uuid}")
    public ResponseEntity<ProductResponseDTO> productReadByUuid(@PathVariable String uuid) {
        return ResponseEntity.ok(productService.readProductByUuid(uuid));
    }

    // Metodo para la lectura de datos del Product R -> Read for Name
    @GetMapping("view/name/{name}")
    public ResponseEntity<ProductResponseDTO> productReadByName(@PathVariable String name) {
        return ResponseEntity.ok(productService.readProductByName(name));
    }

    // Metodo para la lectura de datos del Product R -> Read for Name Containing
    @GetMapping("view/name/containing/{name}")
    public ResponseEntity<List<ProductResponseDTO>> productReadByNameContaining(@PathVariable String name) {
        var products = productService.readProductByNameContaining(name);
        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(products);
    }

    // Metodo para la lectura de datos del product R -> Read for Type
    // @GetMapping("view/type/{type}")
    // public ResponseEntity<List<ProductResponseDTO>> productReadByType(@PathVariable String type) {

    //     var typeEnum = TypeProductEnum.valueOf(type.toUpperCase());

    //     var products = productService.readProductByTypeProduct(typeEnum);
    //     if (products.isEmpty()) {
    //         return ResponseEntity.noContent().build();
    //     }

    //     return ResponseEntity.ok(products);

    // }

    // Metodo para la lectura de datos del product R -> Read for Price
    @GetMapping("view/price/{price}")
    public ResponseEntity<List<ProductResponseDTO>> productReadByPrice(@PathVariable double price) {

        var products = productService.readProductByPrice(price);

        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(products);

    }

    // Metodo para la lectura de datos del product R -> Read for Stock
    @GetMapping("view/stock/{stock}")
    public ResponseEntity<List<ProductResponseDTO>> productReadByStock(@PathVariable int stock) {

        var products = productService.readProductByStock(stock);

        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(products);

    }

    // Metodo para la lectura de datos del product R -> Read for Stock orden
    // Ascendente
    @GetMapping("view/stock/asc")
    public ResponseEntity<List<ProductResponseDTO>> productReadByStockAsc() {

        var products = productService.readProductByStockAsc();

        if (products.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(products);

    }

    // Metodo para la lectura de todos los productos R -> Read All
    @GetMapping("view/all")
    public ResponseEntity<Iterable<ProductResponseDTO>> productReadAll() {
        return ResponseEntity.ok(productService.readAllProducts());
    }

    // Metodo para la actualizacion de un producto U -> Update
    @PutMapping("update/{id}")
    public ResponseEntity<ProductResponseDTO> productUpdate(@PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO productRequestDTO) {

        return ResponseEntity.ok(productService.updateProduct(id, productRequestDTO));

    }

    // Metodo para la eliminacion de un producto D -> Delete
    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> productDelete(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

}