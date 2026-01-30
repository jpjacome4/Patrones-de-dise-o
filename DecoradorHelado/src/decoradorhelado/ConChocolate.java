/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorhelado;

/**
 *
 * @author Paul
 */
public class ConChocolate extends HeladoDecorador {

    public ConChocolate(Helado helado) {
        super(helado);
    }

    @Override
    public String getDescripcion() {
        return helado.getDescripcion() + ", con Chocolate";
    }

    @Override
    public double getCosto() {
        return helado.getCosto() + 0.50; // Sumamos 50 centavos
    }
}
    

