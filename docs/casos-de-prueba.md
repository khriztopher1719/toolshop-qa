# Casos de prueba — Toolshop

## CART-001 — Añadir dos unidades de un producto al carrito

**Objetivo:** Comprobar que el carrito conserva el producto y la cantidad seleccionados y muestra el total esperado.

### Precondiciones

- La tienda local está disponible en http://localhost:4200.
- El usuario está sin iniciar sesión y el carrito está vacío.
- Combination Pliers está disponible con un precio unitario de $14.15 y existencias suficientes para dos unidades.

### Pasos y resultados esperados

| Paso | Acción | Resultado esperado |
|---|---|---|
| 1 | Abrir la tienda local. | Se muestra el catálogo de productos. |
| 2 | Seleccionar Combination Pliers. | Se abre el detalle del producto seleccionado. |
| 3 | Introducir 2 en el campo de cantidad. | El campo muestra 2. |
| 4 | Pulsar Add to cart. | Se añaden dos unidades al carrito. |
| 5 | Abrir el carrito desde el menú. | Se muestra Combination Pliers, con cantidad 2 y total general de $28.30. |

### Ejecución

- **Fecha:** 2026-12-14.
- **Entorno:** Toolshop local en Docker, Windows 11 y Microsoft Edge.
- **Tipo de ejecución:** Automatizada con Selenium y JUnit.
- **Resultado real:** El carrito mostró Combination Pliers, cantidad 2 y total general de $28.30.
- **Estado:** Aprobado.
- **Método automatizado:** `CarritoTest.agregarDosUnidadesAlCarrito()`.

### Evidencia

![Resultado aprobado de CART-001](evidencias/CART-001-resultado.png)
