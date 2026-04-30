package com.generation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class carritoTest {

    @Test
    void carritoNuevoEstaVacio() {
        carrito c = new carrito();
        assertTrue(c.estaVacio());
    }

    @Test
    void agregarProductoAumentaCantidad() {
        carrito c = new carrito();
        producto p = new producto("Cuaderno", 1000, 5);

        c.agregar(p);

        assertEquals(1, c.cantidadDeProductos());
    }

    @Test
    void totalEsSumaDePrecios() {
        carrito c = new carrito();

        producto p1 = new producto("A", 100.0, 1);
        producto p2 = new producto("B", 200.0, 1);

        c.agregar(p1);
        c.agregar(p2);

        assertEquals(300.0, c.calcularTotal());
    }

    @Test
    void carritoConProductosNoEstaVacio() {
        carrito c = new carrito();
        c.agregar(new producto("X", 100, 1));

        assertTrue(!c.estaVacio());
    }

    @Test
    void totalCarritoVacioEsCero() {
        carrito c = new carrito();
        assertEquals(0, c.calcularTotal());
    }

    @Test
    void stockNoCambiaSiLaOperacionFalla() {

        // ¿Qué comportamiento estoy probando?
        // Que si intento reducir más stock del disponible,
        // el stock original NO se modifica.

        // ¿Qué aserción uso y por qué?
        // Uso assertThrows para el error y assertEquals para verificar que el stock sigue igual.

        // ¿Qué valor espero?
        // El stock debe seguir siendo 2.

        producto producto = new producto("Marcador", 3000, 2);

        assertThrows(IllegalArgumentException.class, () -> {
            producto.reducirStock(5);
        });

        // Verifico que NO cambió
        assertEquals(2, producto.getStock());
    }
}
