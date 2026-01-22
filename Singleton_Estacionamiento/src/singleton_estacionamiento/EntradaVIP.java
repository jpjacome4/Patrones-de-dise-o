package singleton_estacionamiento;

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
