package com.juego.tienda.pago;

import com.juego.tienda.modelo.Jugador;

// USO DE INTERFACES: Diseño flexible. Mañana puedes agregar PagoConGemas sin tocar el código viejo.
public interface MetodoPago {
    boolean pagar(Jugador jugador, double monto);
}