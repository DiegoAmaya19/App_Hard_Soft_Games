# 03 · Diagrama de secuencia: crear una orden

**Fase:** 2 · Ingeniería inversa
**Caso de uso:** `POST /api/orders/register`
**Fuente:** `OrderController.registerOrder` y `OrderServiceImpl.createOrder` (método `@Transactional`)

---

## 1. Flujo recuperado del código

```mermaid
sequenceDiagram
    autonumber
    actor C as Cliente
    participant OC as OrderController
    participant OS as OrderServiceImpl
    participant OM as OrderMapper
    participant UR as UserRepository
    participant PR as ProductRepository
    participant OR as OrderRepository
    participant DB as PostgreSQL

    C->>OC: POST /api/orders/register (OrderRequestDTO)
    Note over OC: Sin @Valid, no se validan los datos de entrada (H-12)
    OC->>OS: createOrder(dto)
    activate OS

    OS->>OM: toEntity(dto)
    OM-->>OS: Order sin usuario ni detalles
    Note over OM: El estado sale del DTO, y si es null queda CREADA (H-11)

    OS->>UR: findById(idUser)
    UR->>DB: SELECT en users
    DB-->>UR: usuario
    UR-->>OS: Optional de User
    alt el usuario no existe
        OS-->>OC: ResourceNotFoundException
        OC-->>C: 404 Not Found
    end

    OS->>OS: setDateOrderCreated(Instant.now())

    OS->>PR: findAllById(idsProductos)
    PR->>DB: SELECT en product WHERE id IN (...)
    DB-->>PR: productos
    PR-->>OS: lista de Product
    alt faltan productos
        OS-->>OC: ResourceNotFoundException
        OC-->>C: 404 Not Found
    end

    loop por cada item del request
        OS->>OS: crea OrderDetails y llama addOrderDetail
    end
    Note over OS: No se valida ni se descuenta el stock (H-02)

    OS->>OS: total = suma de precio x cantidad
    Note over OS: Lee product.productDetails.price, sin comprobar null (H-07)

    OS->>OR: save(order)
    OR->>DB: INSERT en orden
    OR->>DB: INSERT en order_details (cascada ALL)
    DB-->>OR: filas guardadas
    OR-->>OS: Order guardada

    OS->>OM: toResponse(order)
    OM-->>OS: OrderResponse
    deactivate OS
    OS-->>OC: OrderResponse
    OC-->>C: 201 Created + cabecera Location
```

---

## 2. Pasos del flujo

| # | Paso | Componente | Resultado si falla |
|---|---|---|---|
| 1 | Recibe el `OrderRequestDTO` (`idUser`, `status`, lista de items) | `OrderController` | Sin validación de entrada |
| 2 | Convierte el DTO a entidad | `OrderMapper.toEntity` | `IllegalArgumentException` (400) si el estado no coincide con el enum |
| 3 | Busca el usuario | `UserRepository.findById` | `ResourceNotFoundException` (404) |
| 4 | Asigna la fecha de creación | `OrderServiceImpl` | — |
| 5 | Carga todos los productos en una consulta | `ProductRepository.findAllById` | `ResourceNotFoundException` (404) si falta alguno |
| 6 | Construye los `OrderDetails` y los asocia a la orden | `OrderServiceImpl` | — |
| 7 | Calcula el total con `BigDecimal` | `OrderServiceImpl` | `NullPointerException` (500) si el producto no tiene detalles |
| 8 | Guarda la orden y sus detalles | `OrderRepository.save` | Error de base de datos |
| 9 | Convierte a `OrderResponse` | `OrderMapper.toResponse` | `NullPointerException` si el usuario no tiene `UserDetails` |
| 10 | Responde `201 Created` con `Location` hacia `GET /api/orders/id/{id}` | `OrderController` | — |

---

## 3. Contrato de entrada y salida

### Request: `OrderRequestDTO`

| Campo | Tipo | Anotaciones declaradas |
|---|---|---|
| `idUser` | `Long` | `@NotNull` |
| `status` | `String` | `@NotBlank`, `@Pattern("^[A-Z]{5,20}$")` |
| `orderDetailsRequestDTO` | `List<OrderDetailsRequestDTO>` | `@NotBlank` (no aplica a listas) |

`OrderDetailsRequestDTO`: `idProduct` (`@NotNull`) y `quantity` (`@NotNull`, sin mínimo).

### Response: `OrderResponse`

`idOrder`, `fullname`, `dateOrderCreated`, `dateOrderEndReview`, `dateOrderSent`, `status`, `totalAmount` y la lista `orderDetailsResponse` (`nameProduct`, `quantity`, `unitPrice`).

---

## 4. Puntos que merecen atención

| Punto | Detalle | Hallazgo |
|---|---|---|
| Estado inicial | Lo decide el cliente, que puede enviar `ENVIADA` y saltarse la revisión | H-11 |
| Validación | `registerOrder` no usa `@Valid`; la lista tiene `@NotBlank` y `quantity` acepta 0 o negativos | H-12 |
| Stock | Nunca se verifica ni se descuenta | H-02 |
| Precio | `unitPrice` de la respuesta es el precio actual del producto, no el de la compra | H-13 |
| Rendimiento | La consulta de productos es única, pero acceder a `productDetails` y `userDetails` puede generar consultas adicionales | H-20 |

---

## 5. Cómo verificarlo

1. Activa `spring.jpa.show-sql=true` en un perfil de pruebas.
2. Ejecuta `Backend/http/Order.http` contra una base de datos con datos de ejemplo.
3. Guarda en `docs/evidencias/` el log SQL y la respuesta de la API, para contrastarlos con este diagrama.
