package com.juego.tienda.utilidad;

import com.juego.tienda.modelo.Jugador;

// CLASES ESTÁTICAS: Utilidades que no necesitan ser instanciadas con "new"
public class CalculadoraEventos {

    // Método estático para calcular descuentos basados en el nivel del jugador
    public static double aplicarDescuentoPorNivel(Jugador jugador, double totalBase) {
        if (jugador.getNivel() >= 10) {
            System.out.println("¡Descuento de veterano (10%) aplicado!");
            return totalBase * 0.90;
        }
        return totalBase; // Sin descuento
    }
}