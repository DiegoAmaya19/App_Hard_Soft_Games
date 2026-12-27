# Inventario de hallazgos

**Proyecto:** App_Hard_Soft_Games (Backend)
**Tecnología:** Spring Boot 4.0.3 · Java 21 · PostgreSQL · MapStruct · Lombok
**Técnica de mantenimiento:** Reingeniería (ingeniería inversa → reestructuración → ingeniería directa)
**Línea base:** tag `v0.0.1-baseline`
**Rama de trabajo:** `reingenieria`
**Última actualización:** Fase 2 (ingeniería inversa), 23 hallazgos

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

`Pendiente` · `Por verificar` · `En progreso` · `Resuelto` · `Verificado`

`Por verificar` indica que el hallazgo se dedujo del código pero falta comprobarlo ejecutando el sistema.

### Origen

| Fase | Significado |
|---|---|
| F1 | Revisión inicial del código |
| F2 | Ingeniería inversa (documentos en `docs/01-ingenieria-inversa/`) |

---

## 2. Resumen

| ID | Hallazgo | Archivo | Tipo | Prioridad | Origen | Estado |
|---|---|---|---|---|---|---|
| H-01 | Contraseña de BD por defecto en el código | `application.properties` | Correctivo (seguridad) | Alta | F1 | Pendiente |
| H-02 | No se valida ni descuenta stock al crear una orden | `OrderServiceImpl` | Correctivo | Alta | F1 | Pendiente |
| H-03 | `updateOrderStatusToSent` sin `@Transactional` | `OrderServiceImpl` | Correctivo | Media | F1 | Pendiente |
| H-04 | El envío sobrescribe `dateOrderEndReview` en vez de `dateOrderSent` | `OrderServiceImpl` | Correctivo | Alta | F1 | Pendiente |
| H-05 | `NullPointerException` en vez de `ResourceNotFoundException` en `readOrderById` | `OrderServiceImpl` | Correctivo | Media | F1 | Pendiente |
| H-06 | `Instant.parse(x.toString())` redundante | `OrderServiceImpl` | Preventivo | Baja | F1 | Pendiente |
| H-07 | `getProductDetails()` puede ser null al calcular el total | `OrderServiceImpl` | Correctivo | Media | F1 | Pendiente |
| H-08 | Sin autenticación ni autorización | Proyecto | Perfectivo | Alta | F1 | Pendiente |
| H-09 | `ddl-auto=update` y cobertura de pruebas casi nula | `application.properties`, tests | Preventivo | Media | F1 | Pendiente |
| H-10 | Contraseñas almacenadas en texto plano | `UserServiceImpl` | Correctivo (seguridad) | Alta | F2 | Pendiente |
| H-11 | El cliente define el estado inicial de la orden | `OrderRequestDTO`, `OrderMapper` | Correctivo | Alta | F2 | Pendiente |
| H-12 | Órdenes sin validación de entrada | `OrderController`, `OrderRequestDTO`, `OrderDetailsRequestDTO` | Correctivo | Alta | F2 | Pendiente |
| H-13 | El precio unitario no se guarda en el detalle de la orden | `OrderDetails`, `OrderMapper` | Perfectivo | Media | F2 | Pendiente |
| H-14 | Manejo de errores HTTP inconsistente | `GlobalExceptionHandler`, `UserServiceImpl` | Correctivo | Media | F2 | Pendiente |
| H-15 | Los `PUT` responden 201 Created | Controladores | Perfectivo | Baja | F2 | Pendiente |
| H-16 | CORS configurado de forma inconsistente | Controladores | Correctivo | Media | F2 | Pendiente |
| H-17 | Falta `@Valid` en categorías y en la actualización de proveedores | `CategoryProductController`, `SupplierController` | Correctivo | Media | F2 | Pendiente |
| H-18 | Eliminaciones sin verificar dependencias | `ProductServiceImpl`, `CategoryProductServiceImpl` | Correctivo | Media | F2 | Por verificar |
| H-19 | Semántica inconsistente en búsquedas por stock y precio | `ProductController`, `ProductServiceImpl`, `ProductRepository` | Perfectivo | Baja | F2 | Pendiente |
| H-20 | Posibles consultas N+1 al leer `productDetails` y `userDetails` | `OrderServiceImpl`, `OrderMapper` | Preventivo | Media | F2 | Por verificar |
| H-21 | Código sin uso: estado `EN_PROCESO` y consultas por fecha no expuestas | `OrderStatusEnum`, `OrderController` | Preventivo | Baja | F2 | Pendiente |
| H-22 | Identificadores y rutas inconsistentes | Controladores | Perfectivo | Baja | F2 | Pendiente |
| H-23 | Defectos menores de nomenclatura y validación | Varios | Preventivo | Baja | F2 | Pendiente |

