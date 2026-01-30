/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decorador;

/**
 *
 * @author Paul
 */
public class Leche extends BebidaDecorador{

    public Leche(Bebida bebida) {
        super(bebida);
    }

    @Override
    public String getDescirpcion() {
        return bebida.getDescirpcion() + "+ Leche ";
    }

    @Override
    public double getCosto() {
        return bebida.getCosto()+ 0.50;
    }
    
}
