# Inventario de hallazgos

**Proyecto:** App_Hard_Soft_Games (Backend)
**Tecnología:** Spring Boot 4.0.3 · Java 21 · PostgreSQL · MapStruct · Lombok
**Técnica de mantenimiento:** Reingeniería (ingeniería inversa → reestructuración → ingeniería directa)
**Línea base:** tag `v0.0.1-baseline`
**Rama de trabajo:** `reingenieria`

---

## 1. Convenciones

### Tipos de mantenimiento

| Tipo | Descripción |
|---|---|
| Correctivo | Corrige un error o comportamiento incorrecto |
| Perfectivo | Mejora o agrega funcionalidad y calidad |
| Preventivo | Reduce riesgos o deuda técnica futura |
| Adaptativo | Ajusta el sistema a cambios del entorno |

### Prioridad

| Nivel | Criterio |
|---|---|
| Alta | Afecta la integridad de los datos, la seguridad o la lógica de negocio |
| Media | Afecta la robustez o la mantenibilidad |
| Baja | Limpieza de código sin impacto funcional |

### Estados

`Pendiente` · `En progreso` · `Resuelto` · `Verificado`

---

## 2. Resumen

| ID | Hallazgo | Archivo | Tipo | Prioridad | Estado |
|---|---|---|---|---|---|
| H-01 | Contraseña de BD por defecto en el código | `application.properties` | Correctivo (seguridad) | Alta | Pendiente |
| H-02 | No se valida ni descuenta stock al crear una orden | `OrderServiceImpl` | Correctivo | Alta | Pendiente |
| H-03 | `updateOrderStatusToSent` sin `@Transactional` | `OrderServiceImpl` | Correctivo | Media | Pendiente |
| H-04 | El envío sobrescribe `dateOrderEndReview` en vez de `dateOrderSent` | `OrderServiceImpl` | Correctivo | Alta | Pendiente |
| H-05 | `NullPointerException` en vez de `ResourceNotFoundException` | `OrderServiceImpl` | Perfectivo | Media | Pendiente |
| H-06 | `Instant.parse(x.toString())` redundante | `OrderServiceImpl` | Preventivo | Baja | Pendiente |
| H-07 | `getProductDetails()` puede ser null al calcular el total | `OrderServiceImpl` | Correctivo | Media | Pendiente |
| H-08 | Sin autenticación ni autorización | Proyecto | Perfectivo | Alta | Pendiente |
| H-09 | `ddl-auto=update` y cobertura de pruebas casi nula | `application.properties`, tests | Preventivo | Media | Pendiente |

---

## 3. Detalle de hallazgos

### H-01 · Contraseña de base de datos por defecto en el código

- **Ubicación:** `Backend/src/main/resources/application.properties`
- **Descripción:** La propiedad `spring.datasource.password` define un valor por defecto en texto plano. Aunque se puede sobrescribir con la variable `DB_PASSWORD`, el valor queda expuesto en el historial público de Git.
- **Riesgo:** Exposición de credenciales.
- **Acción propuesta:** Quitar el valor por defecto y dejar solo `${DB_PASSWORD}`. Cambiar la contraseña en la base de datos.
- **Evidencia esperada:** Commit de corrección y `application.properties` sin credenciales.
- **Nota:** Se documenta primero en la línea base. La corrección se hace en la fase de reestructuración.

### H-02 · No se valida ni descuenta stock al crear una orden

- **Ubicación:** `OrderServiceImpl.createOrder`
- **Descripción:** `Product` tiene el campo `stock`, pero la creación de la orden no verifica que haya existencias suficientes ni las reduce.
- **Riesgo:** Se pueden vender más unidades de las disponibles.
- **Acción propuesta:** Validar el stock por cada detalle, lanzar una excepción de negocio si no alcanza y descontarlo dentro de la misma transacción.
- **Evidencia esperada:** Pruebas unitarias del caso con stock suficiente e insuficiente.

