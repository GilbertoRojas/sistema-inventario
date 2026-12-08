# Historial de versiones

## v1.0.0

- Primera versión del Sistema de Inventario.
- Clase Producto para representar y mostrar productos.
- Búsqueda de productos por código y por nombre.
- Programa principal SistemaInventario con menú para registrar, consultar y buscar productos.
- Pruebas automatizadas con JUnit (casos CP01 a CP07).

## v1.0.1 (no publicada)

- Se modificó la visualización del precio para mostrarlo con IVA.
- El workflow de liberación detectó la falla en las pruebas CP04 y CP06 y detuvo la publicación.

## v1.0.2

- Corrección del error en la visualización del precio.
- Validación satisfactoria de la funcionalidad Producto.

## v1.1.0 (retirada)

- Se agregó el total de piezas en inventario al consultar productos.
- Al desplegarla, la consulta de productos falló con IndexOutOfBoundsException.
- Se recuperó la versión estable v1.0.2 en el entorno de destino.
