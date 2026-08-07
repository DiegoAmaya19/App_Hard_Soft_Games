package devseniorproyectofinal.appjuegos.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import devseniorproyectofinal.appjuegos.model.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Buscar order por ID
    Optional<Order> findByIdOrder(Long idOrder);

    // Buscar orders por nombre
    //Optional<Order> findByNameOrder(String nameOrder);

    // Buscar orders por nombre que contiene
    //List<Order> findByNameOrderContaining(String nameOrder);

    // Buscar orders por estatus
    List<Order> findByStatus(String status);

}
