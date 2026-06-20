package dao;

import conexion.ConexionBD;
import modelos.Historico;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HistoricoDAO {
  public boolean insertarHistorico(Historico historico) {
    String sql = "INSERT INTO historico (emphist_fecha_retiro, emphist_cargo_id, emphist_dpto_id) VALUES (?, ?, ?)";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setDate(1, Date.valueOf(historico.getFechaRetiro()));
      pstmt.setInt(2, historico.getCargoId());
      pstmt.setInt(3, historico.getDepartamentoId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al insertar histórico: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public Historico obtenerHistoricoPorId(int id) {
    String sql = "SELECT emphist_id, emphist_fecha_retiro, emphist_cargo_id, emphist_dpto_id FROM historico WHERE emphist_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return null;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          Historico historico = new Historico();
          historico.setId(rs.getInt("emphist_id"));
          historico.setFechaRetiro(rs.getDate("emphist_fecha_retiro").toLocalDate());
          historico.setCargoId(rs.getInt("emphist_cargo_id"));
          historico.setDepartamentoId(rs.getInt("emphist_dpto_id"));
          return historico;
        }
      }
    } catch (SQLException e) {
      System.out.println("Error al buscar histórico: " + e.getMessage());
      e.printStackTrace();
    }

    return null;
  }

  public List<Historico> listarHistorico() {
    String sql = "SELECT emphist_id, emphist_fecha_retiro, emphist_cargo_id, emphist_dpto_id FROM historico ORDER BY emphist_fecha_retiro DESC";
    List<Historico> historicos = new ArrayList<>();
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return historicos;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
      while (rs.next()) {
        Historico historico = new Historico();
        historico.setId(rs.getInt("emphist_id"));
        historico.setFechaRetiro(rs.getDate("emphist_fecha_retiro").toLocalDate());
        historico.setCargoId(rs.getInt("emphist_cargo_id"));
        historico.setDepartamentoId(rs.getInt("emphist_dpto_id"));
        historicos.add(historico);
      }
    } catch (SQLException e) {
      System.out.println("Error al listar históricos: " + e.getMessage());
      e.printStackTrace();
    }

    return historicos;
  }

  public boolean actualizarHistorico(Historico historico) {
    String sql = "UPDATE historico SET emphist_fecha_retiro = ?, emphist_cargo_id = ?, emphist_dpto_id = ? WHERE emphist_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setDate(1, Date.valueOf(historico.getFechaRetiro()));
      pstmt.setInt(2, historico.getCargoId());
      pstmt.setInt(3, historico.getDepartamentoId());
      pstmt.setInt(4, historico.getId());
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al actualizar histórico: " + e.getMessage());
      e.printStackTrace();
      return false;
    }
  }

  public boolean eliminarHistorico(int id) {
    String sql = "DELETE FROM historico WHERE emphist_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      return pstmt.executeUpdate() > 0;
    } catch (SQLException e) {
      System.out.println("Error al eliminar histórico: " + e.getMessage());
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
}
