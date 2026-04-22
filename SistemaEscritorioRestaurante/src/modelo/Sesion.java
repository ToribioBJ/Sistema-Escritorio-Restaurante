
package modelo;

public class Sesion {
    private static Sesion instancia;
    private int idEmpleado;

    private Sesion() {
        // Constructor privado para evitar instanciación directa
    }

    public static Sesion getInstancia() {
        if (instancia == null) {
            instancia = new Sesion();
        }
        return instancia;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }
}

