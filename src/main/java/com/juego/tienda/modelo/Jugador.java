package com.juego.tienda.modelo;

// Clase que modela al cliente del sistema.
public class Jugador {
    private String nickname;
    private int nivel;
    private double oro; // Representa el saldo disponible del usuario.

    public Jugador(String nickname, int nivel, double oro) {
        this.nickname = nickname;
        this.nivel = nivel;
        this.oro = oro;
    }

    public String getNickname() { return nickname; }
    public int getNivel() { return nivel; }
    public double getOro() { return oro; }

    // Método específico para deducir saldo. Es preferible implementar este comportamiento
    // en lugar de un "setOro" genérico para mantener un mayor control sobre las transacciones.
    public void restarOro(double cantidad) {
        this.oro -= cantidad;
    }
}