package com.juego.tienda;

import com.juego.tienda.modelo.*;
import com.juego.tienda.pago.*;
import com.juego.tienda.utilidad.CalculadoraEventos;

public class Main {
    public static void main(String[] args) {
        // 1. Creamos al cliente (Jugador)
        Jugador jugador1 = new Jugador("TamerZero", 15, 1000.0);

        // 2. Creamos los productos
        Item pocion1 = new Pocion("Poción Máxima", 200.0, 500);
        Item pocion2 = new Pocion("Revivir Básico", 350.0, 100);

        // 3. Mostramos detalles (Polimorfismo en acción)
        System.out.println("--- CATÁLOGO ---");
        pocion1.mostrarDetalle();
        pocion2.mostrarDetalle();
        System.out.println("----------------");

        // 4. Creamos el pedido
        Pedido miPedido = new Pedido(jugador1);
        miPedido.agregarItem(pocion1);
        miPedido.agregarItem(pocion2);

        // 5. Calculamos el total usando la clase estática de utilidad
        double totalBase = miPedido.calcularTotalBase();
        double totalFinal = CalculadoraEventos.aplicarDescuentoPorNivel(jugador1, totalBase);

        System.out.println("Total a pagar: " + totalFinal + " Oro");

        // 6. Procesamos el pago usando la interfaz
        MetodoPago metodo = new PagoConOro();
        miPedido.procesarCompra(metodo, totalFinal);

        System.out.println("Oro restante de " + jugador1.getNickname() + ": " + jugador1.getOro());
    }
}