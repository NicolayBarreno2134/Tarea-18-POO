package proyectoBD;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public static Connection getConexion() throws SQLException{
        String url = "jdbc:postgresql://localhost:5432/proyecto18";
        String user = "postgres";
        String pass = "123456";

        return DriverManager.getConnection(url,user,pass);
    }
}
