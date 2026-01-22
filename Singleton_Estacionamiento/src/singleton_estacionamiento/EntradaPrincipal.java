package singleton_estacionamiento;


public class EntradaPrincipal {
    ControladorParqueo control = ControladorParqueo.getInstancia();

    public void dejarPasarAuto() {
        if (control.registrarIngreso()) {
            System.out.println("Entrada Principal: Auto ingresado. Cupos: " + control.getCuposDisponibles());
        } else {
            System.out.println("Entrada Principal: ¡ERROR! Parqueo lleno.");
        }
    }
}
