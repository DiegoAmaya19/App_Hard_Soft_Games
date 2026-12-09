# 05 · Catálogo de endpoints

**Fase:** 2 · Ingeniería inversa
**Fuente:** los cinco controladores en `Backend/src/main/java/.../controller/`
**Total:** 53 endpoints

**Leyenda de la columna `@Valid`:** Sí = valida el cuerpo con Bean Validation. No = el cuerpo llega sin validar. `—` = no recibe cuerpo.

---

## 1. Resumen por recurso

| Recurso | Ruta base | Endpoints | CORS (`localhost:4200`) |
|---|---|---|---|
| Órdenes | `/api/orders` | 11 | No configurado |
| Productos | `/api/products` | 12 | Sí |
| Usuarios | `/api/users` | 14 | Comentado en el código |
| Proveedores | `/api/supplier` | 10 | Sí |
| Categorías | `api/categoryproduct` | 6 | Sí |

---

## 2. Órdenes · `/api/orders`

| Método | Ruta | Descripción | Éxito | `@Valid` | Observaciones |
|---|---|---|---|---|---|
| POST | `/register` | Crea una orden con sus detalles | 201 + `Location` | No | Ver `03-secuencia-createOrder.md` |
| GET | `/all` | Lista todas las órdenes | 200 | — | Sin paginación |
| GET | `/id/{id}` | Consulta una orden por id | 200 | — | Si no existe responde 500 (H-05) |
| GET | `/idUser/{idUser}` | Órdenes de un usuario | 200 | — | |
| GET | `/name/{name}` | Órdenes cuyo usuario contiene el texto en nombre o apellido | 200 | — | |
| GET | `/range?startDate&endDate` | Órdenes por fecha de creación | 200 | — | Fechas `yyyy-MM-dd`, interpretadas en UTC |
| GET | `/status/{status}` | Órdenes por estado | 200 | — | Distingue mayúsculas |
| GET | `/nameProduct/{nameProduct}` | Órdenes que contienen un producto por nombre | 200 | — | |
| PUT | `/updateStatusApproved/{id}` | `CREADA` → `APROBADA` | 200 | — | |
| PUT | `/updateStatusRejected/{id}` | `CREADA` o `APROBADA` → `RECHAZADA` | 200 | — | |
| PUT | `/updateStatusSent/{id}` | `APROBADA` → `ENVIADA` | 200 | — | Sin `@Transactional` (H-03) y escribe la fecha equivocada (H-04) |

---

## 3. Productos · `/api/products`

| Método | Ruta | Descripción | Éxito | `@Valid` | Observaciones |
|---|---|---|---|---|---|
| POST | `/register` | Crea un producto con sus detalles | 201 + `Location` | Sí | |
| GET | `/uuid/{uuid}` | Consulta por UUID | 200 | — | |
| GET | `/all?page&size` | Lista paginada | 200 | — | Por defecto página 0, tamaño 10 |
| GET | `/name?name&page&size` | Busca por nombre (contiene) | 200 o 204 | — | Ordenado por nombre ascendente |
| GET | `/categoryproduct/{categoryProduct}` | Productos por nombre de categoría | 200 | — | |
| GET | `/price/{price}` | Productos con precio mayor o igual | 200 o 204 | — | Ver H-19 |
| GET | `/reference/{reference}` | Consulta por referencia | 200 | — | |
| GET | `/stock/{stock}` | Productos con stock mayor al valor | 200 | — | Ver H-19 |
| GET | `/stock/asc?page&size` | Lista paginada por stock ascendente | 200 o 204 | — | |
| PUT | `/update/{uuid}` | Actualiza un producto | 201 + `Location` | Sí | Debería responder 200 (H-15) |
| DELETE | `/delete/{uuid}` | Elimina un producto | 204 | — | Sin verificar dependencias (H-18) |
| GET | `/count` | Cantidad de productos | 200 | — | |

---

## 4. Usuarios · `/api/users`

Las rutas del controlador no empiezan con `/` (por ejemplo `uuid/{uuid}`). Spring las resuelve igual.

