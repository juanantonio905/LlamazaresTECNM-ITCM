package com.mycompany.almacenoxxo;

public class Transaccion {
    Producto producto;
    int cantidad;
    String status; // "Procesado" o "Pendiente"

    public Transaccion(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.status = "Pendiente";
    }
    // Aquí puedes agregar los métodos establecerProducto, etc., que pide la imagen
}