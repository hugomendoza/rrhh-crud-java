package dao;

import conexion.ConexionBD;
import modelos.Ciudad;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CiudadDAO {
  public boolean insertarCiudad(Ciudad ciudad) {
    String sql = "INSERT INTO ciudades (ciud_nombre, ciud_pais_id) VALUES (?, ?)";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, ciudad.getNombre());
      pstmt.setInt(2, ciudad.getPaisId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al insertar ciudad: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public Ciudad obtenerCiudadPorId(int id) {
    String sql = "SELECT ciud_id, ciud_nombre, ciud_pais_id FROM ciudades WHERE ciud_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return null;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          Ciudad ciudad = new Ciudad();
          ciudad.setId(rs.getInt("ciud_id"));
          ciudad.setNombre(rs.getString("ciud_nombre"));
          ciudad.setPaisId(rs.getInt("ciud_pais_id"));
          return ciudad;
        }
      }
    } catch (SQLException e) {
      System.out.println("Error al buscar ciudad: " + e.getMessage());
      e.printStackTrace();
    }

    return null;
  }

  public List<Ciudad> listarCiudades() {
    String sql = "SELECT ciud_id, ciud_nombre, ciud_pais_id FROM ciudades ORDER BY ciud_nombre";
    List<Ciudad> ciudades = new ArrayList<>();
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return ciudades;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
      while (rs.next()) {
        Ciudad ciudad = new Ciudad();
        ciudad.setId(rs.getInt("ciud_id"));
        ciudad.setNombre(rs.getString("ciud_nombre"));
        ciudad.setPaisId(rs.getInt("ciud_pais_id"));
        ciudades.add(ciudad);
      }
    } catch (SQLException e) {
      System.out.println("Error al listar ciudades: " + e.getMessage());
      e.printStackTrace();
    }

    return ciudades;
  }

  public boolean actualizarCiudad(Ciudad ciudad) {
    String sql = "UPDATE ciudades SET ciud_nombre = ?, ciud_pais_id = ? WHERE ciud_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, ciudad.getNombre());
      pstmt.setInt(2, ciudad.getPaisId());
      pstmt.setInt(3, ciudad.getId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al actualizar ciudad: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean eliminarCiudad(int id) {
    String sql = "DELETE FROM ciudades WHERE ciud_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al eliminar ciudad: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean ciudadExiste(int id) {
    String sql = "SELECT COUNT(*) FROM ciudades WHERE ciud_id = ?";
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
      System.out.println("Error al validar ciudad: " + e.getMessage());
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