| Método | Ruta | Descripción | Éxito | `@Valid` | Observaciones |
|---|---|---|---|---|---|
| POST | `/register` | Crea un usuario con sus detalles | 201 + `Location` | Sí | Guarda la contraseña en texto plano (H-10) |
| GET | `/uuid/{uuid}` | Consulta por UUID | 200 | — | |
| GET | `/view/{id}` | Consulta por id numérico | 200 | — | |
| GET | `/view/username/{username}` | Busca por nombre de usuario (contiene) | 200 | — | |
| GET | `/view/type/{type}` | Busca por tipo (`ADMIN` o `USER`) | 200 | — | Acepta minúsculas; un valor inválido produce 400 |
| GET | `/view/name/{name}` | Busca por nombre | 200 | — | |
| GET | `/view/lastname/{lastName}` | Busca por apellido | 200 | — | |
| GET | `/view/email/{email}` | Busca por correo | 200 | — | Dato personal en la URL (H-08) |
| GET | `/view/address/{address}` | Busca por dirección | 200 | — | Dato personal en la URL (H-08) |
| GET | `/view/city/{city}` | Busca por ciudad | 200 | — | |
| GET | `/view/all` | Lista todos los usuarios | 200 | — | Sin paginación ni protección (H-08) |
| PUT | `/update/{uuid}` | Actualiza un usuario | 201 + `Location` | Sí | Sobrescribe la contraseña sin cifrar (H-10) y responde 201 (H-15) |
| DELETE | `/delete/{id}` | Elimina un usuario | 204 | — | Usa id numérico, no UUID (H-22). Si no existe responde 500 (H-14) |
| GET | `/count` | Cantidad de usuarios | 200 | — | |

La respuesta de usuario (`UserResponseDTO`) no incluye la contraseña.

---

## 5. Proveedores · `/api/supplier`

| Método | Ruta | Descripción | Éxito | `@Valid` | Observaciones |
|---|---|---|---|---|---|
| POST | `/create` | Crea un proveedor | 201 + `Location` | Sí | |
| GET | `/id/{id}` | Consulta por id | 200 | — | |
| GET | `/nit/{nit}` | Consulta por NIT | 200 | — | |
| GET | `/company/{company}` | Busca por empresa | 200 | — | |
| GET | `/contact/{contact}` | Busca por contacto | 200 | — | |
| GET | `/all` | Lista todos | 200 | — | |
| GET | `/count` | Cantidad de proveedores | 200 | — | |
| GET | `/namecategory/{nameCategory}` | Proveedores por nombre de categoría | 200 | — | |
| PUT | `/update/{id}` | Actualiza un proveedor | 201 + `Location` | No | Falta `@Valid` (H-17) y responde 201 (H-15) |
| DELETE | `/delete/{id}` | Elimina un proveedor | 200 | — | Es el único `DELETE` que no responde 204 (H-22) |

---

## 6. Categorías · `api/categoryproduct`

| Método | Ruta | Descripción | Éxito | `@Valid` | Observaciones |
|---|---|---|---|---|---|
| POST | `/create` | Crea una categoría | 201 + `Location` | No | Falta `@Valid` (H-17) |
| GET | `/all` | Lista todas | 200 | — | |
| GET | `/id/{id}` | Consulta por id | 200 | — | |
| GET | `/namecategory/{nameCategory}` | Busca por nombre | 200 | — | El método del servicio se llama `readOrderByName` (H-23) |
| PUT | `/update/{id}` | Actualiza una categoría | 201 + `Location` | No | Falta `@Valid` (H-17) y responde 201 (H-15) |
| DELETE | `/delete/{id}` | Elimina una categoría | 204 | — | 409 si la usa un proveedor. No revisa productos (H-18) |

---

## 7. Manejo de errores (`GlobalExceptionHandler`)

| Excepción | Código HTTP | Formato | Dónde se origina |
|---|---|---|---|
| `IllegalArgumentException` | 400 | `ProblemDetail` | Transiciones inválidas de estado, valores de enum o UUID inválidos |
| `ResourceNotFoundException` | 404 | `ProblemDetail` + `resourceName`, `fieldName`, `fieldValue` | Recurso inexistente |
| `NoResourceFoundException` | 404 | `ProblemDetail` | Ruta inexistente |
| `CategoryInUseException` | 409 | JSON simple (`error`, `message`) | Eliminar categoría en uso |
| `NullPointerException` | 500 | `ProblemDetail` | `readOrderById` cuando no encuentra la orden y otros nulos no controlados |
| `RuntimeException` | 500 | `ProblemDetail` | Cualquier otro error en tiempo de ejecución |

Los errores de Bean Validation (`@Valid`) no tienen un manejador propio: se delega en el comportamiento por defecto de Spring.

Observaciones: el 409 usa un formato distinto al resto de errores, y el campo `type` de los `ProblemDetail` tiene un error de escritura (`htpps://`). Ver H-14.

---

## 8. Hallazgos relacionados

H-03, H-04, H-05, H-08, H-10, H-14, H-15, H-16, H-17, H-18, H-19, H-22, H-23. Ver [`../inventario-hallazgos.md`](../inventario-hallazgos.md).
