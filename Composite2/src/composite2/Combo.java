/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package composite2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Paul
 */
public class Combo implements ComponenteAlimento{
    private String nombre;
    private double precio;
    
    private List<ComponenteAlimento> Alimentos = new ArrayList<>();

    public Combo(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    
    public void agregar(ComponenteAlimento alimento){
        Alimentos.add(alimento);
    }
    
    @Override
    public void mostrar() {
        System.out.println("Combo: " + nombre);
        for(ComponenteAlimento e : Alimentos){
            e.mostrar();
        }
    }

    @Override
    public double getPrecio() {
        double total = 0;
        for(ComponenteAlimento e : Alimentos){
            total = total + e.getPrecio() + precio ;
        }
        return total;
    }
}

