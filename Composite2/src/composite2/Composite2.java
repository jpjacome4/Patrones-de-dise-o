package composite2;
import java.util.Scanner;

public class Composite2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("____________________________");
        System.out.println("ELIGA SU COMBO...");
        System.out.println("1. Combo Simple: Papas + cola");
        System.out.println("2. Combo Completo: Pollo + Papas + cola");
        int combo;
        int opcion;
        int alimen;
        combo = sc.nextInt();
        switch(combo){
                case 1:
                    Combo c1 = new Combo("Combo Simple", 2.00);
                    do{
                    System.out.println("========== SU COMBOO ============");
                    System.out.println("1. Agregar Alimento.");
                    System.out.println("2. Pagar.");
                    System.out.println("3. Salir.");
                    opcion = sc.nextInt();
                    switch(opcion){
                            case 1:                   
                                do{                       
                                    System.out.println("___________________________");
                                    System.out.println("==== MENU DE ALIMENTOS ====");
                                    System.out.println("1. Agregar papas.  0.50$");
                                    System.out.println("2. Agregar cola.  0.75$");
                                    System.out.println("3. Agregar Hamburgesa.  2.50$");   
                                    System.out.println("4. Menu princpal.");
                                    alimen = sc.nextInt();
                                    switch(alimen){
                                        case 1:
                                            Alimento a1 = new Alimento("Papas", 0.50);
                                            c1.agregar(a1);
                                            a1.mostrar();
                                            break;
                                        case 2:
                                            Alimento a2 = new Alimento("Cola", 0.75);
                                            c1.agregar(a2);
                                            a2.mostrar();
                                            break;
                                        case 3:
                                            Alimento a3 = new Alimento("Hamburguesa", 2.50);
                                            c1.agregar(a3);
                                            a3.mostrar();
                                            break;
                                        case 4:
                                            break;
                                    }
                                }while(alimen!=4);
                                break;
                            case 2:
                                c1.mostrar();
                                System.out.println("Precio Total: $" + c1.getPrecio());
                                break;
                            default : 
                                System.out.println("Opcion no valida.");
                                }
                            
                    }while(opcion != 3);
                case 2: 
                    Combo c2 = new Combo("Combo Completo" , 3.75);
                    do{
                    System.out.println("========== SU COMBOO ============");
                    System.out.println("1. Agregar Alimento.");
                    System.out.println("2. Pagar.");
                    System.out.println("3. Salir.");
                    opcion = sc.nextInt();
                    switch(opcion){
                            case 1:                   
                                do{                       
                                    System.out.println("___________________________");
                                    System.out.println("==== MENU DE ALIMENTOS ====");
                                    System.out.println("1. Agregar papas.  0.50$");
                                    System.out.println("2. Agregar cola.  0.75$");
                                    System.out.println("3. Agregar Hamburgesa.  2.50$");   
                                    System.out.println("4. Menu princpal.");
                                    alimen = sc.nextInt();
                                    switch(alimen){
                                        case 1:
                                            Alimento a1 = new Alimento("Papas", 0.50);
                                            c2.agregar(a1);
                                            a1.mostrar();
                                            break;
                                        case 2:
                                            Alimento a2 = new Alimento("Cola", 0.75);
                                            c2.agregar(a2);
                                            a2.mostrar();
                                            break;
                                        case 3:
                                            Alimento a3 = new Alimento("Hamburguesa", 2.50);
                                            c2.agregar(a3);
                                            a3.mostrar();
                                            break;
                                        case 4:
                                            break;
                                    }
                                }while(alimen!=4);
                                break;
                            case 2:
                                c2.mostrar();
                                System.out.println("Precio Total: $" + c2.getPrecio());
                                opcion = 3;
                                break;
                            default : 
                                System.out.println("Opcion no valida.");
                                }
                            
                    }while(opcion != 3);       
        }
    }
}
