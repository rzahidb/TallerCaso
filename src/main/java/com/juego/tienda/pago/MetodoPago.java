package com.juego.tienda.pago;

import com.juego.tienda.modelo.Jugador;

// Definición de interfaz para garantizar la flexibilidad y escalabilidad del sistema.
// Permite integrar futuros métodos de pago sin alterar el código existente.
public interface MetodoPago {
    // Contrato que toda clase de pago deberá implementar obligatoriamente.
    boolean pagar(Jugador jugador, double monto);
}