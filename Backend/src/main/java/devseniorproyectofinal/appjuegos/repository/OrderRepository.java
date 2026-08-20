package devseniorproyectofinal.appjuegos.repository;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import devseniorproyectofinal.appjuegos.model.entity.Order;
import devseniorproyectofinal.appjuegos.model.enums.OrderStatusEnum;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Buecar ordenr por idUser
    List<Order> findByUserIdUser(Long idUser);

    @Query("""
                SELECT o FROM Order o
                JOIN o.user u
                JOIN u.userDetails ud
                WHERE LOWER(ud.name) LIKE LOWER(CONCAT('%', :term, '%'))
                   OR LOWER(ud.lastName) LIKE LOWER(CONCAT('%', :term, '%'))
            """)
    List<Order> findByUserNameOrLastName(@Param("term") String term);

    // Buscar orders por fecha
    List<Order> findByDateOrderCreatedBetween(Instant startDate, Instant endDate);

    List<Order> findByDateOrderEndReviewBetween(Instant startDate, Instant endDate);

    List<Order> findByDateOrderSentBetween(Instant startDate, Instant endDate);

    // Buscar orders por estatus
    List<Order> findByStatus(OrderStatusEnum status);

    List<Order> findByOrderDetailsProductNameProductContaining(String nameProduct);

}
