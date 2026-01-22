package singleton_estacionamiento;
import java.util.Scanner;

public class Singleton_Estacionamiento {

    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
       
        do{
            System.out.println("_______________________");
            System.out.println("Sistea de Parking");
            System.out.println("1: Registrar Cliente");
            System.out.println("2: Registrar Socio");
            System.out.println("3: Ver total de autos");
            System.out.println("4: Salir");
            op = sc.nextInt(); sc.nextLine();
            switch(op){
                case 1: 
                    EntradaPrincipal puerta1 = new EntradaPrincipal();
                    puerta1.dejarPasarAuto();  
                    System.out.println("Auto ingresando al parking...");
                    break;
                case 2:
                    EntradaVIP puerta2 = new EntradaVIP();
                    puerta2.ingresarSocio();  
                    System.out.println("Auto del un socio ingresando al parking vip...");
                    break;
                case 3:
                     System.out.println("Cupos en el parking: " + ControladorParqueo.getInstancia().getCuposDisponibles());
                    System.out.println("Autos en el parking: " + (10-ControladorParqueo.getInstancia().getCuposDisponibles()));
                    break;
            }
        }while(op!=4);
    }
}
