/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite;

/**
 *
 * @author Paul
 */
public class Archivo implements ComponenteArchivo {
    private String nombre;
    private int tamaño;

    public Archivo(String nombre, int tamaño) {
        this.nombre = nombre;
        this.tamaño = tamaño;
    }
    
    
    @Override
    public void mostrar() {
        System.out.println("Archivo: " + nombre + "-- Tamaño: " + tamaño + "kb" );
    }

    @Override
    public int getTamaño() {
        return tamaño; 
    }
    
}
