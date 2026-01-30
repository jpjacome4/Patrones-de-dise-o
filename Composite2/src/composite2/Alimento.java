/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite2;

/**
 *
 * @author Paul
 */
public class Alimento implements ComponenteAlimento {
    private String nombre;
    private double precio;

    public Alimento(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    
    
    @Override
    public void mostrar() {
        System.out.println("Alimento: " + nombre + "-- Precio: $" + precio );
    }

    @Override
    public double getPrecio() {
        return precio; 
    }
}
