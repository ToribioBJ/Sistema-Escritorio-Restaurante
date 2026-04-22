package modelo;

public class Cliente extends Persona {

    private int Id;
    private String dni;

    public Cliente() {
    }

    public Cliente(String dni, String nombreCompleto) {
        super(nombreCompleto);
        this.dni = dni;
    }
    
    
    public Cliente(int Id, String dni, String nombreCompleto) {
        super(nombreCompleto);
        this.Id = Id;
        this.dni = dni;
    }
    
    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    @Override
    public double obtenerBeneficios(int cantidad) {
        return cantidad > 5 ? 0.15 : 0.0;
    }
    public int getIdCliente() {
        return Id;
    }

}
