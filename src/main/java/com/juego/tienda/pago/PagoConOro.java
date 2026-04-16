package com.juego.tienda.pago;

import com.juego.tienda.modelo.Jugador;

// Implementación concreta de la interfaz de pago.
public class PagoConOro implements MetodoPago {

    // Lógica de validación de fondos antes de efectuar el cobro.
    @Override
    public boolean pagar(Jugador jugador, double monto) {
        if (jugador.getOro() >= monto) {
            jugador.restarOro(monto);
            return true; // Transacción aprobada
        }
        return false; // Transacción denegada por fondos insuficientes
    }
}