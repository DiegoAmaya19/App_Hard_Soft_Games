# 01 · Arquitectura y componentes

**Fase:** 2 · Ingeniería inversa
**Línea base:** `v0.0.1-baseline`
**Fuente:** código del directorio `Backend/` (recuperado por lectura directa, sin documentación previa)

---

## 1. Visión general

El sistema es un **backend REST** para una tienda de hardware, software y juegos. Expone 53 endpoints sobre cinco recursos: usuarios, productos, categorías, proveedores y órdenes. No hay frontend dentro del repositorio.

### Tecnologías

| Componente | Tecnología |
|---|---|
| Lenguaje | Java 21 |
| Framework | Spring Boot 4.0.3 (`webmvc`, `data-jpa`, `validation`) |
| Base de datos | PostgreSQL |
| Mapeo objeto-DTO | MapStruct 1.6.3 |
| Reducción de código repetitivo | Lombok 1.18.48 |
| Construcción | Maven (wrapper incluido) |
| Pruebas manuales | Archivos `.http` en `Backend/http/` |

### Configuración (`application.properties`)

| Propiedad | Valor |
|---|---|
| `spring.datasource.url` | `jdbc:postgresql://localhost:${DB_PORT:5432}/${DB_NAME:App_Hard_Soft_Games}` |
| `spring.datasource.username` | `${DB_USER:postgres}` |
| `spring.datasource.password` | `${DB_PASSWORD:<valor por defecto en texto plano>}` (ver H-01) |
| `spring.jpa.hibernate.ddl-auto` | `update` (ver H-09) |

---

## 2. Arquitectura en capas

```mermaid
flowchart TD
    CL["Cliente<br/>(frontend en localhost:4200 o archivos .http)"]

    subgraph BE["Backend Spring Boot"]
        direction TB
        CT["Controller<br/>5 clases, 53 endpoints"]
        SV["Service<br/>5 interfaces"]
        SI["Service impl<br/>5 clases, logica de negocio"]
        MP["Mapper MapStruct<br/>6 interfaces"]
        RP["Repository Spring Data JPA<br/>6 interfaces"]
        EN["Entity JPA<br/>9 clases"]
        GH["GlobalExceptionHandler"]

        CT --> SV
        SV --> SI
        SI --> MP
        SI --> RP
        RP --> EN
        GH -.->|traduce excepciones a HTTP| CT
    end

    DB[("PostgreSQL")]

    CL -->|HTTP JSON| CT
    RP -->|JDBC| DB
```

### Responsabilidad de cada capa

| Capa | Paquete | Responsabilidad |
|---|---|---|
| Controller | `controller` | Recibe la petición HTTP, delega al servicio y arma la respuesta (códigos, `Location`) |
| Service | `services` | Contrato del caso de uso (interfaz) |
| Service impl | `services/impl` | Lógica de negocio, validaciones y transacciones |
| Mapper | `mapper` | Conversión entre entidades y DTOs |
| Repository | `repository` | Acceso a datos con Spring Data JPA |
| Entity | `model/entity` | Modelo persistente |
| DTO | `model/DTOs/request`, `model/DTOs/response` | Contratos de entrada y salida de la API (16 `record`) |
| Enums | `model/enums` | `OrderStatusEnum`, `TypeUserEnum` |
| Excepciones | `exceptions` | `ResourceNotFoundException`, `CategoryInUseException` |
| Config | `config` | `GlobalExceptionHandler` |

---

## 3. Inventario de componentes (línea base)

| Paquete | Clases | Líneas |
|---|---|---|
| `controller` | 5 | 689 |
| `services` (interfaces) | 5 | 223 |
| `services/impl` | 5 | 987 |
| `repository` | 6 | 183 |
| `mapper` | 6 | 171 |
| `model/entity` | 9 | 463 |
| `model/DTOs` | 16 | — |
| `model/enums` | 2 | 14 |
| `exceptions` | 2 | 33 |
| `config` | 1 | 116 |
| **Total** | **58 clases de producción** | **3.236 líneas de Java** (incluye DTOs, clase principal y el test) |

> Los conteos son de la línea base. Se repetirán al final de la reingeniería para comparar.

### Observaciones de estructura

- Los repositorios existen para `User`, `Supplier`, `Product`, `Order`, `TypeUser` y `CategoryProduct`. **No hay** repositorio para `ProductDetails`, `UserDetails` ni `OrderDetails`: se persisten por cascada desde su entidad principal.
- Existe una dependencia entre servicios: `CategoryProductServiceImpl` consulta a `SupplierService` (`idsCategories()`) para impedir eliminar una categoría en uso.
- Hay una sola prueba automatizada: `AppJuegosApplicationTests.contextLoads()`.

---

## 4. Módulos funcionales

| Módulo | Controlador | Ruta base | Endpoints | Entidades implicadas |
|---|---|---|---|---|
| Usuarios | `UserController` | `/api/users` | 14 | `User`, `UserDetails`, `TypeUser` |
| Productos | `ProductController` | `/api/products` | 12 | `Product`, `ProductDetails`, `CategoryProduct` |
| Categorías | `CategoryProductController` | `api/categoryproduct` | 6 | `CategoryProduct` |
| Proveedores | `SupplierController` | `/api/supplier` | 10 | `Supplier`, `CategoryProduct` |
| Órdenes | `OrderController` | `/api/orders` | 11 | `Order`, `OrderDetails`, `User`, `Product` |

El detalle de cada endpoint está en [`05-catalogo-endpoints.md`](05-catalogo-endpoints.md).

---

## 5. Decisiones de diseño identificadas

Estas decisiones se deducen del código. Conviene confirmarlas con el equipo original si es posible.

| Decisión | Evidencia en el código |
|---|---|
| Arquitectura en capas con interfaz + implementación de servicios | `services/` y `services/impl/` |
| DTOs inmutables como `record` | `model/DTOs/` |
| Mapeo automático con MapStruct (`componentModel = "spring"`) | `mapper/` |
| Identificador público por UUID en `User` y `Product` | Campo `uuid` en ambas entidades |
| Detalles 1:1 que comparten clave primaria con su entidad | `@MapsId` en `UserDetails` y `ProductDetails` |
| Errores con formato estándar `ProblemDetail` (RFC 7807) | `GlobalExceptionHandler` |
| Paginación en listados de productos | `Pageable` en `ProductController` |
| Dinero con `BigDecimal` | `Order.totalAmount`, `ProductDetails.price` |

---

## 6. Hallazgos relacionados

H-01, H-08, H-09, H-16, H-22. Ver [`../inventario-hallazgos.md`](../inventario-hallazgos.md).
