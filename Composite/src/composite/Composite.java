/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package composite;

/**
 *
 * @author Paul
 */
public class Composite {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Archivo a1 = new Archivo("Dos mil 16.mp3", 4500);
        Archivo a2 = new Archivo("En tus sueños.mp3", 4000);
        Archivo a3 = new Archivo("Ultimo tour Del Mundo.jpg", 6570);
        
        //Carpeta Principal
        Carpeta raiz = new Carpeta("My playlist");
        
        //subcarpeta
        Carpeta imagen = new Carpeta("Imagenes");
        
        raiz.agregar(a1);
        raiz.agregar(a2);
        raiz.agregar(imagen);
        imagen.agregar(a3);
        
        raiz.mostrar();
        System.out.println("Tamaño total: " + raiz.getTamaño() + "kb");
        
        
    }
    
}
