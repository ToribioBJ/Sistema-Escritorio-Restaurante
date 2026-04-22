package modelo;

public class Pedido extends Venta {

    private int Id;
    private int idPlato;
    private int idCliente;
    private int idEmpleado;
    private String NombreProducto;
    private int cant;
    private double precio;
    private double importe;
    private double Total;
    private String fecha_pedido;

    public Pedido() {
    }

    public Pedido(int idPlato, int idCliente, int idEmpleado, String NombreProducto, int cant, double precio, double importe, double Total, String fecha_pedido) {
        this.idPlato = idPlato;
        this.idCliente = idCliente;
        this.idEmpleado = idEmpleado;
        this.NombreProducto = NombreProducto;
        this.cant = cant;
        this.precio = precio;
        this.importe = importe;
        this.Total = Total;
        this.fecha_pedido = fecha_pedido;
    }

    public String getNombreProducto() {
        return NombreProducto;
    }

    public void setNombreProducto(String NombreProducto) {
        this.NombreProducto = NombreProducto;
    }

    @Override
    public int getId() {
        return Id;
    }

    @Override
    public void setId(int Id) {
        this.Id = Id;
    }

    public int getIdPlato() {
        return idPlato;
    }

    public void setIdPlato(int idPlato) {
        this.idPlato = idPlato;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getCant() {
        return cant;
    }

    public void setCant(int cant) {
        this.cant = cant;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public double getTotal() {
        return Total;
    }

    public void setTotal(double Total) {
        this.Total = Total;
    }

    public String getFecha_pedido() {
        return fecha_pedido;
    }

    public void setFecha_pedido(String fecha_pedido) {
        this.fecha_pedido = fecha_pedido;
    }

    public void asignarCliente(Cliente cliente) {
        this.idCliente = cliente.getId();
    }

    public void asignarEmpleado(Empleado empleado) {
        this.idEmpleado = empleado.getId();
    }

    public void asignarPlato(Plato plato) {
        this.idPlato = plato.getId();
        this.precio = plato.getPrecio();
    }

    @Override
    public double CalcularTotal(Pedido ListaVenta) {
        double subTotal = ListaVenta.getPrecio() * ListaVenta.getCant();
        double iva = subTotal * 0.18;
        return subTotal + iva;
    }

    public Pedido(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }
}
