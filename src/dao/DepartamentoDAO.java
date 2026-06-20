package dao;

import conexion.ConexionBD;
import modelos.Departamento;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DepartamentoDAO {
  public boolean insertarDepartamento(Departamento departamento) {
    String sql = "INSERT INTO departamentos (dpto_nombre, dpto_localiz_id) VALUES (?, ?)";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, departamento.getNombre());
      pstmt.setInt(2, departamento.getLocalizacionId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al insertar departamento: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public Departamento obtenerDepartamentoPorId(int id) {
    String sql = "SELECT dpto_id, dpto_nombre, dpto_localiz_id FROM departamentos WHERE dpto_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return null;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          Departamento departamento = new Departamento();
          departamento.setId(rs.getInt("dpto_id"));
          departamento.setNombre(rs.getString("dpto_nombre"));
          departamento.setLocalizacionId(rs.getInt("dpto_localiz_id"));
          return departamento;
        }
      }
    } catch (SQLException e) {
      System.out.println("Error al buscar departamento: " + e.getMessage());
      e.printStackTrace();
    }

    return null;
  }

  public List<Departamento> listarDepartamentos() {
    String sql = "SELECT dpto_id, dpto_nombre, dpto_localiz_id FROM departamentos ORDER BY dpto_nombre";
    List<Departamento> departamentos = new ArrayList<>();
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return departamentos;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
      while (rs.next()) {
        Departamento departamento = new Departamento();
        departamento.setId(rs.getInt("dpto_id"));
        departamento.setNombre(rs.getString("dpto_nombre"));
        departamento.setLocalizacionId(rs.getInt("dpto_localiz_id"));
        departamentos.add(departamento);
      }
    } catch (SQLException e) {
      System.out.println("Error al listar departamentos: " + e.getMessage());
      e.printStackTrace();
    }

    return departamentos;
  }

  public boolean actualizarDepartamento(Departamento departamento) {
    String sql = "UPDATE departamentos SET dpto_nombre = ?, dpto_localiz_id = ? WHERE dpto_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setString(1, departamento.getNombre());
      pstmt.setInt(2, departamento.getLocalizacionId());
      pstmt.setInt(3, departamento.getId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al actualizar departamento: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean eliminarDepartamento(int id) {
    String sql = "DELETE FROM departamentos WHERE dpto_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al eliminar departamento: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean departamentoExiste(int id) {
    String sql = "SELECT COUNT(*) FROM departamentos WHERE dpto_id = ?";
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
      System.out.println("Error al validar departamento: " + e.getMessage());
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
}
