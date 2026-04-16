package com.juego.tienda.modelo;

// HERENCIA: Una Poción "es un" Item
public class Pocion extends Item {
    private int puntosCuracion;

    public Pocion(String nombre, double precio, int puntosCuracion) {
        super(nombre, precio);
        this.puntosCuracion = puntosCuracion;
    }

    @Override
    public void mostrarDetalle() {
        System.out.println("Poción: " + getNombre() + " | Cura: " + puntosCuracion + " HP | Precio: " + getPrecio());
    }
}