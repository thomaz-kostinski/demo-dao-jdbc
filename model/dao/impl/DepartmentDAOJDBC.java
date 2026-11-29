package model.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.dao.DepartmentDAO;
import model.db.DB;
import model.db.DBException;
import model.entities.Department;

public class DepartmentDAOJDBC implements DepartmentDAO {

  private Connection conn;

  public DepartmentDAOJDBC(Connection conn) {
    this.conn = conn;
  }

  @Override
  public void insert(Department dep) {
    PreparedStatement ps = null;

    try {
      ps = conn.prepareStatement("INSERT INTO department (name) VALUES (?)", Statement.RETURN_GENERATED_KEYS);
      ps.setString(1, dep.getName());

      int rowsAffected = ps.executeUpdate();
      if (rowsAffected > 0) {
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
          int id = rs.getInt(1);
          dep.setId(id);
        }
        DB.closeResultSet(rs);
      } else {
        throw new DBException("Unexpected error! No rows affected!");
      }
    } catch (SQLException ex) {
      throw new DBException(ex.getMessage());
    } finally {
      DB.closeStatement(ps);
    }
  };

  @Override
  public void update(Department dep) {
    PreparedStatement ps = null;

    try {
      ps = conn.prepareStatement(
          "UPDATE department " +
              "SET " +
              "name = ? " +
              "WHERE id = ?");
      ps.setString(1, dep.getName());
      ps.setInt(2, dep.getId());

      ps.executeQuery();

    } catch (SQLException ex) {
      throw new DBException(ex.getMessage());
    } finally {
      DB.closeStatement(ps);
    }
  }

  @Override
  public void deleteById(Integer id) {
    PreparedStatement st = null;
    try {
      st = conn.prepareStatement(
          "DELETE FROM department WHERE id = ?");
      st.setInt(1, id);
      st.executeUpdate();
    } catch (SQLException ex) {
      throw new DBException(ex.getMessage());
    } finally {
      DB.closeStatement(st);
    }
  }

  @Override
  public Department findById(Integer id) {
    PreparedStatement st = null;
    ResultSet rs = null;
    Department dep = null;

    try {
      st = conn.prepareStatement(
          "SELECT * FROM department WHERE id = ?");
      st.setInt(1, id);

      rs = st.executeQuery();
      if (rs.next()) {
        dep = new Department(rs.getInt("id"), rs.getString("name"));
      }
      return dep;
    } catch (SQLException ex) {
      throw new DBException(ex.getMessage());
    } finally {
      DB.closeStatement(st);
      DB.closeResultSet(rs);
    }
  }

  @Override
  public List<Department> findAll() {
    PreparedStatement st = null;
    ResultSet rs = null;
    List<Department> list = new ArrayList<>();

    try {
      st = conn.prepareStatement(
          "SELECT * FROM department");

      rs = st.executeQuery();
      while (rs.next()) {
        list.add(new Department(rs.getInt("id"), rs.getString("name")));
      }
      return list;
    } catch (SQLException ex) {
      throw new DBException(ex.getMessage());
    } finally {
      DB.closeStatement(st);
      DB.closeResultSet(rs);
    }
  }
}
