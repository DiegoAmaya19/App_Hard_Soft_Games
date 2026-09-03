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
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    private Long idSupplier;

    @Column(name = "nit")
    private String nit;

    @Builder.Default
    @ManyToMany
    @JoinTable(
            name = "supplier_category_product", // Nombre de la tabla intermedia que creará JPA
            joinColumns = @JoinColumn(name = "supplier_id"), // FK hacia Supplier
            inverseJoinColumns = @JoinColumn(name = "category_product_id") // FK hacia CategoryProduct
    )
    private List<CategoryProduct> categoryProducts = new ArrayList<>();

    @Column(name = "company")
    private String company;

    @Column(name = "contact")
    private String contact;

    @Column(name = "phone_contact")
    private String phoneContact;

}
