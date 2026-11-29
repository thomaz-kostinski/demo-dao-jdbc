package model.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import model.dao.SellerDAO;
import model.db.DB;
import model.db.DBException;
import model.entities.Department;
import model.entities.Seller;

public class SellerDAOJDBC implements SellerDAO {

  private Connection conn;

  public SellerDAOJDBC(Connection conn) {
    this.conn = conn;
  }

  @Override
  public void insert(Seller obj) {
  };

  @Override
  public void update(Seller obj) {
  };

  @Override
  public void deleteById(Integer id) {
  }

  @Override
  public Seller findById(Integer id) {
    PreparedStatement st = null;
    ResultSet rs = null;
    try {
      st = conn.prepareStatement(
          "SELECT seller.*, department.name as depname " +
              "FROM seller INNER JOIN department " +
              "ON seller.departmentid = department.id " +
              "WHERE seller.id = ?");
      st.setInt(1, id);
      rs = st.executeQuery();
      if (rs.next()) {
        Department dep = instantiateDepartment(rs);
        Seller obj = instantiateSeller(rs, dep);
        return obj;
      }
      return null;
    } catch (SQLException e) {
      throw new DBException(e.getMessage());
    } finally {
      DB.closeStatement(st);
      DB.closeResultSet(rs);
    }

  }

  @Override
  public List<Seller> findAll() {
    return null;
  }

  private Department instantiateDepartment(ResultSet rs) throws SQLException {
    Department dep = new Department();
    dep.setId(rs.getInt("departmentid"));
    dep.setName(rs.getString("depname"));
    return dep;
  }

  private Seller instantiateSeller(ResultSet rs, Department dep) throws SQLException {
    Seller obj = new Seller();
    obj.setId(rs.getInt("id"));
    obj.setName(rs.getString("name"));
    obj.setEmail(rs.getString("email"));
    obj.setBaseSalary(rs.getDouble("basesalary"));
    obj.setBirthDate(rs.getDate("birthdate"));
    obj.setDepartment(dep);
    return obj;
  }
}
