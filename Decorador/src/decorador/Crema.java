/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorador;

/**
 *
 * @author Paul
 */
public class Crema extends BebidaDecorador{

    public Crema(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescirpcion() {
        return bebida.getDescirpcion() + "+ Cema ";
    }

    @Override
    public double getCosto() {
        return bebida.getCosto()+ 0.25;
    }
    
}