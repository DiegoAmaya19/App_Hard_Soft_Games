package devseniorproyectofinal.appjuegos.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

public class CategoryProduct {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCategoryProduct;

    @Column(name = "name_category_product")
    private String nameCategoryProduct;

    @Column(name = "description_category_product")
    private String descriptionCategoryProduct;

}
