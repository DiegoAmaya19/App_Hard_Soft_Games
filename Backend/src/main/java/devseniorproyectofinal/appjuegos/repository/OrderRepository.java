package devseniorproyectofinal.appjuegos.repository;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import devseniorproyectofinal.appjuegos.model.entity.Order;
import devseniorproyectofinal.appjuegos.model.enums.OrderStatusEnum;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Buecar ordenr por idUser
    List<Order> findByUserIdUser(Long idUser);

    // Buscar orders por nameUser
    List<Order> findByUserUsernameContaining(String nameUser);
    
    // Buscar orders por fecha
    List<Order> findByDateOrderBetween(Instant startDate, Instant endDate);
    
    // Buscar orders por estatus
    List<Order> findByStatus(OrderStatusEnum status);
    
}
