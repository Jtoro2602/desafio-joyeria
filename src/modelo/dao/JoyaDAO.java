package modelo.dao;

import conexion.ConexionDB;
import modelo.vo.JoyaVO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JoyaDAO {

    public boolean insertar(JoyaVO joya) {
        String sql = "INSERT INTO joya(nombre, material, peso, precio, stock) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, joya.getNombre());
            ps.setString(2, joya.getMaterial());
            ps.setDouble(3, joya.getPeso());
            ps.setDouble(4, joya.getPrecio());
            ps.setInt(5, joya.getStock());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar joya: " + e.getMessage());
            return false;
        }
    }

    public List<JoyaVO> listar() {
        List<JoyaVO> lista = new ArrayList<>();
        String sql = "SELECT * FROM joya ORDER BY id";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                JoyaVO joya = new JoyaVO();
                joya.setId(rs.getInt("id"));
                joya.setNombre(rs.getString("nombre"));
                joya.setMaterial(rs.getString("material"));
                joya.setPeso(rs.getDouble("peso"));
                joya.setPrecio(rs.getDouble("precio"));
                joya.setStock(rs.getInt("stock"));

                lista.add(joya);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar joyas: " + e.getMessage());
        }

        return lista;
    }

    public boolean actualizar(JoyaVO joya) {
        String sql = "UPDATE joya SET nombre=?, material=?, peso=?, precio=?, stock=? WHERE id=?";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, joya.getNombre());
            ps.setString(2, joya.getMaterial());
            ps.setDouble(3, joya.getPeso());
            ps.setDouble(4, joya.getPrecio());
            ps.setInt(5, joya.getStock());
            ps.setInt(6, joya.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar joya: " + e.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM joya WHERE id=?";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error al eliminar joya: " + e.getMessage());
            return false;
        }
    }

    public JoyaVO buscarPorId(int id) {
        String sql = "SELECT * FROM joya WHERE id=?";

        try (Connection con = ConexionDB.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    JoyaVO joya = new JoyaVO();
                    joya.setId(rs.getInt("id"));
                    joya.setNombre(rs.getString("nombre"));
                    joya.setMaterial(rs.getString("material"));
                    joya.setPeso(rs.getDouble("peso"));
                    joya.setPrecio(rs.getDouble("precio"));
                    joya.setStock(rs.getInt("stock"));
                    return joya;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar joya: " + e.getMessage());
        }

        return null;
    }
}
