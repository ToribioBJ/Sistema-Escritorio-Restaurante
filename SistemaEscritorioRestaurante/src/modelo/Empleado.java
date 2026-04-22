package modelo;

import java.time.LocalDateTime;

public class Empleado extends Persona {

    LocalDateTime hoy = LocalDateTime.now();
    private int Id;
    private String usuario;
    private String contraseña;
    public String telefono;
    private String horario;
    private String nivelAcceso;

    //Crear Empleados de forma Manual
    public Empleado() {
    }
// Constructor que recibe todos los campos necesarios

    public Empleado(String nombreCompleto, String usuario, String contraseña, String telefono, String horario, String nivelAcceso) {
        super(nombreCompleto);
        this.usuario = usuario;
        this.contraseña = contraseña;
        this.telefono = telefono;
        this.horario = horario;
        this.nivelAcceso = nivelAcceso;
    }

    public Empleado(String nombreCompleto, String contraseña, String telefono, String horario, String nivelAcceso) {
        super(nombreCompleto);
        this.contraseña = contraseña;
        this.telefono = telefono;
        this.horario = horario;
        this.nivelAcceso = nivelAcceso;
    }


    public LocalDateTime getHoy() {
        return hoy;
    }

    public void setHoy(LocalDateTime hoy) {
        this.hoy = hoy;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        this.Id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getNivelAcceso() {
        return nivelAcceso;
    }

    public void setNivelAcceso(String NivelAcceso) {
        this.nivelAcceso = NivelAcceso;
    }

    @Override
    public double obtenerBeneficios(int CantidadVentas) {
        return CantidadVentas > 5 ? 0.15 : 0.0;
    }

    public int getIdEmpleado() {
        return Id;
    }
}
