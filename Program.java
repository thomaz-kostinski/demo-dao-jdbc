import java.util.Date;

import model.entities.Department;
import model.entities.Seller;
import model.dao.DAOFactory;
import model.dao.SellerDAO;

public class Program {
  public static void main(String[] args) {
    SellerDAO sellerDAO = DAOFactory.createSellerDAO();

    System.out.println("=== TEST 1: seller findById ===");
    Seller seller = sellerDAO.findById(3);
    System.out.println(seller);
  }

}
