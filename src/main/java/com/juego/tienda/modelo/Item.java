package com.juego.tienda.modelo;

// Implementación de clase abstracta para aplicar el principio de abstracción.
// No se instanciará un "Item" genérico, sino objetos concretos derivados de esta clase.
public abstract class Item {

    // Encapsulamiento de atributos para proteger la integridad de los datos
    // y evitar modificaciones directas desde otras clases.
    private String nombre;
    private double precio;

    // Constructor principal para la inicialización de atributos
    public Item(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Se proveen únicamente métodos "getter" ya que las propiedades básicas
    // del ítem no deberían modificarse tras su creación.
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // Método abstracto que obliga a las clases hijas a definir su propia
    // implementación para mostrar los detalles del producto.
    public abstract void mostrarDetalle();
}