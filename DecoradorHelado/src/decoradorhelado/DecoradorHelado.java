/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package decoradorhelado;

/**
 *
 * @author Paul
 */
public class DecoradorHelado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Helado  miHelado = new HeladoSimple();
        System.out.println(miHelado.getDescripcion() + " cuesta $" + miHelado.getCosto());
        
        miHelado = new ConChocolate(miHelado);
        System.out.println(miHelado.getDescripcion() + " cuesta $" + miHelado.getCosto());
    }
    
}
