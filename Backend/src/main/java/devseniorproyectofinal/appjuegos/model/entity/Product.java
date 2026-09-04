package devseniorproyectofinal.appjuegos.model.entity;

import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.AccessLevel;

/**
 * Entidad de producto que representa un producto en la base de datos.
 * @param idProduct Identificador único del producto.
 * @param uuid Identificador único universal del producto.
 * @param nameProduct Nombre del producto.
 * @param categoryProduct Categoría a la que pertenece el producto.
 * @param stock Cantidad de stock disponible del producto.
 * @param productDetails Detalles adicionales del producto.
 * Product
 */

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "product")
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    @Column(updatable = false)
    private Long idProduct;

    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "uuid", nullable = false, unique = true, updatable = false)
    @Setter(AccessLevel.NONE)
    private UUID uuid;

    @Column(name = "name_product", length = 70, nullable = false)
    private String nameProduct;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_category_product")
    private CategoryProduct categoryProduct;

    @Column(name = "stock")
    private int stock;

    @OneToOne(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private ProductDetails productDetails;
    
}
