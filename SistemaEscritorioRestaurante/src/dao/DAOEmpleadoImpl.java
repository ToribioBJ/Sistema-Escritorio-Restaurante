package dao;

import interfaces.DAOEmpleado;
import java.util.List;
import modelo.Empleado;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;

public class DAOEmpleadoImpl extends Conexion implements DAOEmpleado {

    public Empleado obtenerEmpleadoPorId(int id) throws Exception {
        Empleado empleado = null;
        String sql = "SELECT e.*, u.usuario, u.contraseña FROM empleado e "
                + "JOIN usuarios u ON e.id = u.empleado_id WHERE e.id = ?";
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                empleado = new Empleado();
                empleado.setId(rs.getInt("e.id"));
                empleado.setNombreCompleto(rs.getString("e.nombre_completo"));
                empleado.setTelefono(rs.getString("e.telefono"));
                empleado.setHorario(rs.getString("e.horario"));
                empleado.setNivelAcceso(rs.getString("e.nivel_acceso"));
                empleado.setUsuario(rs.getString("u.usuario"));
                empleado.setContraseña(rs.getString("u.contraseña"));
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al obtener el empleado por ID: " + e.getMessage());
        } finally {
            this.cerrar();
        }
        return empleado;
    }

    public Empleado obtenerEmpleadoPorUsuario(String usuario) throws Exception {
        Empleado empleado = null;
        // Cambiar la consulta para buscar por el usuario
        String sql = "SELECT e.*, u.usuario, u.contraseña FROM empleado e "
                + "JOIN usuarios u ON e.id = u.empleado_id WHERE u.usuario = ?"; // Cambiado e.id a u.usuario

        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setString(1, usuario); // Asignar el usuario en la consulta
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                empleado = new Empleado();
                empleado.setId(rs.getInt("e.id"));
                empleado.setNombreCompleto(rs.getString("e.nombre_completo"));
                empleado.setTelefono(rs.getString("e.telefono"));
                empleado.setHorario(rs.getString("e.horario"));
                empleado.setNivelAcceso(rs.getString("e.nivel_acceso"));
                empleado.setUsuario(rs.getString("u.usuario"));
                empleado.setContraseña(rs.getString("u.contraseña"));
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            throw new Exception("Error al obtener el empleado por usuario: " + e.getMessage());
        } finally {
            this.cerrar();
        }
        return empleado;
    }

    @Override
    public void registrar(Empleado emp) throws Exception {
        String sqlEmpleado = "INSERT INTO empleado (nombre_completo, telefono, horario, nivel_acceso) VALUES (?, ?, ?, ?)";
        String sqlUsuario = "INSERT INTO usuarios (usuario, contraseña, empleado_id) VALUES (?, ?, ?)";

        try {
            this.conectar();
            this.conn.setAutoCommit(false); // Inicia una transacción

            // Validar entradas
            if (emp.getNombreCompleto().isEmpty() || emp.getContraseña().isEmpty()) {
                throw new Exception("Nombre completo o contraseña no pueden estar vacíos.");
            }

            // Insertar empleado
            PreparedStatement psEmpleado = this.conn.prepareStatement(sqlEmpleado, PreparedStatement.RETURN_GENERATED_KEYS);
            psEmpleado.setString(1, emp.getNombreCompleto());
            psEmpleado.setString(2, emp.getTelefono());
            psEmpleado.setString(3, emp.getHorario());
            psEmpleado.setString(4, emp.getNivelAcceso());
            psEmpleado.executeUpdate();

            // Obtener el ID generado
            ResultSet rsEmpleado = psEmpleado.getGeneratedKeys();
            if (!rsEmpleado.next()) {
                throw new Exception("Error al obtener el ID del empleado.");
            }
            int empleadoId = rsEmpleado.getInt(1);

            // Generar usuario a partir del nombre
            String usuario = emp.getNombreCompleto().split(" ")[0].toLowerCase();

            // Insertar usuario con la contraseña sin cifrar (no recomendable para producción)
            PreparedStatement psUsuario = this.conn.prepareStatement(sqlUsuario);
            psUsuario.setString(1, usuario);
            psUsuario.setString(2, emp.getContraseña());
            psUsuario.setInt(3, empleadoId);
            psUsuario.executeUpdate();

            // Confirmar transacción
            this.conn.commit();
            psEmpleado.close();
            psUsuario.close();

            // Devuelve el usuario generado
            emp.setUsuario(usuario);
        } catch (Exception e) {
            this.conn.rollback(); // Revertir cambios en caso de error
            throw new Exception("Error al registrar empleado: " + e.getMessage());
        } finally {
            this.cerrar();
        }
    }

    @Override
    public void eliminar(Empleado emp) throws Exception {
        try {
            this.conectar();
            // Primero eliminar de la tabla usuarios
            PreparedStatement stUsuario = this.conn.prepareStatement("DELETE FROM usuarios WHERE empleado_id = ?");
            stUsuario.setInt(1, emp.getId());
            stUsuario.executeUpdate();

            // Luego eliminar del empleado
            PreparedStatement stEmpleado = this.conn.prepareStatement("DELETE FROM empleado WHERE id = ?");
            stEmpleado.setInt(1, emp.getId());
            stEmpleado.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Error al eliminar el empleado: " + e.getMessage());
        } finally {
            this.cerrar();
        }
    }

    @Override
    public List<Empleado> listar() throws Exception {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT e.*, u.usuario, u.contraseña FROM empleado e "
                + "JOIN usuarios u ON e.id = u.empleado_id";
        try {
            this.conectar();
            PreparedStatement st = this.conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Empleado emp = new Empleado();
                emp.setId(rs.getInt("e.id"));
                emp.setNombreCompleto(rs.getString("e.nombre_completo"));
                emp.setTelefono(rs.getString("e.telefono"));
                emp.setHorario(rs.getString("e.horario"));
                emp.setNivelAcceso(rs.getString("e.nivel_acceso"));
                emp.setUsuario(rs.getString("u.usuario"));
                emp.setContraseña(rs.getString("u.contraseña"));
                lista.add(emp);
            }
            rs.close();
            st.close();
        } catch (Exception e) {
            throw new Exception("Error al listar empleados: " + e.getMessage());
        } finally {
            this.cerrar();
        }
        return lista;
    }
}
