package dao;

import interfaces.DAOPlato;
import java.util.List;
import modelo.Plato;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;

public class DAOPlatoImpl extends Conexion implements DAOPlato {

    public Plato obtenerPlatoPorID(int Id) throws Exception {
        Plato plato = null;  // Inicializar la variable
        String sql = "SELECT * FROM plato WHERE Id = ?";  // Consulta para obtener el plato

        try {
            this.conectar();  // Establecer la conexión a la base de datos
            PreparedStatement ps = this.conn.prepareStatement(sql);  // Preparar la declaración
            ps.setInt(1, Id);  // Establecer el nombre del plato como parámetro
            ResultSet rs = ps.executeQuery();  // Ejecutar la consulta

            if (rs.next()) {  // Si hay resultados
                plato = new Plato();  // Crear un nuevo objeto Plato
                plato.setID(rs.getInt("id"));  // Establecer el ID del plato
                plato.setNombre(rs.getString("nombre"));  // Establecer el nombre del plato
                plato.setPrecio(rs.getDouble("precio"));  // Establecer el precio del plato
                plato.setCategoria(rs.getString("categoria"));  // Establecer la categoría del plato
            } else {
                System.out.println("El plato no fue encontrado: " + Id);  // Mensaje de depuración
            }

            rs.close();  // Cerrar el ResultSet
            ps.close();  // Cerrar el PreparedStatement
        } catch (Exception e) {
            throw new Exception("Error al buscar el plato: " + e.getMessage());
        } finally {
            this.cerrar();  // Asegúrate de cerrar la conexión
        }
        return plato;  // Retornar el plato encontrado o null
    }

    public Plato obtenerPlatoPorNombre(String nombre) throws Exception {
        Plato plato = null;  // Inicializar la variable
        String sql = "SELECT * FROM plato WHERE nombre = ?";  // Consulta para obtener el plato

        try {
            this.conectar();  // Establecer la conexión a la base de datos
            PreparedStatement ps = this.conn.prepareStatement(sql);  // Preparar la declaración
            ps.setString(1, nombre);  // Establecer el nombre del plato como parámetro
            ResultSet rs = ps.executeQuery();  // Ejecutar la consulta

            if (rs.next()) {  // Si hay resultados
                plato = new Plato();  // Crear un nuevo objeto Plato
                plato.setID(rs.getInt("id"));  // Establecer el ID del plato
                plato.setNombre(rs.getString("nombre"));  // Establecer el nombre del plato
                plato.setPrecio(rs.getDouble("precio"));  // Establecer el precio del plato
                plato.setCategoria(rs.getString("categoria"));  // Establecer la categoría del plato
            } else {
                System.out.println("El plato no fue encontrado: " + nombre);  // Mensaje de depuración
            }

            rs.close();  // Cerrar el ResultSet
            ps.close();  // Cerrar el PreparedStatement
        } catch (Exception e) {
            throw new Exception("Error al buscar el plato: " + e.getMessage());
        } finally {
            this.cerrar();  // Asegúrate de cerrar la conexión
        }
        return plato;  // Retornar el plato encontrado o null
    }

    @Override
    public void registrar(Plato pla) throws Exception {
        String sql = "INSERT INTO plato (nombre, categoria, precio) VALUES (?, ?, ?)";
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setString(1, pla.getNombre());
            ps.setString(2, pla.getCategoria());
            ps.setDouble(3, pla.getPrecio());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Error al registrar el plato: " + e.getMessage());
        } finally {
            this.cerrar();
        }
    }

    @Override
    public void eliminar(Plato pla) throws Exception {
        String sql = "DELETE FROM plato WHERE id = ?";
        try {
            this.conectar();
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setInt(1, pla.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new Exception("Error al eliminar el plato: " + e.getMessage());
        } finally {
            this.cerrar();
        }
    }

    @Override
    public List<Plato> listar() throws Exception {
        List<Plato> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, categoria, precio FROM plato"; // Seleccionar columnas específicas
        try {
            this.conectar(); // Establecer la conexión
            try (PreparedStatement ps = this.conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Plato pla = new Plato();
                    pla.setID(rs.getInt("id")); // Asignar el ID del plato
                    pla.setNombre(rs.getString("nombre")); // Asignar el nombre
                    pla.setCategoria(rs.getString("categoria")); // Asignar la categoría
                    pla.setPrecio(rs.getDouble("precio")); // Asignar el precio
                    lista.add(pla); // Agregar el plato a la lista
                }
            }
        } catch (Exception e) {
            throw new Exception("Error al listar los platos: " + e.getMessage(), e);
        } finally {
            this.cerrar(); // Cerrar la conexión
        }
        return lista;
    }

    public double getPrecioPlatoPorNombre(String nombre) throws Exception {
        double precio = 0.0;
        String sql = "SELECT precio FROM plato WHERE nombre = ?";

        try {
            this.conectar();  // Conectar a la base de datos
            PreparedStatement ps = this.conn.prepareStatement(sql);
            ps.setString(1, nombre);  // Establecer el nombre del plato como parámetro
            ResultSet rs = ps.executeQuery();  // Ejecutar la consulta

            if (rs.next()) {
                precio = rs.getDouble("precio");  // Obtener el precio del plato
            } else {
                throw new Exception("Plato no encontrado: " + nombre);  // Si no se encuentra el plato
            }

            rs.close();  // Cerrar ResultSet
            ps.close();  // Cerrar PreparedStatement
        } catch (Exception e) {
            throw new Exception("Error al obtener el precio: " + e.getMessage());
        } finally {
            this.cerrar();  // Asegurarse de cerrar la conexión
        }

        return precio;
    }

}
