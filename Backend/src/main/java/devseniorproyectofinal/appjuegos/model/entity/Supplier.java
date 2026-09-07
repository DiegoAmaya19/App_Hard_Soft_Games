package devseniorproyectofinal.appjuegos.model.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad que representa un proveedor de productos en la base de datos.
 *
 * <p>Un proveedor puede estar asociado con una o varias categorías de
 * productos.</p>
 */

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "supplier")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    /** Identificador único del proveedor. */
    private Long idSupplier;

    @Column(name = "nit")
    /** Número de identificación tributaria del proveedor. */
    private String nit;

    @Builder.Default
    @ManyToMany
    @JoinTable(name = "supplier_category_product", // Nombre de la tabla intermedia que creará JPA
            joinColumns = @JoinColumn(name = "supplier_id"), // FK hacia Supplier
            inverseJoinColumns = @JoinColumn(name = "category_product_id") // FK hacia CategoryProduct
    )
        /** Categorías de productos asociadas con el proveedor. */
    private List<CategoryProduct> categoryProducts = new ArrayList<>();

    @Column(name = "company")
        /** Nombre de la empresa proveedora. */
    private String company;

    @Column(name = "contact")
        /** Nombre de la persona de contacto del proveedor. */
    private String contact;

    @Column(name = "phone_contact")
        /** Número telefónico de contacto del proveedor. */
    private String phoneContact;

}
