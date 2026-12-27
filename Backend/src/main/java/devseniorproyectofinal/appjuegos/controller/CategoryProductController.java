package devseniorproyectofinal.appjuegos.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;

// import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import devseniorproyectofinal.appjuegos.model.DTOs.request.CategoryProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.CategoryProductResponseDTO;
import devseniorproyectofinal.appjuegos.services.CategoryProductService;
import lombok.AllArgsConstructor;

@RestController()
@RequestMapping("api/categoryproduct")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class CategoryProductController {

    // @Value("${APP_ALLOWED_ORIGINS}")
    // private String allowedOrigins;

    private final CategoryProductService categoryProductService;

    @PostMapping("/create")
    public ResponseEntity<CategoryProductResponseDTO> createCategoryProduct(
            @RequestBody CategoryProductRequestDTO categoryProduct) {

        var newCategoryProduct = categoryProductService.createCategoryProduct(categoryProduct);

        URI location = MvcUriComponentsBuilder
                .fromMethodCall(
                        MvcUriComponentsBuilder.on(CategoryProductController.class)
                                .getCategoryProductById(newCategoryProduct.idCategoryProduct()))
                .build()
                .toUri();

        return ResponseEntity.created(location).body(newCategoryProduct);

    }

    @GetMapping("/all")
    public ResponseEntity<List<CategoryProductResponseDTO>> getAllCategoryProducts() {

        return ResponseEntity.ok(categoryProductService.readAllCategoryProduct());

    }

    @GetMapping("/id/{id}")
    public ResponseEntity<CategoryProductResponseDTO> getCategoryProductById(@PathVariable Long id) {

        return ResponseEntity.ok(categoryProductService.readCategoryProductById(id));

    }

    @GetMapping("/namecategory/{nameCategory}")
    public ResponseEntity<List<CategoryProductResponseDTO>> getCategoryProductsByName(
            @PathVariable String nameCategory) {

        return ResponseEntity.ok(categoryProductService.readOrderByName(nameCategory));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CategoryProductResponseDTO> updateCategoryProduct(@PathVariable Long id,
            @RequestBody CategoryProductRequestDTO categoryProduct) {

        var updateCategoryProduct = categoryProductService.update(id, categoryProduct);

        URI location = MvcUriComponentsBuilder
                .fromMethodCall(
                        MvcUriComponentsBuilder.on(CategoryProductController.class)
                                .getCategoryProductById(updateCategoryProduct.idCategoryProduct()))
                .build()
                .toUri();

        return ResponseEntity.created(location).body(updateCategoryProduct);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCategoryProduct(@PathVariable Long id) {

        categoryProductService.delete(id);

        return ResponseEntity.noContent().build();

    }

}
