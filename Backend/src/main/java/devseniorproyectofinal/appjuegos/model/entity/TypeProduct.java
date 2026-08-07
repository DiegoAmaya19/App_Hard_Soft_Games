package devseniorproyectofinal.appjuegos.model.entity;

import devseniorproyectofinal.appjuegos.model.enums.TypeProductEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "type_product")
public class TypeProduct {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTypeProduct;

    @Enumerated(EnumType.STRING)
    @Column(name="type_product", nullable = false)
    private TypeProductEnum typeProduct;

}