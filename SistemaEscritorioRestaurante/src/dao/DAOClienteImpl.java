package dao;

import interfaces.DAOCliente;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import modelo.Cliente;

public class DAOClienteImpl extends Conexion implements DAOCliente {

   
    // Método para buscar cliente por ID
    public Cliente obtenerClientePorID(int id) throws Exception {
        Cliente cliente = null;
        String sql = "SELECT * FROM cliente WHERE id = ?";  
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setInt(1, id); // Buscar cliente por ID
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNombreCompleto(rs.getString("nombre"));
                cliente.setDni(rs.getString("dni"));
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al buscar cliente por ID: " + e.getMessage(), e);
        } finally {
            this.cerrar();
        }
        return cliente;
    }

    // Método para buscar cliente por DNI
    public Cliente obtenerClientePorDni(String dni) throws Exception {
        Cliente cliente = null;
        String sql = "SELECT * FROM cliente WHERE dni = ?";  
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setString(1, dni); // Buscar cliente por DNI
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNombreCompleto(rs.getString("nombre"));
                cliente.setDni(rs.getString("dni"));
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al buscar cliente por DNI: " + e.getMessage(), e);
        } finally {
            this.cerrar();
        }
        return cliente;
    }

    @Override
    public void registrar(Cliente cli) throws Exception {
        String sql = "INSERT INTO cliente(nombre, dni) VALUES(?, ?)";
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
            ps.setString(1, cli.getNombreCompleto());
            ps.setString(2, cli.getDni());
            ps.executeUpdate();

            // Recuperar el ID generado automáticamente
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                cli.setId(rs.getInt(1));
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al registrar el cliente: " + e.getMessage(), e);
        } finally {
            this.cerrar();
        }
    }

    @Override
    public void eliminar(Cliente cli) throws Exception {
        String sql = "DELETE FROM cliente WHERE id=?";
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setInt(1, cli.getId());
            ps.executeUpdate();
            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al eliminar el cliente: " + e.getMessage(), e);
        } finally {
            this.cerrar();
        }
    }

    @Override
    public List<Cliente> listar() throws Exception {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Cliente cli = new Cliente();
                cli.setId(rs.getInt("id"));
                cli.setNombreCompleto(rs.getString("nombre"));
                cli.setDni(rs.getString("dni"));
                lista.add(cli);
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al listar clientes: " + e.getMessage(), e);
        } finally {
            this.cerrar();
        }
        return lista;
    }

}