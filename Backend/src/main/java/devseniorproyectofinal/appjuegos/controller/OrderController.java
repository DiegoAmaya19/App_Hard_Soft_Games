package devseniorproyectofinal.appjuegos.controller;

import java.net.URI;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.MvcUriComponentsBuilder;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponse;
import devseniorproyectofinal.appjuegos.services.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Metodo para la creacion de una orden C -> Create
    @PostMapping("/register")
    public ResponseEntity<OrderResponse> registerOrder(@Valid @RequestBody OrderRequestDTO orderRequestDTO) {

        OrderResponse newOrder = orderService.createOrder(orderRequestDTO);

        URI location = MvcUriComponentsBuilder
                .fromMethodCall(
                        MvcUriComponentsBuilder.on(OrderController.class)
                                .getOrderById(newOrder.idOrder()))
                .build()
                .toUri();

        return ResponseEntity.created(location).body(newOrder);

    }

    @GetMapping("/all")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {

        return ResponseEntity.ok(orderService.readAllOrders());

    }

    @GetMapping("/id/{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id) {

        return ResponseEntity.ok(orderService.readOrderById(id));

    }

    @GetMapping("/idUser/{idUser}")
    public ResponseEntity<List<OrderResponse>> getOrderByIdUser(@PathVariable Long idUser) {

        return ResponseEntity.ok(orderService.readOrderByUserId(idUser));

    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<OrderResponse>> getOrderByContainingNameUser(@PathVariable String name) {

        return ResponseEntity.ok(orderService.readOrderByName(name));

    }

    @GetMapping("/range")
    public ResponseEntity<List<OrderResponse>> getOrdersByRange(

            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        // Convertimos la fecha de inicio a Instant al comienzo del día (00:00:00 UTC)
        Instant start = startDate.atStartOfDay().toInstant(ZoneOffset.UTC);

        // Convertimos la fecha fin a Instant al final del día (23:59:59.999 UTC)
        Instant end = endDate.atTime(LocalTime.MAX).toInstant(ZoneOffset.UTC);

        return ResponseEntity.ok(orderService.getOrdersByDateRange(start, end));

    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<OrderResponse>> getOrderByStatus(@PathVariable String status) {

        return ResponseEntity.ok(orderService.readOrderByStatus(status));

    }

    @GetMapping("/nameProduct/{nameProduct}")
    public ResponseEntity<List<OrderResponse>> getOrderByNameProduct(@PathVariable String nameProduct) {

        return ResponseEntity.ok(orderService.readOrderByNameProduct(nameProduct));

    }

    @PutMapping("/updateStatusApproved/{id}")
    public ResponseEntity<OrderResponse> updateStatusToApproved(@PathVariable Long id) {

        return ResponseEntity.ok(orderService.updateOrderStatusToApproved(id));
    }

    @PutMapping("/updateStatusRejected/{id}")
    public ResponseEntity<OrderResponse> updateStatusToRejected(@PathVariable Long id){

        return ResponseEntity.ok(orderService.updateOrderStatusToRejected(id));

    }

    @PutMapping("/updateStatusSent/{id}")
    public ResponseEntity<OrderResponse> updateStatusToSent(@PathVariable Long id){

        return ResponseEntity.ok(orderService.updateOrderStatusToSent(id));

    }
    
}
