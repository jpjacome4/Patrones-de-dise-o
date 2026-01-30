/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Factory2;

import java.util.Scanner;

/**
 *
 * @author Paul
 */
public class FactoryPagos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int op = 0;
        double monto;
        do{
            System.out.println("MOTODO DE PAGO");
            System.out.println("1. Pago en efectivo");
            System.out.println("2. Pago transferencia");
            System.out.println("3. PAgo Targeta");
            System.out.println("4. Salir");
            System.out.println("Seleccione una opcion...");
            op = sc.nextInt();
            sc.nextLine();
            System.out.println("Ingrese el monto del pago");
            monto = sc.nextInt();
            sc.nextLine();
            Pagos pago = PagosFactory.crearPago(op);
            
            if(pago != null){
                pago.procesarPago(monto);
            }else {
                System.out.println("Nose pudo realizar ell pago.");
            }
        }while(op!=4);
    }
}
    

