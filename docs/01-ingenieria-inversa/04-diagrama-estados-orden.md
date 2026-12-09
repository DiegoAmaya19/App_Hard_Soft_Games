# 04 · Diagrama de estados de la orden

**Fase:** 2 · Ingeniería inversa
**Fuente:** `OrderServiceImpl` (`updateOrderStatusToApproved`, `updateOrderStatusToRejected`, `updateOrderStatusToSent`) y `OrderStatusEnum`

---

## 1. Ciclo de vida recuperado del código

```mermaid
stateDiagram-v2
    [*] --> CREADA: registerOrder
    CREADA --> APROBADA: updateStatusApproved
    CREADA --> RECHAZADA: updateStatusRejected
    APROBADA --> RECHAZADA: updateStatusRejected
    APROBADA --> ENVIADA: updateStatusSent
    RECHAZADA --> [*]
    ENVIADA --> [*]

    state "EN_PROCESO (sin uso)" as EN_PROCESO

    note right of CREADA
        El cliente envia el estado inicial
        en el request (H-11)
    end note

    note right of ENVIADA
        Al enviar se sobrescribe
        dateOrderEndReview (H-04)
    end note
```

`EN_PROCESO` existe en el enum pero ninguna operación lo asigna ni lo lee.

---

## 2. Tabla de transiciones

| Operación | Endpoint | Estado de origen permitido | Estado destino | Fecha que modifica | Si no se cumple |
|---|---|---|---|---|---|
| Aprobar | `PUT /api/orders/updateStatusApproved/{id}` | `CREADA` | `APROBADA` | `dateOrderEndReview` | `IllegalArgumentException` (400) |
| Rechazar | `PUT /api/orders/updateStatusRejected/{id}` | `CREADA` o `APROBADA` | `RECHAZADA` | `dateOrderEndReview` | `IllegalArgumentException` (400) |
| Enviar | `PUT /api/orders/updateStatusSent/{id}` | `APROBADA` | `ENVIADA` | `dateOrderEndReview` (debería ser `dateOrderSent`, H-04) | `IllegalArgumentException` (400) |
| Aprobar, rechazar o enviar con id inexistente | — | — | — | — | `ResourceNotFoundException` (404) |

### Matriz de transiciones

| Desde \ Hacia | CREADA | EN_PROCESO | APROBADA | RECHAZADA | ENVIADA |
|---|---|---|---|---|---|
| **CREADA** | — | No | Sí | Sí | No (mensaje específico) |
| **EN_PROCESO** | No | — | No | No | No |
| **APROBADA** | No | No | No | Sí | Sí |
| **RECHAZADA** | No | No | No | No | No |
| **ENVIADA** | No | No | No | No | No |

`RECHAZADA` y `ENVIADA` son estados finales: no admiten más cambios.

---

## 3. Reglas de negocio deducidas

1. Toda orden debería nacer en `CREADA`, pero hoy el cliente puede indicar otro estado al registrarla (H-11).
2. Una orden debe revisarse antes de enviarse: no se puede pasar de `CREADA` a `ENVIADA`.
3. Una orden aprobada todavía puede rechazarse, mientras no haya sido enviada.
4. Un envío o un rechazo son definitivos.
5. Los estados de revisión y envío tienen fechas distintas (`dateOrderEndReview`, `dateOrderSent`), pero el envío escribe en la de revisión.

---

## 4. Consultas relacionadas con el estado y las fechas

| Consulta | Endpoint | Observación |
|---|---|---|
| Por estado | `GET /api/orders/status/{status}` | El texto debe coincidir exactamente con el enum (mayúsculas) |
| Por fecha de creación | `GET /api/orders/range` | Disponible |
| Por fecha de revisión | — | Existe en el servicio, no está expuesta en el controlador (H-21) |
| Por fecha de envío | — | Existe en el servicio, no está expuesta en el controlador (H-21) |

---

## 5. Cómo verificarlo

Crea una orden y recórrela por cada transición con `Backend/http/Order.http`. Guarda en `docs/evidencias/` la respuesta de cada paso, sobre todo la del envío, donde se ve que `dateOrderSent` queda vacía y `dateOrderEndReview` cambia.

---

## 6. Hallazgos relacionados

H-04, H-05, H-11, H-21. Ver [`../inventario-hallazgos.md`](../inventario-hallazgos.md).
