package com.juego.tienda.modelo;

// ABSTRACCIÓN: Clase abstracta genérica para cualquier producto de la tienda.
public abstract class Item {
    // ENCAPSULACIÓN: Atributos privados, accesibles solo por getters/setters.
    private String nombre;
    private double precio;

    public Item(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // Método abstracto que cada hijo deberá implementar a su manera
    public abstract void mostrarDetalle();
}