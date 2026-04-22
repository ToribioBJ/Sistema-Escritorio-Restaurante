package dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    Connection conn;

    private final String DB_URL = "jdbc:mysql://localhost:3306/luckypanda";
    private final String USUAR = "root";
    private final String CONTR = "root";

    public void conectar() throws Exception {
        try {
            conn = DriverManager.getConnection(DB_URL, USUAR, CONTR);
        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }

    public void cerrar() throws Exception {
        if (conn != null) {
            if (!conn.isClosed()) {

            }
        }
    }
}
