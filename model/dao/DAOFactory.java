package model.dao;

import model.dao.impl.SellerDAOJDBC;
import model.db.DB;

public class DAOFactory {

  public static SellerDAO createSellerDAO() {
    return new SellerDAOJDBC(DB.getConnection());
  }

}
