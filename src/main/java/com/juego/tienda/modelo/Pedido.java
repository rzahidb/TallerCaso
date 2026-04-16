package com.juego.tienda.modelo;

import com.juego.tienda.pago.MetodoPago;
import java.util.ArrayList;
import java.util.List;

// Clase encargada de gestionar el flujo de compra y agrupación de ítems.
public class Pedido {
    private Jugador jugador;
    private List<Item> carrito;

    public Pedido(Jugador jugador) {
        this.jugador = jugador;
        // Inicialización de la colección en el constructor para prevenir
        // excepciones de tipo NullPointerException en tiempo de ejecución.
        this.carrito = new ArrayList<>();
    }

    public void agregarItem(Item item) {
        carrito.add(item);
        System.out.println(item.getNombre() + " ha sido agregado al pedido.");
    }

    // Método para calcular el subtotal iterando sobre la colección.
    public double calcularTotalBase() {
        double total = 0;
        // Uso de for-each para optimizar la legibilidad del código.
        for (Item item : carrito) {
            total += item.getPrecio();
        }
        return total;
    }

    // Se inyecta la dependencia de la interfaz MetodoPago por parámetro.
    // Esto reduce el acoplamiento y permite procesar distintos métodos de pago dinámicamente.
    public void procesarCompra(MetodoPago metodoPago, double totalFinal) {
        System.out.println("Procesando transacción de " + totalFinal + " para el usuario " + jugador.getNickname() + "...");

        if (metodoPago.pagar(jugador, totalFinal)) {
            System.out.println("Transacción exitosa. Los ítems han sido entregados.");
            carrito.clear(); // Se limpia el estado del pedido tras una compra exitosa.
        } else {
            System.out.println("Transacción rechazada: Saldo insuficiente.");
        }
    }
}