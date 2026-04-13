package modelo.dao;

import conexion.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReporteDAO {

    public double obtenerTotalVentas() {
        String sql = "SELECT COALESCE(SUM(total), 0) AS total_ventas FROM venta";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble("total_ventas");
            }

        } catch (Exception e) {
            System.out.println("Error total ventas: " + e.getMessage());
        }

        return 0;
    }

    public String obtenerJoyaMasVendida() {
        String sql = "SELECT j.nombre, SUM(v.cantidad) AS total_vendido "
                + "FROM venta v "
                + "INNER JOIN joya j ON v.joya_id = j.id "
                + "GROUP BY j.nombre "
                + "ORDER BY total_vendido DESC "
                + "LIMIT 1";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getString("nombre") + " (" + rs.getInt("total_vendido") + ")";
            }

        } catch (Exception e) {
            System.out.println("Error joya más vendida: " + e.getMessage());
        }

        return "Sin ventas";
    }

    public String obtenerClienteConMasCompras() {
        String sql = "SELECT c.nombre, COUNT(v.id) AS total_compras "
                + "FROM venta v "
                + "INNER JOIN cliente c ON v.cliente_id = c.id "
                + "GROUP BY c.nombre "
                + "ORDER BY total_compras DESC "
                + "LIMIT 1";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getString("nombre") + " (" + rs.getInt("total_compras") + ")";
            }

        } catch (Exception e) {
            System.out.println("Error cliente con más compras: " + e.getMessage());
        }

        return "Sin compras";
    }
}
