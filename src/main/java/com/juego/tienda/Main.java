package com.juego.tienda;

import com.juego.tienda.modelo.*;
import com.juego.tienda.pago.*;
import com.juego.tienda.utilidad.CalculadoraEventos;

// Clase principal para la ejecución y validación de los requerimientos del caso de estudio.
public class Main {
    public static void main(String[] args) {

        // 1. Instanciación del objeto Jugador con datos de prueba.
        Jugador jugador1 = new Jugador("TamerZero", 15, 1000.0);

        // 2. Creación de objetos derivados de la clase abstracta Item.
        Item pocion1 = new Pocion("Poción Máxima", 200.0, 500);
        Item pocion2 = new Pocion("Revivir Básico", 350.0, 100);

        // 3. Validación de polimorfismo mediante la invocación del método sobrescrito.
        System.out.println("--- CATÁLOGO DEL SISTEMA ---");
        pocion1.mostrarDetalle();
        pocion2.mostrarDetalle();
        System.out.println("----------------------------");

        // 4. Inicialización del flujo de pedido y asignación de ítems.
        Pedido miPedido = new Pedido(jugador1);
        miPedido.agregarItem(pocion1);
        miPedido.agregarItem(pocion2);

        // 5. Cálculo de totales y validación del método estático de utilidad.
        double totalBase = miPedido.calcularTotalBase();
        double totalFinal = CalculadoraEventos.aplicarDescuentoPorNivel(jugador1, totalBase);

        System.out.println("Total a facturar: " + totalFinal + " Unidades de Oro");

        // 6. Validación de la interfaz y procesamiento de la transacción.
        MetodoPago metodo = new PagoConOro();
        miPedido.procesarCompra(metodo, totalFinal);

        // Comprobación de la actualización correcta del estado del objeto Jugador.
        System.out.println("Saldo actualizado del usuario " + jugador1.getNickname() + ": " + jugador1.getOro());
    }
}