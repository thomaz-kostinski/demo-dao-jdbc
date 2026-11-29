package model.dao;

import model.dao.impl.SellerDAOJDBC;
import model.dao.impl.DepartmentDAOJDBC;
import model.db.DB;

public class DAOFactory {

  public static SellerDAO createSellerDAO() {
    return new SellerDAOJDBC(DB.getConnection());
  }

  public static DepartmentDAO createDepartmentDAO() {
    return new DepartmentDAOJDBC(DB.getConnection());
  }

}
