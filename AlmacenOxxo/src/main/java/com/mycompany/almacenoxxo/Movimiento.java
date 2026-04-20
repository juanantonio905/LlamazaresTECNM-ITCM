package com.mycompany.almacenoxxo;
import java.util.ArrayList;

public class Movimiento {
    String tipo; // "Entrada" o "Salida"
    ArrayList<Transaccion> listaTransacciones = new ArrayList<>();

    public void agregarTransaccion(Transaccion t) {
        listaTransacciones.add(t);
    }

    public void procesarTransacciones() {
        for (Transaccion t : listaTransacciones) {
            if (tipo.equals("Entrada")) {
                t.producto.agregarCantidad(t.cantidad);
            } else {
                t.producto.restarCantidad(t.cantidad);
            }
            t.status = "Procesado";
        }
    }
}