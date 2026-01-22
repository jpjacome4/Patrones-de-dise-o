package singleton_estacionamiento;

public class ControladorParqueo {
    private static ControladorParqueo instancia;
    private int cuposDisponibles = 10; // Capacidad total

    private ControladorParqueo() {
    
    } 

    public static ControladorParqueo getInstancia() {
        if (instancia == null) {
            instancia = new ControladorParqueo();
        }
        return instancia;
    }

    public boolean registrarIngreso() {
        if (cuposDisponibles > 0) {
            cuposDisponibles--;
            return true;
        }
        return false;
    }

    public void registrarSalida() {
        if (cuposDisponibles < 10) {
            cuposDisponibles++;
        }
    }

    public int getCuposDisponibles() {
        return cuposDisponibles;
    }
}