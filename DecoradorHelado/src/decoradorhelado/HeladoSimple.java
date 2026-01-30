/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorhelado;

/**
 *
 * @author Paul
 */
public class HeladoSimple implements Helado{
    @Override
    public String getDescripcion() {
        return "Helado de Vainilla";
    }

    @Override
    public double getCosto() {
        return 1.00; // Precio base
    }
}
