/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factoryejercicio;

/**
 *
 * @author Paul
 */
public class NotificacionSMS implements Notificacion {
    @Override
    public void enviarMensaje(String mensaje) {
        System.out.println(" Enviando SMS: " + mensaje);
    }
    
}
