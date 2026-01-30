/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factoryejercicio;

/**
 *
 * @author Paul
 */
public class NotificacionFactory {
    public Notificacion crearNotificacion(String tipo) {
        if (tipo == null || tipo.isEmpty()) {
            return null;
        }
        
        if (tipo.equalsIgnoreCase("EMAIL")) {
            return new NotificacionEmail();
        } else if (tipo.equalsIgnoreCase("SMS")) {
            return new NotificacionSMS();
        }
        
        return null;
    }  
}
