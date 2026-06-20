package dao;

import conexion.ConexionBD;
import modelos.Localizacion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LocalizacionDAO {
  public boolean insertarLocalizacion(Localizacion localizacion) {
    String sql = "INSERT INTO localizaciones (localiz_direccion, localiz_ciudad_id) VALUES (?, ?)";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, localizacion.getDireccion());
      pstmt.setInt(2, localizacion.getCiudadId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al insertar localización: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public Localizacion obtenerLocalizacionPorId(int id) {
    String sql = "SELECT localiz_id, localiz_direccion, localiz_ciudad_id FROM localizaciones WHERE localiz_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return null;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          Localizacion localizacion = new Localizacion();
          localizacion.setId(rs.getInt("localiz_id"));
          localizacion.setDireccion(rs.getString("localiz_direccion"));
          localizacion.setCiudadId(rs.getInt("localiz_ciudad_id"));
          return localizacion;
        }
      }
    } catch (SQLException e) {
      System.out.println("Error al buscar localización: " + e.getMessage());
      e.printStackTrace();
    }

    return null;
  }

  public List<Localizacion> listarLocalizaciones() {
    String sql = "SELECT localiz_id, localiz_direccion, localiz_ciudad_id FROM localizaciones ORDER BY localiz_direccion";
    List<Localizacion> localizaciones = new ArrayList<>();
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return localizaciones;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
      while (rs.next()) {
        Localizacion localizacion = new Localizacion();
        localizacion.setId(rs.getInt("localiz_id"));
        localizacion.setDireccion(rs.getString("localiz_direccion"));
        localizacion.setCiudadId(rs.getInt("localiz_ciudad_id"));
        localizaciones.add(localizacion);
      }
    } catch (SQLException e) {
      System.out.println("Error al listar localizaciones: " + e.getMessage());
      e.printStackTrace();
    }

    return localizaciones;
  }

  public boolean actualizarLocalizacion(Localizacion localizacion) {
    String sql = "UPDATE localizaciones SET localiz_direccion = ?, localiz_ciudad_id = ? WHERE localiz_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, localizacion.getDireccion());
      pstmt.setInt(2, localizacion.getCiudadId());
      pstmt.setInt(3, localizacion.getId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al actualizar localización: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean eliminarLocalizacion(int id) {
    String sql = "DELETE FROM localizaciones WHERE localiz_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al eliminar localización: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean localizacionExiste(int id) {
    String sql = "SELECT COUNT(*) FROM localizaciones WHERE localiz_id = ?";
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
      System.out.println("Error al validar localización: " + e.getMessage());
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
}
