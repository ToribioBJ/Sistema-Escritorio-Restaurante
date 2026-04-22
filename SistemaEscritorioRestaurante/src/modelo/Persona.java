package modelo;

public abstract class Persona {
   private String nombreCompleto;
    

    public Persona() {
    }
    

    // Constructor para Cliente
    public Persona(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;      
    }

    // Getters y Setters
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
      
    public abstract double obtenerBeneficios(int cantidad);
}