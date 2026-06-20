package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
  private static final String URL = "jdbc:mysql://localhost:3306/rrhh";
  private static final String USER = "root";
  private static final String PASSWORD = "root";

  public static Connection gConnection () {
    try {
      Class.forName("com.mysql.cj.jdbc.Driver");
      return DriverManager.getConnection(URL, USER, PASSWORD);
    } catch (ClassNotFoundException e) {
      System.out.println("Error: Driver JDBC no encontrado");
      e.printStackTrace();
    } catch (SQLException e) {
      System.out.println("Error: No se pudo conectar a la BD");
      e.printStackTrace();
    }
    return null;
  }

  public static void closeConnection(Connection conn) {
    if(conn != null) {
      try {
        conn.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }
  }
}

