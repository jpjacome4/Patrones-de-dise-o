/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Factory2;

/**
 *
 * @author Paul
 */
public class PagoTargeta implements Pagos{
    @Override
    public void procesarPago(double monto) {
        System.out.println("Se paga con targueta la cantidad de $" 
        + monto);
    }
}
