package modelo.dao;

import conexion.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO {

    public boolean registrarVenta(int clienteId, int joyaId, int cantidad) {
        String sqlBuscarJoya = "SELECT stock, precio FROM joya WHERE id=?";
        String sqlInsertVenta = "INSERT INTO venta(cliente_id, joya_id, cantidad, precio_unitario, total) VALUES (?, ?, ?, ?, ?)";
        String sqlActualizarStock = "UPDATE joya SET stock=? WHERE id=?";

        Connection con = null;

        try {
            con = ConexionDB.getConnection();
            con.setAutoCommit(false);

            int stockActual = 0;
            double precio = 0;

            try (PreparedStatement ps = con.prepareStatement(sqlBuscarJoya)) {
                ps.setInt(1, joyaId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        stockActual = rs.getInt("stock");
                        precio = rs.getDouble("precio");
                    } else {
                        throw new Exception("La joya no existe");
                    }
                }
            }

            if (cantidad > stockActual) {
                throw new Exception("Stock insuficiente");
            }

            double total = cantidad * precio;

            try (PreparedStatement ps = con.prepareStatement(sqlInsertVenta)) {
                ps.setInt(1, clienteId);
                ps.setInt(2, joyaId);
                ps.setInt(3, cantidad);
                ps.setDouble(4, precio);
                ps.setDouble(5, total);
                ps.executeUpdate();
            }

            try (PreparedStatement ps = con.prepareStatement(sqlActualizarStock)) {
                ps.setInt(1, stockActual - cantidad);
                ps.setInt(2, joyaId);
                ps.executeUpdate();
            }

            con.commit();
            return true;

        } catch (Exception e) {
            try {
                if (con != null) {
                    con.rollback();
                }
            } catch (Exception ex) {
                System.out.println("Error rollback: " + ex.getMessage());
            }

            System.out.println("Error al registrar venta: " + e.getMessage());
            return false;

        } finally {
            try {
                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }
            } catch (Exception e) {
                System.out.println("Error cerrando conexión: " + e.getMessage());
            }
        }
    }

    public List<Object[]> listarVentas() {
        List<Object[]> lista = new ArrayList<>();

        String sql = "SELECT v.id, c.nombre AS cliente, j.nombre AS joya, v.cantidad, v.precio_unitario, v.total, v.fecha "
                + "FROM venta v "
                + "INNER JOIN cliente c ON v.cliente_id = c.id "
                + "INNER JOIN joya j ON v.joya_id = j.id "
                + "ORDER BY v.fecha DESC";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("cliente"),
                    rs.getString("joya"),
                    rs.getInt("cantidad"),
                    rs.getDouble("precio_unitario"),
                    rs.getDouble("total"),
                    rs.getTimestamp("fecha")
                });
            }

        } catch (Exception e) {
            System.out.println("Error al listar ventas: " + e.getMessage());
        }

        return lista;
    }

    public List<Object[]> listarVentasPorCliente(String nombreCliente) {
        List<Object[]> lista = new ArrayList<>();

        String sql = "SELECT v.id, c.nombre AS cliente, j.nombre AS joya, v.cantidad, v.precio_unitario, v.total, v.fecha "
                + "FROM venta v "
                + "INNER JOIN cliente c ON v.cliente_id = c.id "
                + "INNER JOIN joya j ON v.joya_id = j.id "
                + "WHERE c.nombre = ? "
                + "ORDER BY v.fecha DESC";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombreCliente);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getString("joya"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio_unitario"),
                        rs.getDouble("total"),
                        rs.getTimestamp("fecha")
                    });
                }
            }

        } catch (Exception e) {
            System.out.println("Error al filtrar ventas por cliente: " + e.getMessage());
        }

        return lista;
    }

    public List<Object[]> listarVentasPorFecha(String fechaDesde, String fechaHasta) {
        List<Object[]> lista = new ArrayList<>();

        String sql = "SELECT v.id, c.nombre AS cliente, j.nombre AS joya, v.cantidad, v.precio_unitario, v.total, v.fecha "
                + "FROM venta v "
                + "INNER JOIN cliente c ON v.cliente_id = c.id "
                + "INNER JOIN joya j ON v.joya_id = j.id "
                + "WHERE DATE(v.fecha) BETWEEN ? AND ? "
                + "ORDER BY v.fecha DESC";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(fechaDesde));
            ps.setDate(2, java.sql.Date.valueOf(fechaHasta));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Object[]{
                        rs.getInt("id"),
                        rs.getString("cliente"),
                        rs.getString("joya"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio_unitario"),
                        rs.getDouble("total"),
                        rs.getTimestamp("fecha")
                    });
                }
            }

        } catch (Exception e) {
            System.out.println("Error al filtrar ventas por fecha: " + e.getMessage());
        }

        return lista;
    }

}
