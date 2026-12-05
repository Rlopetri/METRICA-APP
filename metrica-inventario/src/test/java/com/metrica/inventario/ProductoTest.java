
package com.metrica.inventario;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductoTest {

    @Test
    void registrarProductoCorrectamente() {

        Producto producto = new Producto(
                "P001",
                "Taladro",
                "Herramientas",
                10
        );

        assertEquals("P001", producto.getCodigo());
        assertEquals("Taladro", producto.getNombre());
        assertEquals("Herramientas", producto.getCategoria());
        assertEquals(10, producto.getCantidad());
    }

    @Test
    void rechazarCantidadNegativa() {

        assertThrows(IllegalArgumentException.class, () -> {
            new Producto(
                    "P002",
                    "Martillo",
                    "Herramientas",
                    -5
            );
        });
    }

    @Test
    void aceptarCategoriasPermitidas() {

        String[] categorias = {
                "Materiales",
                "Herramientas",
                "Equipos",
                "Mobiliario",
                "Otros"
        };

        for (String categoria : categorias) {

            Producto producto = new Producto(
                    "P003",
                    "Producto de prueba",
                    categoria,
                    10
            );

            assertEquals(categoria, producto.getCategoria());
        }
    }

    @Test
    void rechazarCategoriaNoValida() {

        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> new Producto(
                        "P004",
                        "Producto de prueba",
                        "Categoria inexistente",
                        5
                )
        );

        assertEquals(
                "La categoría seleccionada no es válida",
                excepcion.getMessage()
        );
    }

    @Test
    void rechazarCategoriaVacia() {

        IllegalArgumentException excepcion = assertThrows(
                IllegalArgumentException.class,
                () -> new Producto(
                        "P005",
                        "Producto de prueba",
                        "",
                        5
                )
        );

        assertEquals(
                "La categoría es obligatoria",
                excepcion.getMessage()
        );
    }

    @Test
    void eliminarEspaciosEnCategoria() {

        Producto producto = new Producto(
                "P006",
                "Producto de prueba",
                "  Materiales  ",
                5
        );

        assertEquals("Materiales", producto.getCategoria());
    }
}
