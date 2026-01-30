/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package decorador;

import java.util.Scanner;

/**
 *
 * @author Paul
 */
public class Decorador {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        Bebida cafe = new CafeSimple();
        
        do{
            System.out.println("CAFETERIA ESPE");
            System.out.println("1.Cafe simple");
            System.out.println("2. Agresgar Leche");
            System.out.println("3. Agresgar Azucar");
            System.out.println("4. Agresgar Crema");
            System.out.println("5. Agresgar Stevia");
            System.out.println("6. Salir");
            opcion = sc.nextInt();
            
            switch(opcion){
                case 1:
                    System.out.println(cafe.getDescirpcion() + " S" + cafe.getCosto());
                    break;
                case 2:
                    cafe = new Leche(cafe);
                    System.out.println(cafe.getDescirpcion() + "$" + cafe.getCosto());
                    break;
                case 3:
                    cafe = new Azucar(cafe);
                    System.out.println(cafe.getDescirpcion() + "$" + cafe.getCosto());
                    break;
                case 4:
                    cafe = new Crema(cafe);
                    System.out.println(cafe.getDescirpcion() + "$" + cafe.getCosto());
                    break;
                case 5:
                    cafe = new Stevia(cafe);
                    System.out.println(cafe.getDescirpcion() + "$" + cafe.getCosto());
                    break;
                case 6:
                    System.out.println("Su cafe esta listo....");
                    break;
                default: System.out.println("Opcion no disponible");break;
            }
        }while(opcion!=6);
    }
    
}
