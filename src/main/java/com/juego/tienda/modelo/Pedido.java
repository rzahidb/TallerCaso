package com.juego.tienda.modelo;

import com.juego.tienda.pago.MetodoPago;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Jugador jugador;
    private List<Item> carrito;

    public Pedido(Jugador jugador) {
        this.jugador = jugador;
        this.carrito = new ArrayList<>(); // Inicializamos la lista
    }

    public void agregarItem(Item item) {
        carrito.add(item);
        System.out.println(item.getNombre() + " agregado al carrito.");
    }

    public double calcularTotalBase() {
        double total = 0;
        for (Item item : carrito) {
            total += item.getPrecio();
        }
        return total;
    }

    // Recibe cualquier forma de pago gracias a la Interfaz
    public void procesarCompra(MetodoPago metodoPago, double totalFinal) {
        System.out.println("Procesando pago de " + totalFinal + " para " + jugador.getNickname() + "...");
        if (metodoPago.pagar(jugador, totalFinal)) {
            System.out.println("¡Compra exitosa! Items entregados.");
            carrito.clear(); // Vaciamos el carrito tras la compra
        } else {
            System.out.println("Error: Fondos insuficientes.");
        }
    }
}