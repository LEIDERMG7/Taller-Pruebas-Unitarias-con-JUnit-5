package com.generation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class productoTest {

    @Test
    void elPrecioEsCorrecto() {
        producto producto = new producto("Cuaderno", 5000, 10);
        assertEquals(5000, producto.getPrecio());
    }

    @Test
    void productoDisponibleConStock() {
        producto producto = new producto("Lapiz", 1000, 5);
        assertTrue(producto.estaDisponible());
    }

    @Test
    void productoNoDisponibleSinStock() {
        producto producto = new producto("Borrador", 800, 0);
        assertTrue(!producto.estaDisponible());
    }

    @Test
    void reducirStockFunciona() {
        producto producto = new producto("Regla", 2000, 10);
        producto.reducirStock(3);
        assertEquals(7, producto.getStock());
    }

    @Test
    void reducirStockInvalidoLanzaError() {
        producto producto = new producto("Marcador", 3000, 2);

        assertThrows(IllegalArgumentException.class, () -> {
            producto.reducirStock(5);
        });
    }

    @Test
    void precioNegativoLanzaError() {
        assertThrows(IllegalArgumentException.class, () -> {
            new producto("Error", -100, 5);
        });
    }
}