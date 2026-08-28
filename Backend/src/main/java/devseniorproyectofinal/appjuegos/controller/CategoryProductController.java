package devseniorproyectofinal.appjuegos.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import devseniorproyectofinal.appjuegos.model.DTOs.request.CategoryProductRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.CategoryProductResponseDTO;
import devseniorproyectofinal.appjuegos.services.CategoryProductService;
import lombok.AllArgsConstructor;

@RestController()
@RequestMapping("api/categoryproduct")
@AllArgsConstructor
public class CategoryProductController {


    private final CategoryProductService categoryProductService;
    
    @PostMapping("/create")
    public ResponseEntity<CategoryProductResponseDTO> createCategoryProduct(@RequestBody CategoryProductRequestDTO categoryProduct){

        var newCategoryProduct = categoryProductService.createCategoryProduct(categoryProduct);

        return ResponseEntity.ok(newCategoryProduct);

    }

}
