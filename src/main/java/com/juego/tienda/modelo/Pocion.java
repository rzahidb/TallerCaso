package com.juego.tienda.modelo;

// Aplicación del concepto de herencia. La clase Pocion deriva de Item.
public class Pocion extends Item {

    // Atributo específico de esta subclase.
    private int puntosCuracion;

    // Uso de super() para invocar el constructor de la clase padre.
    public Pocion(String nombre, double precio, int puntosCuracion) {
        super(nombre, precio);
        this.puntosCuracion = puntosCuracion;
    }

    // Aplicación de polimorfismo mediante la sobreescritura del método abstracto.
    @Override
    public void mostrarDetalle() {
        System.out.println("Poción: " + getNombre() + " | Cura: " + puntosCuracion + " HP | Precio: " + getPrecio());
    }
}