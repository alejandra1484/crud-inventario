package dao;

import modelo.Producto;
import java.sql.*;

public class ProductoDAO {

    public void crear(Producto p) {
        String sql = "INSERT INTO productos VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getDescripcion());
            ps.setDouble(4, p.getPrecioBase());
            ps.setDouble(5, p.getPrecioVenta());
            ps.setString(6, p.getCategoria());
            ps.setInt(7, p.getCantidad());
            ps.setBoolean(8, true);

            ps.executeUpdate();
            System.out.println("Creado");

        } catch (SQLException e) {
            System.out.println("Error BD: " + e.getMessage());
        }
    }

    public void buscar(String codigo) {
        String sql = "SELECT * FROM productos WHERE codigo=? AND activo=true";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Nombre: " + rs.getString("nombre"));
            } else {
                System.out.println("No existe");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void eliminar(String codigo) {
        String sql = "UPDATE productos SET activo=false WHERE codigo=?";

        try (Connection con = ConexionDB.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.executeUpdate();
            System.out.println("Eliminado lógico");

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}