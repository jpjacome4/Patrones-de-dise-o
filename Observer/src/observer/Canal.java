/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;
import java.util.*;
/**
 *
 * @author Paul
 */
public class Canal {
    private List<Notificaciones> Usuarios = new ArrayList<>();
    private List<String> Videos = new ArrayList<>();
    
    
    public void suscribir (Notificaciones notificacion){
        Usuarios.add(notificacion);
    }
    
    public void subir(String Titulo){
        System.out.println("Nuevo Video de ChisagComunica " + Titulo);
        notificar(Titulo);
    }

    public void notificar(String Mensaje) {
        for(Notificaciones notifica : Usuarios){
            notifica.actualizar(Mensaje);
        }
    }
    
}
