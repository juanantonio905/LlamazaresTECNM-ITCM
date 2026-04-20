package com.mycompany.almacenoxxo;

public class Producto {
    String nombre;
    int cantidadStock;

    public Producto(String nombre, int cantidadStock) {
        this.nombre = nombre;
        this.cantidadStock = cantidadStock;
    }

    public void agregarCantidad(int cantidad) {
        this.cantidadStock += cantidad;
    }

    public void restarCantidad(int cantidad) {
        if (this.cantidadStock >= cantidad) {
            this.cantidadStock -= cantidad;
        }
    }
}