### Distribución

| Prioridad | Cantidad | IDs |
|---|---|---|
| Alta | 7 | H-01, H-02, H-04, H-08, H-10, H-11, H-12 |
| Media | 10 | H-03, H-05, H-07, H-09, H-13, H-14, H-16, H-17, H-18, H-20 |
| Baja | 6 | H-06, H-15, H-19, H-21, H-22, H-23 |

| Tipo | Cantidad | IDs |
|---|---|---|
| Correctivo | 13 | H-01, H-02, H-03, H-04, H-05, H-07, H-10, H-11, H-12, H-14, H-16, H-17, H-18 |
| Perfectivo | 5 | H-08, H-13, H-15, H-19, H-22 |
| Preventivo | 5 | H-06, H-09, H-20, H-21, H-23 |

> H-05 se reclasificó de Perfectivo a Correctivo en la Fase 2, porque devuelve un 500 donde corresponde un 404.

---

## 3. Detalle de hallazgos de la Fase 1

### H-01 · Contraseña de base de datos por defecto en el código

- **Ubicación:** `Backend/src/main/resources/application.properties`
- **Descripción:** `spring.datasource.password` define un valor por defecto en texto plano. Aunque se puede sobrescribir con `DB_PASSWORD`, el valor queda expuesto en el historial público de Git.
- **Riesgo:** Exposición de credenciales.
- **Acción propuesta:** Quitar el valor por defecto y dejar solo `${DB_PASSWORD}`. Cambiar la contraseña en la base de datos.
- **Evidencia esperada:** Commit de corrección y `application.properties` sin credenciales.
- **Nota:** Se documenta primero en la línea base. La corrección va en la fase de reestructuración.

### H-02 · No se valida ni descuenta stock al crear una orden

- **Ubicación:** `OrderServiceImpl.createOrder`
- **Descripción:** `Product` tiene el campo `stock`, pero la creación de la orden no verifica que haya existencias ni las reduce. **Confirmado en F2** (ver `03-secuencia-createOrder.md`).
- **Riesgo:** Se pueden vender más unidades de las disponibles.
- **Acción propuesta:** Validar el stock por cada detalle, lanzar una excepción de negocio si no alcanza y descontarlo dentro de la misma transacción.
- **Evidencia esperada:** Pruebas unitarias con stock suficiente e insuficiente.

### H-03 · `updateOrderStatusToSent` sin `@Transactional`

- **Ubicación:** `OrderServiceImpl.updateOrderStatusToSent`
- **Descripción:** Los métodos `updateOrderStatusToApproved` y `updateOrderStatusToRejected` están anotados con `@Transactional`. Este no. **Confirmado en F2.**
- **Acción propuesta:** Agregar `@Transactional`.

### H-04 · El envío sobrescribe `dateOrderEndReview`

- **Ubicación:** `OrderServiceImpl.updateOrderStatusToSent`
- **Descripción:** Al pasar a `ENVIADA` se escribe `dateOrderEndReview`, que corresponde al fin de la revisión. La entidad tiene el campo `dateOrderSent`, que queda siempre vacío, y `getOrdersByDateSentRange` filtra por ese campo. **Confirmado en F2.**
- **Riesgo:** Se pierde la fecha real de revisión y la consulta por fecha de envío no devuelve resultados.
- **Acción propuesta:** Asignar `dateOrderSent`.
- **Evidencia esperada:** Prueba que compruebe que la fecha de revisión no cambia al enviar.

