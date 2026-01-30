/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorador;

/**
 *
 * @author Paul
 */
public class Stevia extends BebidaDecorador{

    public Stevia(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescirpcion() {
        return bebida.getDescirpcion() + "+ Stevia ";
    }

    @Override
    public double getCosto() {
        return bebida.getCosto()+ 0.35;
    }
    
    
}
