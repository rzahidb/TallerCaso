package com.juego.tienda.modelo;

public class Jugador {
    private String nickname;
    private int nivel;
    private double oro; // Moneda del juego

    public Jugador(String nickname, int nivel, double oro) {
        this.nickname = nickname;
        this.nivel = nivel;
        this.oro = oro;
    }

    public String getNickname() { return nickname; }
    public int getNivel() { return nivel; }
    public double getOro() { return oro; }

    public void restarOro(double cantidad) {
        this.oro -= cantidad;
    }
}