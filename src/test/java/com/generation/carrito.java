package com.generation;

import java.util.ArrayList;
import java.util.List;

public class carrito {

    private List<producto> productos = new ArrayList<>();

    public void agregar(producto p) {
        productos.add(p);
    }

    public int cantidadDeProductos() {
        return productos.size();
    }

    public double calcularTotal() {
        double total = 0;

        for (producto p : productos) {
            total += p.getPrecio();
        }

        return total;
    }

    public boolean estaVacio() {
        return productos.isEmpty();
    }
}