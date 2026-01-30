/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package decoradorhelado;

/**
 *
 * @author Paul
 */
public abstract class HeladoDecorador implements Helado {
    protected Helado helado; // Referencia al helado que vamos a decorar

    public HeladoDecorador(Helado helado) {
        this.helado = helado;
    }

    @Override
    public String getDescripcion() {
        return helado.getDescripcion();
    }

    @Override
    public double getCosto() {
        return helado.getCosto();
    }
}
