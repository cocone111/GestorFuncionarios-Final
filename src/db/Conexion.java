package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // Datos de conexión (Asegúrate de que XAMPP esté encendido)
    private static final String URL = "jdbc:mysql://localhost:3306/administracion_db";
    private static final String USER = "root"; 
    private static final String PASS = "";     

    public static Connection getConexion() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("¡Conexión exitosa a la base de datos!");
        } catch (SQLException e) {
            System.err.println("Error de conexión: Verifica que XAMPP esté encendido.");
            System.err.println("Detalle del error: " + e.getMessage());
        }
        return con;
    }
}