### H-05 · Excepción inconsistente en `readOrderById`

- **Ubicación:** `OrderServiceImpl.readOrderById`
- **Descripción:** Lanza `NullPointerException` cuando no encuentra la orden. Los métodos de actualización de estado sí usan `ResourceNotFoundException`. Como `GlobalExceptionHandler` traduce `NullPointerException` a 500, consultar una orden inexistente responde 500 en lugar de 404. **Confirmado en F2.**
- **Acción propuesta:** Usar `ResourceNotFoundException`.

### H-06 · `Instant.parse(x.toString())` redundante

- **Ubicación:** `getOrdersByDateRange`, `getOrdersByDateEndReviewRange`, `getOrdersByDateSentRange`
- **Descripción:** Los parámetros ya son `Instant`. Convertirlos a texto y volver a parsearlos no tiene efecto.
- **Acción propuesta:** Pasar los parámetros directamente al repositorio.

### H-07 · Posible `NullPointerException` al calcular el total

- **Ubicación:** `OrderServiceImpl.createOrder`
- **Descripción:** El cálculo usa `getProductDetails().getPrice()` sin comprobar que existan los detalles ni el precio.
- **Riesgo:** Error 500 al crear una orden con un producto sin detalles.
- **Acción propuesta:** Validar antes de calcular y extraer el cálculo a un método privado.

### H-08 · Sin autenticación ni autorización

- **Ubicación:** Todo el proyecto (no hay dependencia de Spring Security)
- **Descripción:** Cualquier cliente puede consultar, crear, aprobar, rechazar o enviar órdenes. **Ampliado en F2:** `GET /api/users/view/all` lista todos los usuarios con sus datos personales, y hay búsquedas por correo y dirección que llevan esos datos en la URL, con lo que pueden quedar en registros de acceso.
- **Riesgo:** Acceso no controlado a operaciones sensibles y exposición de datos personales.
- **Acción propuesta:** Spring Security con roles basados en `TypeUser`. Proteger las operaciones de aprobación, rechazo y envío y los listados de usuarios. Mover los datos personales de la URL al cuerpo o a parámetros controlados.

### H-09 · `ddl-auto=update` y cobertura de pruebas casi nula

- **Ubicación:** `application.properties` y `src/test`
- **Descripción:** Hibernate modifica el esquema al arrancar, sin control de versiones. La única prueba es `contextLoads()`.
- **Riesgo:** Cambios de esquema no controlados y regresiones sin detectar.
- **Acción propuesta:** Flyway o Liquibase, `ddl-auto=validate` y pruebas unitarias y de integración medidas con JaCoCo.

---

## 4. Detalle de hallazgos de la Fase 2

### H-10 · Contraseñas almacenadas en texto plano

- **Ubicación:** `UserServiceImpl.create` y `UserServiceImpl.update`
- **Descripción:** La contraseña del request se guarda tal cual en `users.password`. Un comentario en el código ("En este punto se puede encriptar la contraseña") indica que la tarea quedó pendiente. La API no devuelve la contraseña en las respuestas, pero queda legible en la base de datos.
- **Riesgo:** Cualquier acceso a la base de datos expone las credenciales de todos los usuarios.
- **Acción propuesta:** Cifrar con `BCryptPasswordEncoder` al crear y al actualizar. Planificar la migración de las contraseñas existentes.
- **Evidencia esperada:** Consulta a la tabla `users` antes y después.

### H-11 · El cliente define el estado inicial de la orden

- **Ubicación:** `OrderRequestDTO.status`, `OrderMapper.toEntity`
- **Descripción:** El estado llega en el request. El mapper solo asigna `CREADA` si el valor es nulo. Un cliente puede crear una orden directamente como `ENVIADA` o `APROBADA` y saltarse la revisión. Además, el patrón `^[A-Z]{5,20}$` no admite guion bajo, por lo que `EN_PROCESO` nunca sería válido.
- **Riesgo:** Se rompe la regla de negocio del flujo de estados.
- **Acción propuesta:** Quitar `status` del DTO de entrada y fijar `CREADA` en el servicio.
- **Evidencia esperada:** Prueba que cree una orden enviando otro estado y compruebe que queda `CREADA`.

