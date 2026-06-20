package dao;

import conexion.ConexionBD;
import modelos.Cargo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CargoDAO {
  public boolean insertarCargo(Cargo cargo) {
    String sql = "INSERT INTO cargos (cargo_nombre, cargo_sueldo_minimo, cargo_sueldo_maximo) VALUES (?, ?, ?)";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, cargo.getNombre());
      pstmt.setDouble(2, cargo.getSueldoMinimo());
      pstmt.setDouble(3, cargo.getSueldoMaximo());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al insertar cargo: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public Cargo obtenerCargoPorId(int id) {
    String sql = "SELECT cargo_id, cargo_nombre, cargo_sueldo_minimo, cargo_sueldo_maximo FROM cargos WHERE cargo_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return null;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          Cargo cargo = new Cargo();
          cargo.setId(rs.getInt("cargo_id"));
          cargo.setNombre(rs.getString("cargo_nombre"));
          cargo.setSueldoMinimo(rs.getDouble("cargo_sueldo_minimo"));
          cargo.setSueldoMaximo(rs.getDouble("cargo_sueldo_maximo"));
          return cargo;
        }
      }
    } catch (SQLException e) {
      System.out.println("Error al buscar cargo: " + e.getMessage());
      e.printStackTrace();
    }

    return null;
  }

  public List<Cargo> listarCargos() {
    String sql = "SELECT cargo_id, cargo_nombre, cargo_sueldo_minimo, cargo_sueldo_maximo FROM cargos ORDER BY cargo_nombre";
    List<Cargo> cargos = new ArrayList<>();
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return cargos;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
      while (rs.next()) {
        Cargo cargo = new Cargo();
        cargo.setId(rs.getInt("cargo_id"));
        cargo.setNombre(rs.getString("cargo_nombre"));
        cargo.setSueldoMinimo(rs.getDouble("cargo_sueldo_minimo"));
        cargo.setSueldoMaximo(rs.getDouble("cargo_sueldo_maximo"));
        cargos.add(cargo);
      }
    } catch (SQLException e) {
      System.out.println("Error al listar cargos: " + e.getMessage());
      e.printStackTrace();
    }

    return cargos;
  }

  public boolean actualizarCargo(Cargo cargo) {
    String sql = "UPDATE cargos SET cargo_nombre = ?, cargo_sueldo_minimo = ?, cargo_sueldo_maximo = ? WHERE cargo_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, cargo.getNombre());
      pstmt.setDouble(2, cargo.getSueldoMinimo());
      pstmt.setDouble(3, cargo.getSueldoMaximo());
      pstmt.setInt(4, cargo.getId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al actualizar cargo: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean eliminarCargo(int id) {
    String sql = "DELETE FROM cargos WHERE cargo_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al eliminar cargo: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean cargoExiste(int id) {
    String sql = "SELECT COUNT(*) FROM cargos WHERE cargo_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      try (ResultSet rs = pstmt.executeQuery()) {
        rs.next();
        return rs.getInt(1) > 0;
      }
    } catch (SQLException e) {
      System.out.println("Error al validar cargo: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }
}
