package dao;

import conexion.ConexionBD;
import modelos.Pais;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaisDAO {
  public boolean insertarPais(Pais pais) {
    String sql = "INSERT INTO paises (pais_nombre) VALUES (?)";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, pais.getNombre());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al insertar país: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public Pais obtenerPaisPorId(int id) {
    String sql = "SELECT pais_id, pais_nombre FROM paises WHERE pais_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return null;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          Pais pais = new Pais();
          pais.setId(rs.getInt("pais_id"));
          pais.setNombre(rs.getString("pais_nombre"));
          return pais;
        }
      }
    } catch (SQLException e) {
      System.out.println("Error al buscar país: " + e.getMessage());
      e.printStackTrace();
    }

    return null;
  }

  public List<Pais> listarPaises() {
    String sql = "SELECT pais_id, pais_nombre FROM paises ORDER BY pais_nombre";
    List<Pais> paises = new ArrayList<>();
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return paises;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
      while (rs.next()) {
        Pais pais = new Pais();
        pais.setId(rs.getInt("pais_id"));
        pais.setNombre(rs.getString("pais_nombre"));
        paises.add(pais);
      }
    } catch (SQLException e) {
      System.out.println("Error al listar países: " + e.getMessage());
      e.printStackTrace();
    }

    return paises;
  }

  public boolean actualizarPais(Pais pais) {
    String sql = "UPDATE paises SET pais_nombre = ? WHERE pais_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, pais.getNombre());
      pstmt.setInt(2, pais.getId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al actualizar país: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean eliminarPais(int id) {
    String sql = "DELETE FROM paises WHERE pais_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al eliminar país: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean paisExiste(int id) {
    String sql = "SELECT COUNT(*) FROM paises WHERE pais_id = ?";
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
      System.out.println("Error al validar país: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }
}
