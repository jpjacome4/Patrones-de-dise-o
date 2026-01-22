/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton_estacionamiento;

/**
 *
 * @author Paul
 */
public class EntradaVIP {
    ControladorParqueo control = ControladorParqueo.getInstancia();

    public void ingresarSocio() {
        if (control.registrarIngreso()) {
            System.out.println("Entrada VIP: Socio ingresado. Cupos: " + control.getCuposDisponibles());
        } else {
            System.out.println("Entrada VIP: No hay espacio ni para VIP.");
        }
    }
}
