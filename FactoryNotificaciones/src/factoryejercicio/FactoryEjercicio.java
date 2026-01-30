/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package factoryejercicio;

/**
 *
 * @author Paul
 */
public class FactoryEjercicio {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        NotificacionFactory fabrica = new NotificacionFactory();
        
        Notificacion notificacion1 = fabrica.crearNotificacion("EMAIL");
        notificacion1.enviarMensaje("Hola, bienvenido al sistema.");
        
        Notificacion notificacion2 = fabrica.crearNotificacion("SMS");
        notificacion2.enviarMensaje("Tu código de verificación es 1234.");
    }
    
}
