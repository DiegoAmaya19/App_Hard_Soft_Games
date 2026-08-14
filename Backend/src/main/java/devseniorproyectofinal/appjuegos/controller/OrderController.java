package devseniorproyectofinal.appjuegos.controller;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import devseniorproyectofinal.appjuegos.model.DTOs.request.OrderRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.OrderResponse;
import devseniorproyectofinal.appjuegos.services.OrderService;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    // Metodo para la creacion de una orden C -> Create
    @PostMapping("/register")
    public ResponseEntity<OrderResponse> registerOrder(@RequestBody OrderRequestDTO orderRequestDTO) {

        return ResponseEntity.ok(orderService.createOrder(orderRequestDTO));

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

    @GetMapping("/nameUser/{nameUser}")
    public ResponseEntity<List<OrderResponse>> getOrderByContainingNameUser(@PathVariable String nameUser) {

        return ResponseEntity.ok(orderService.readOrderByUserName(nameUser));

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

}
