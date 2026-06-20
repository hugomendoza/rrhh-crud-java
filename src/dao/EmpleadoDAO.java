package dao;

import conexion.ConexionBD;
import modelos.Empleado;
import java.sql.*;
import java.time.LocalDate;

public class EmpleadoDAO {
  public boolean insertarEmpleado(Empleado empleado) {
    String sql = "INSERT INTO empleados (empl_primer_nombre, empl_segundo_nombre, " +
      "empl_email, empl_fecha_nac, empl_sueldo, empl_comision, " +
      "empl_cargo_id, empl_dpto_id, empl_gerente_id) " +
      "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    boolean autoCommit = true;

    try {
      autoCommit = conn.getAutoCommit();
      conn.setAutoCommit(false);

      try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, empleado.getPrimerNombre());
        pstmt.setString(2, empleado.getSegundoNombre());
        pstmt.setString(3, empleado.getEmail());
        pstmt.setDate(4, Date.valueOf(empleado.getFechaNacimiento()));
        pstmt.setDouble(5, empleado.getSueldo());
        pstmt.setInt(6, empleado.getComision());
        pstmt.setInt(7, empleado.getCargoId());
        pstmt.setInt(8, empleado.getDeptoId());

        if (empleado.getGerenteId() > 0) {
          pstmt.setInt(9, empleado.getGerenteId());
        } else {
          pstmt.setNull(9, Types.INTEGER);
        }

        pstmt.executeUpdate();
      }

