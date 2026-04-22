package modelo;

public abstract class Venta {
    private int Id;
    
    abstract public double CalcularTotal(Pedido ListaVenta);

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        this.Id = id;
    }
    
    
}