### H-03 · `updateOrderStatusToSent` sin `@Transactional`

- **Ubicación:** `OrderServiceImpl.updateOrderStatusToSent`
- **Descripción:** Los demás métodos de actualización de estado sí están anotados. Este no.
- **Riesgo:** Comportamiento inconsistente en la gestión de transacciones.
- **Acción propuesta:** Agregar `@Transactional`.

### H-04 · El envío sobrescribe `dateOrderEndReview`

- **Ubicación:** `OrderServiceImpl.updateOrderStatusToSent`
- **Descripción:** Al marcar la orden como enviada se actualiza `dateOrderEndReview`, que corresponde a la fecha de fin de revisión. Sin embargo, `getOrdersByDateSentRange` filtra por `dateOrderSent`.
- **Riesgo:** Se pierde la fecha real de revisión y la consulta por fecha de envío no devuelve resultados correctos.
- **Acción propuesta:** Asignar `dateOrderSent` en lugar de `dateOrderEndReview`. Verificar en la entidad `Order` que el campo exista.
- **Evidencia esperada:** Prueba que compruebe que la fecha de revisión no cambia al enviar.

### H-05 · Excepción inconsistente en `readOrderById`

- **Ubicación:** `OrderServiceImpl.readOrderById`
- **Descripción:** Lanza `NullPointerException` cuando no encuentra la orden. El resto del servicio usa `ResourceNotFoundException`.
- **Riesgo:** Respuestas HTTP incorrectas o poco claras para el cliente de la API.
- **Acción propuesta:** Usar `ResourceNotFoundException` y confirmar que `GlobalExceptionHandler` la traduce a un 404.

### H-06 · `Instant.parse(x.toString())` redundante

- **Ubicación:** `getOrdersByDateRange`, `getOrdersByDateEndReviewRange`, `getOrdersByDateSentRange`
- **Descripción:** Los parámetros ya son de tipo `Instant`. Convertirlos a texto y volver a parsearlos no tiene efecto.
- **Acción propuesta:** Pasar los parámetros directamente al repositorio.

### H-07 · Posible `NullPointerException` al calcular el total

- **Ubicación:** `OrderServiceImpl.createOrder`
- **Descripción:** El cálculo usa `getProductDetails().getPrice()` sin comprobar que existan los detalles ni el precio.
- **Riesgo:** Error 500 al crear una orden con un producto sin detalles.
- **Acción propuesta:** Validar antes de calcular y lanzar una excepción de negocio clara. Extraer el cálculo a un método privado.

### H-08 · Sin autenticación ni autorización

- **Ubicación:** Todo el proyecto (no hay dependencia de Spring Security)
- **Descripción:** Cualquier cliente puede consultar, crear, aprobar o rechazar órdenes.
- **Riesgo:** Acceso no controlado a operaciones sensibles.
- **Acción propuesta:** Incorporar Spring Security con roles basados en `TypeUser` y proteger los endpoints de aprobación, rechazo y envío.

### H-09 · `ddl-auto=update` y cobertura de pruebas casi nula

- **Ubicación:** `application.properties` y `src/test`
- **Descripción:** El esquema se modifica automáticamente al arrancar, sin control de versiones. La única prueba existente es la de arranque del contexto.
- **Riesgo:** Cambios de esquema no controlados y regresiones sin detectar.
- **Acción propuesta:** Migraciones con Flyway o Liquibase, `ddl-auto=validate` y pruebas unitarias y de integración, medidas con JaCoCo.

---

## 4. Registro de avance

| Fecha | ID | Cambio realizado | Commit | Evidencia |
|---|---|---|---|---|
|  |  |  |  |  |

---

## 5. Hallazgos nuevos

> Se agregan aquí a medida que avance la ingeniería inversa (revisión de controladores, mappers y demás entidades).

| ID | Hallazgo | Archivo | Tipo | Prioridad | Estado |
|---|---|---|---|---|---|
|  |  |  |  |  |  |
