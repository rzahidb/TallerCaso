package com.juego.tienda.pago;

import com.juego.tienda.modelo.Jugador;

public class PagoConOro implements MetodoPago {
    @Override
    public boolean pagar(Jugador jugador, double monto) {
        if (jugador.getOro() >= monto) {
            jugador.restarOro(monto);
            return true;
        }
        return false;
    }
}