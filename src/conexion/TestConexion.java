package conexion;

import java.sql.Connection;

public class TestConexion {

    public static void main(String[] args) {
        try (Connection con = ConexionDB.getConnection()) {
            System.out.println("Conexion exitosa a PostgreSQL");
        } catch (Exception e) {
            System.out.println("Error de conexion: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