      conn.commit();
      return true;
    } catch (SQLException e) {
      rollback(conn);
      System.out.println("Error al insertar empleado: " + e.getMessage());
      e.printStackTrace();
      return false;
    } finally {
      restaurarAutoCommit(conn, autoCommit);
      ConexionBD.closeConnection(conn);
    }
  }

  public Empleado obtenerEmpleadoPorId(int id) {
    String sql = "SELECT * FROM empleados WHERE empl_id = ?";
    Connection conn = ConexionBD.gConnection();
    Empleado empleado = null;

    if (conn == null) {
      return null;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          empleado = new Empleado();
          empleado.setId(rs.getInt("empl_id"));
          empleado.setPrimerNombre(rs.getString("empl_primer_nombre"));
          empleado.setSegundoNombre(rs.getString("empl_segundo_nombre"));
          empleado.setEmail(rs.getString("empl_email"));
          empleado.setFechaNacimiento(rs.getDate("empl_fecha_nac").toLocalDate());
          empleado.setSueldo(rs.getDouble("empl_sueldo"));
          empleado.setComision(rs.getInt("empl_comision"));
          empleado.setCargoId(rs.getInt("empl_cargo_id"));
          empleado.setDeptoId(rs.getInt("empl_dpto_id"));

          Integer gerenteId = rs.getInt("empl_gerente_id");

          if (rs.wasNull()) {
            empleado.setGerenteId(0);
          } else {
            empleado.setGerenteId(gerenteId);
          }
        }
      }
    } catch (SQLException e) {
      System.out.println("Error al buscar empleado: " + e.getMessage());
      e.printStackTrace();
    }

    return empleado;
  }

  public boolean actualizarEmpleado(Empleado empleado) {
    String sql = "UPDATE empleados SET empl_primer_nombre = ?, empl_segundo_nombre = ?, " +
      "empl_email = ?, empl_fecha_nac = ?, empl_sueldo = ?, empl_comision = ?, " +
      "empl_cargo_id = ?, empl_dpto_id = ?, empl_gerente_id = ? " +
      "WHERE empl_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    boolean autoCommit = true;

    try {
      autoCommit = conn.getAutoCommit();
      conn.setAutoCommit(false);

      try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, empleado.getPrimerNombre());
        pstmt.setString(2, empleado.getSegundoNombre());
        pstmt.setString(3, empleado.getEmail());
        pstmt.setDate(4, Date.valueOf(empleado.getFechaNacimiento()));
        pstmt.setDouble(5, empleado.getSueldo());
        pstmt.setInt(6, empleado.getComision());
        pstmt.setInt(7, empleado.getCargoId());
        pstmt.setInt(8, empleado.getDeptoId());

        if (empleado.getGerenteId() > 0) {
          pstmt.setInt(9, empleado.getGerenteId());
        } else {
          pstmt.setNull(9, Types.INTEGER);
        }

        pstmt.setInt(10, empleado.getId());
        int filasAfectadas = pstmt.executeUpdate();
      }

      conn.commit();
      return true;
    } catch (SQLException e) {
      rollback(conn);
      System.out.println("Error al actualizar empleado: " + e.getMessage());
      e.printStackTrace();
      return false;
    } finally {
      restaurarAutoCommit(conn, autoCommit);
      ConexionBD.closeConnection(conn);
    }
  }

  public boolean eliminarEmpleado(int id) {
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    boolean autoCommit = true;

    try {
      autoCommit = conn.getAutoCommit();
      conn.setAutoCommit(false);

      Empleado empleado = obtenerEmpleadoDesdeConexion(conn, id);

      if (empleado == null) {
        rollback(conn);
        System.out.println("El empleado no existe.");
        return false;
      }

      String sqlHistorico = "INSERT INTO historico (emphist_fecha_retiro, emphist_cargo_id, emphist_dpto_id) " +
        "VALUES (?, ?, ?)";

      try (PreparedStatement pstmtHistorico = conn.prepareStatement(sqlHistorico)) {
        pstmtHistorico.setDate(1, Date.valueOf(LocalDate.now()));
        pstmtHistorico.setInt(2, empleado.getCargoId());
        pstmtHistorico.setInt(3, empleado.getDeptoId());
        pstmtHistorico.executeUpdate();
      }

      String sqlEliminar = "DELETE FROM empleados WHERE empl_id = ?";
      int filasAfectadas;

      try (PreparedStatement pstmtEliminar = conn.prepareStatement(sqlEliminar)) {
        pstmtEliminar.setInt(1, id);
        filasAfectadas = pstmtEliminar.executeUpdate();
      }

      conn.commit();
      return filasAfectadas > 0;
    } catch (SQLException e) {
      rollback(conn);
      System.out.println("Transacción cancelada: " + e.getMessage());
      e.printStackTrace();
      return false;
    } finally {
      restaurarAutoCommit(conn, autoCommit);
      ConexionBD.closeConnection(conn);
    }
  }

  public boolean cargoExiste(int cargoId) {
    String sql = "SELECT COUNT(*) FROM cargos WHERE cargo_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, cargoId);
      try (ResultSet rs = pstmt.executeQuery()) {
        rs.next();
        return rs.getInt(1) > 0;
      }
    } catch (SQLException e) {
      e.printStackTrace();
      return false;
    }
  }

  public boolean departamentoExiste(int deptoId) {
    String sql = "SELECT COUNT(*) FROM departamentos WHERE dpto_id = ?";
    Connection conn = ConexionBD.gConnection();

    if (conn == null) {
      return false;
    }

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, deptoId);
      try (ResultSet rs = pstmt.executeQuery()) {
        rs.next();
        return rs.getInt(1) > 0;
      }
    } catch (SQLException e) {
      e.printStackTrace();
      return false;
    }
  }

  private Empleado obtenerEmpleadoDesdeConexion(Connection conn, int id) {
    String sql = "SELECT * FROM empleados WHERE empl_id = ?";

    try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
      pstmt.setInt(1, id);
      try (ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
          Empleado empleado = new Empleado();
          empleado.setId(rs.getInt("empl_id"));
          empleado.setPrimerNombre(rs.getString("empl_primer_nombre"));
          empleado.setSegundoNombre(rs.getString("empl_segundo_nombre"));
          empleado.setEmail(rs.getString("empl_email"));
          empleado.setFechaNacimiento(rs.getDate("empl_fecha_nac").toLocalDate());
          empleado.setSueldo(rs.getDouble("empl_sueldo"));
          empleado.setComision(rs.getInt("empl_comision"));
          empleado.setCargoId(rs.getInt("empl_cargo_id"));
          empleado.setDeptoId(rs.getInt("empl_dpto_id"));

          Integer gerenteId = rs.getInt("empl_gerente_id");

          if (rs.wasNull()) {
            empleado.setGerenteId(0);
          } else {
            empleado.setGerenteId(gerenteId);
          }

          return empleado;
        }
      }
    } catch (SQLException e) {
      System.out.println("Error al buscar empleado: " + e.getMessage());
      e.printStackTrace();
    }

    return null;
  }

  private void rollback(Connection conn) {
    try {
      if (conn != null) {
        conn.rollback();
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  private void restaurarAutoCommit(Connection conn, boolean autoCommit) {
    try {
      if (conn != null) {
        conn.setAutoCommit(autoCommit);
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }
}