### H-12 · Órdenes sin validación de entrada

- **Ubicación:** `OrderController.registerOrder`, `OrderRequestDTO`, `OrderDetailsRequestDTO`
- **Descripción:** (a) `registerOrder` no usa `@Valid`, así que ninguna anotación se aplica. (b) `orderDetailsRequestDTO` es una lista y lleva `@NotBlank`, que solo vale para texto; debería ser `@NotEmpty`. (c) `quantity` solo tiene `@NotNull`, por lo que acepta 0 y negativos, que producen totales nulos o negativos. (d) Los elementos de la lista no se validan en cascada.
- **Riesgo:** Órdenes con datos incoherentes.
- **Acción propuesta:** Agregar `@Valid`, `@NotEmpty`, `@Valid` sobre los elementos y `@Min(1)` en `quantity`.

### H-13 · El precio unitario no se guarda en el detalle de la orden

- **Ubicación:** `OrderDetails`, `OrderMapper.toOrderDetailsResponseDTO`
- **Descripción:** `OrderDetails` guarda producto y cantidad, pero no el precio. `unitPrice` de la respuesta se lee del producto (`product.productDetails.price`). El total sí se calcula y se guarda al crear la orden.
- **Riesgo:** Si el precio del producto cambia, una orden antigua muestra precios que ya no suman su total.
- **Acción propuesta:** Agregar `unit_price` a `order_details`, guardarlo al crear la orden y devolverlo desde ahí.

### H-14 · Manejo de errores HTTP inconsistente

- **Ubicación:** `GlobalExceptionHandler`, `UserServiceImpl.delete`
- **Descripción:** (a) `UserServiceImpl.delete` lanza `RuntimeException("Error en el Id")`, que se traduce a 500 en lugar de 404. (b) `NullPointerException` y `RuntimeException` responden 500 con mensajes genéricos. (c) `CategoryInUseException` responde un JSON con otro formato. (d) El campo `type` de los `ProblemDetail` empieza por `htpps://`. (e) Varios errores distintos comparten el mismo título.
- **Acción propuesta:** Usar `ResourceNotFoundException` donde corresponda, unificar el formato de error y corregir la URI.

### H-15 · Los `PUT` responden 201 Created

- **Ubicación:** `ProductController.productUpdate`, `UserController.userUpdate`, `SupplierController.update`, `CategoryProductController.updateCategoryProduct`
- **Descripción:** Las actualizaciones devuelven `201 Created` con cabecera `Location`. Una actualización de un recurso existente debería responder `200 OK`.
- **Acción propuesta:** Responder `200 OK`. Las órdenes ya lo hacen así.

### H-16 · CORS configurado de forma inconsistente

- **Ubicación:** Controladores
- **Descripción:** `@CrossOrigin("http://localhost:4200")` está en Product, Supplier y Category. Order no lo tiene y en User está comentado. Un frontend en `localhost:4200` quedaría bloqueado al usar órdenes y usuarios. El origen está escrito a mano en el código.
- **Acción propuesta:** Configuración global con `WebMvcConfigurer`, con los orígenes permitidos en propiedades por perfil.

### H-17 · Falta `@Valid` en categorías y en la actualización de proveedores

- **Ubicación:** `CategoryProductController.createCategoryProduct`, `CategoryProductController.updateCategoryProduct`, `SupplierController.update`
- **Descripción:** Estos endpoints reciben el cuerpo sin `@Valid`. `createSupplier` sí valida, así que la actualización permite datos que la creación rechazaría.
- **Acción propuesta:** Agregar `@Valid` y las anotaciones necesarias en los DTO.

### H-18 · Eliminaciones sin verificar dependencias

- **Ubicación:** `ProductServiceImpl.deleteProduct`, `CategoryProductServiceImpl.delete`
- **Descripción:** Eliminar un producto no comprueba si aparece en `order_details`, ni si existe. Eliminar una categoría solo comprueba si la usa un proveedor, no los productos. Es probable que la base de datos rechace la operación con un error de integridad que hoy se traduce a 500.
- **Estado:** Por verificar con datos reales.
- **Acción propuesta:** Comprobar dependencias y responder 404 o 409 según corresponda.

