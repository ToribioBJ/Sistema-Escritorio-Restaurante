package dao;

import interfaces.DAOPedido;
import modelo.Pedido;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class DAOPedidoImpl extends Conexion implements DAOPedido {

    public Pedido obtenerPedidoPorId(int Id) throws Exception {
        Pedido pedido = null;
        String sql = "SELECT * FROM pedido WHERE id = ?";
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setInt(1, Id);  // Buscar por el ID del pedido
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                pedido = new Pedido();
                pedido.setId(rs.getInt("id"));              // ID del pedido
                pedido.setIdCliente(rs.getInt("id_cliente"));  // ID del cliente
                pedido.setIdPlato(rs.getInt("id_plato"));  // ID del plato
                pedido.setIdEmpleado(rs.getInt("id_empleado")); // ID del empleado
                pedido.setCant(rs.getInt("cantidad"));      // Cantidad
                pedido.setPrecio(rs.getDouble("precio"));   // Precio unitario
                pedido.setImporte(rs.getDouble("importe")); // Importe total
                pedido.setFecha_pedido(rs.getString("fecha_pedido")); // Fecha del pedido
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al obtener el pedido: " + e.getMessage(), e);
        } finally {
            this.cerrar();
        }
        return pedido;
    }

    @Override
    public void registrar(Pedido ped) throws Exception {
        String sql = "INSERT INTO pedido (id_cliente, id_plato, id_empleado, cantidad, precio) "
                + "VALUES (?, ?, ?, ?, ?)";
        try {
            this.conectar();

            // Preparar la declaración con la opción de obtener la clave generada
            PreparedStatement ps = this.conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setInt(1, ped.getIdCliente());
            ps.setInt(2, ped.getIdPlato());
            ps.setInt(3, ped.getIdEmpleado());
            ps.setInt(4, ped.getCant());
            ps.setDouble(5, ped.getPrecio());

            // Ejecutar la inserción
            int filasInsertadas = ps.executeUpdate();

            if (filasInsertadas > 0) {
                // Recuperar el ID generado automáticamente
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int idGenerado = rs.getInt(1);  // El primer campo es el ID generado
                    ped.setId(idGenerado);  // Asignamos el ID generado al objeto Pedido
                    System.out.println("Pedido registrado con éxito. ID generado: " + idGenerado);
                }
                rs.close();
            }

            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al registrar el pedido: " + e.getMessage(), e);
        } finally {
            this.cerrar();
        }
    }

    @Override
    public void eliminar(Pedido ped) throws Exception {
        String sql = "DELETE FROM pedido WHERE id = ?";
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setInt(1, ped.getId());
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            throw e;
        } finally {
            this.cerrar();
        }
    }

    @Override
    public List<Pedido> listar() throws Exception {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedido";
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Pedido pedido = new Pedido();
                pedido.setId(rs.getInt("id"));
                pedido.setIdCliente(rs.getInt("id_cliente"));
                pedido.setIdPlato(rs.getInt("id_plato"));
                pedido.setIdEmpleado(rs.getInt("id_empleado"));
                pedido.setCant(rs.getInt("cantidad"));
                pedido.setPrecio(rs.getDouble("precio"));
                pedido.setImporte(rs.getDouble("importe"));
                pedido.setFecha_pedido(rs.getString("fecha_pedido"));
                lista.add(pedido);
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al listar los pedidos: " + e.getMessage(), e);
        } finally {
            this.cerrar();
        }
        return lista;
    }

}
