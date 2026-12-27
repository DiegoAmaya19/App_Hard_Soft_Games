# 02 · Modelo de datos

**Fase:** 2 · Ingeniería inversa
**Fuente:** entidades JPA en `Backend/src/main/java/.../model/entity/`

---

## 1. Diagrama entidad-relación

```mermaid
erDiagram
    TYPE_USER |o--o{ USERS : clasifica
    USERS ||--o| USER_DETAILS : "comparte PK"
    USERS ||--o{ ORDEN : realiza
    ORDEN ||--|{ ORDER_DETAILS : contiene
    PRODUCT ||--o{ ORDER_DETAILS : "aparece en"
    PRODUCT ||--o| PRODUCT_DETAILS : "comparte PK"
    CATEGORY_PRODUCT |o--o{ PRODUCT : agrupa
    SUPPLIER }o--o{ CATEGORY_PRODUCT : "supplier_category_product"

    TYPE_USER {
        bigint id_type_user PK
        varchar type_user "ADMIN o USER"
    }

    USERS {
        bigint id_user PK
        uuid uuid "unico"
        varchar user_name
        varchar password "texto plano, ver H-10"
        bigint id_type_user FK
    }

    USER_DETAILS {
        bigint id_user PK, FK
        varchar name
        varchar last_name
        varchar email
        varchar address
        varchar phone
        varchar city
    }

    CATEGORY_PRODUCT {
        bigint id_category_product PK
        varchar name_category_product
        varchar description_category_product
    }

    PRODUCT {
        bigint id_product PK
        uuid uuid "unico"
        varchar name_product "max 70"
        bigint id_category_product FK
        int stock
    }

    PRODUCT_DETAILS {
        bigint id_product PK, FK
        varchar description
        numeric price
        varchar reference
    }

    SUPPLIER {
        bigint id_supplier PK
        varchar nit
        varchar company
        varchar contact
        varchar phone_contact
    }

    ORDEN {
        bigint id_order PK
        bigint id_user FK
        timestamp dateCreated
        timestamp dateEndReview
        timestamp dateSent
        varchar status "enum como texto"
        numeric total_amount
    }

    ORDER_DETAILS {
        bigint id_order_detail PK
        bigint id_order FK
        bigint id_product FK
        int quantity
    }
```

> La tabla de órdenes se llama `orden` (no `order`, que es palabra reservada en SQL). La tabla intermedia `supplier_category_product` la genera JPA a partir de `@JoinTable` y no tiene entidad propia.

---

## 2. Relaciones JPA

| Origen | Destino | Tipo | Carga | Cascada | Lado propietario de la FK |
|---|---|---|---|---|---|
| `User` | `TypeUser` | N:1 | `EAGER` | — | `User` (`id_type_user`) |
| `User` | `UserDetails` | 1:1 | `LAZY` | `ALL` | `UserDetails` (`@MapsId`) |
| `Product` | `CategoryProduct` | N:1 | `LAZY` | — | `Product` (`id_category_product`) |
| `Product` | `ProductDetails` | 1:1 | `LAZY` | `ALL` | `ProductDetails` (`@MapsId`) |
| `Order` | `User` | N:1 | `LAZY` | — | `Order` (`id_user`, no nulo) |
| `Order` | `OrderDetails` | 1:N | `LAZY` (por defecto) | `ALL` + `orphanRemoval` | `OrderDetails` (`id_order`, no nulo) |
| `OrderDetails` | `Product` | N:1 | `LAZY` | — | `OrderDetails` (`id_product`, no nulo) |
| `Supplier` | `CategoryProduct` | N:M | `LAZY` (por defecto) | — | `Supplier` (tabla `supplier_category_product`) |

---

## 3. Enumeraciones

| Enum | Valores | Se guarda como |
|---|---|---|
| `OrderStatusEnum` | `CREADA`, `EN_PROCESO`, `APROBADA`, `RECHAZADA`, `ENVIADA` | `STRING` |
| `TypeUserEnum` | `ADMIN`, `USER` | `STRING` |

`EN_PROCESO` no se usa en ninguna transición (ver [`04-diagrama-estados-orden.md`](04-diagrama-estados-orden.md) y H-21).

---

## 4. Reglas de integridad declaradas

| Entidad | Regla | Dónde |
|---|---|---|
| `User`, `Product` | `uuid` único y no nulo, generado al crear el objeto | `@Builder.Default` + `@Column(unique = true)` |
| `Product` | `uuid` no actualizable | `updatable = false` y sin setter |
| `Order` | `id_user` y `status` obligatorios | `nullable = false` |
| `OrderDetails` | `id_order` e `id_product` obligatorios | `nullable = false` |
| `Product.nameProduct` | Máximo 70 caracteres | `@Column(length = 70)` y `@Size(max = 70)` en el DTO |
| `Order.orderDetails` | Al quitar un detalle de la lista se elimina de la BD | `orphanRemoval = true` |

---

## 5. Observaciones del modelo

| Observación | Hallazgo |
|---|---|
| `password` se guarda tal como llega en el request | H-10 |
| `order_details` no guarda el precio unitario del momento de la compra | H-13 |
| `Product.stock` existe pero ninguna operación de órdenes lo consulta ni lo modifica | H-02 |
| `Order` no tiene `uuid`, a diferencia de `User` y `Product`: sus identificadores son secuenciales y adivinables | H-22 |
| El esquema lo crea y modifica Hibernate (`ddl-auto=update`), sin scripts versionados | H-09 |
| No hay restricciones de borrado definidas entre producto, categoría y detalle de orden | H-18 |

---

## 6. Hallazgos relacionados

H-02, H-09, H-10, H-13, H-18, H-21, H-22. Ver [`../inventario-hallazgos.md`](../inventario-hallazgos.md).