### H-19 · Semántica inconsistente en búsquedas por stock y precio

- **Ubicación:** `ProductController`, `ProductServiceImpl.readProductByStock`, `ProductRepository`
- **Descripción:** `/stock/{stock}` devuelve productos con stock **mayor** al valor, no igual. `/price/{price}` devuelve precio **mayor o igual**, y usa `double` para un campo `BigDecimal`. `readProductByStock` lanza `ResourceNotFoundException` (404) cuando no hay resultados, mientras que el controlador contempla la lista vacía como 204 y otros endpoints similares responden 204.
- **Acción propuesta:** Documentar la semántica en la ruta o el parámetro, unificar la respuesta ante resultados vacíos y usar `BigDecimal` para el precio.

### H-20 · Posibles consultas N+1 al leer `productDetails` y `userDetails`

- **Ubicación:** `OrderServiceImpl.createOrder`, `OrderMapper`
- **Descripción:** La carga de productos se hace en una sola consulta, pero luego se accede a `productDetails` de cada producto. En una relación `@OneToOne(mappedBy)` Hibernate no suele cargar de forma diferida el lado inverso, por lo que puede lanzar una consulta adicional por producto. Algo parecido ocurre con `user.userDetails` al armar la respuesta.
- **Estado:** Por verificar con `spring.jpa.show-sql=true`.
- **Acción propuesta:** Si se confirma, usar `JOIN FETCH` o `@EntityGraph` en las consultas.

### H-21 · Código sin uso

- **Ubicación:** `OrderStatusEnum`, `OrderController`
- **Descripción:** `EN_PROCESO` no se asigna en ninguna transición. `getOrdersByDateEndReviewRange` y `getOrdersByDateSentRange` están implementadas en el servicio pero ningún endpoint las expone.
- **Acción propuesta:** Decidir con el equipo si se eliminan o se completan. Exponer las consultas por fecha de envío tiene sentido una vez corregido H-04.

### H-22 · Identificadores y rutas inconsistentes

- **Ubicación:** `UserController`, `SupplierController`, `CategoryProductController`, `Order`
- **Descripción:** Los usuarios se consultan y actualizan por UUID pero se eliminan por id numérico. `Order` no tiene UUID, así que sus ids son secuenciales. `/api/supplier` está en singular y las demás rutas en plural. `api/categoryproduct` y varias rutas de usuarios no empiezan con `/`. `SupplierController.delete` responde 200 y los demás `DELETE` responden 204.
- **Acción propuesta:** Definir una convención de rutas y de identificadores públicos, y aplicarla a toda la API.

### H-23 · Defectos menores de nomenclatura y validación

- **Ubicación:** Varios
- **Descripción:**
  - `CategoryProductService.readOrderByName` tiene nombre de órdenes en un servicio de categorías (copia y pega).
  - El parámetro `supllSupplierRequestDTO` tiene un error de escritura.
  - La expresión regular de `UserRequestDTO.username` es `[a-zA-Z1-9]` y excluye el dígito 0.
  - La contraseña se limita a 8-15 caracteres.
  - Hay comentarios con errores de escritura en varios archivos.
- **Acción propuesta:** Corregir durante la reestructuración, con commits pequeños.

---

## 5. Registro de avance

| Fecha | ID | Cambio realizado | Commit | Evidencia |
|---|---|---|---|---|
| 2026-12-08 | H-10 a H-23 | Hallazgos nuevos registrados por ingeniería inversa | | `docs/01-ingenieria-inversa/` |
| | | | | |

---

## 6. Hallazgos nuevos

> Se agregan aquí los hallazgos que aparezcan durante la medición de la línea base (JaCoCo, SonarQube, logs SQL) y la reestructuración.

| ID | Hallazgo | Archivo | Tipo | Prioridad | Origen | Estado |
|---|---|---|---|---|---|---|
| | | | | | | |
