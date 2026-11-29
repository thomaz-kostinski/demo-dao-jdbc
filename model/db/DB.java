package model.db;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DB {

  private static Connection conn = null;

  public static Connection getConnection() {
    if (conn == null) {
      try {
        Properties props = loadProperties();
        String url = props.getProperty("dburl");
        conn = DriverManager.getConnection(url, props);
      } catch (SQLException ex) {
        throw new DBException(ex.getMessage());
      }
    }
    return conn;
  }

  private static Properties loadProperties() {
    try (FileInputStream fs = new FileInputStream("db.properties")) {
      Properties props = new Properties();
      props.load(fs);
      return props;
    } catch (IOException ex) {
      throw new DBException(ex.getMessage());
    }
  }

  public static void closeConnection() {
    if (conn != null) {
      try {
        conn.close();
      } catch (SQLException ex) {
        throw new DBException(ex.getMessage());
      }
    }
  }

  public static void closeStatement(Statement st) {
    try {
      if (st != null) {
        st.close();
      }
    } catch (SQLException ex) {
      throw new DBException(ex.getMessage());
    }
  }

  public static void closeResultSet(ResultSet rs) {
    try {
      if (rs != null) {
        rs.close();
      }
    } catch (SQLException ex) {
      throw new DBException(ex.getMessage());
    }

  }

}
