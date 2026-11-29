import java.util.Date;
import java.util.List;
import java.util.Scanner;

import model.entities.Department;
import model.entities.Seller;
import model.dao.DAOFactory;
import model.dao.DepartmentDAO;
import model.dao.SellerDAO;

public class Program {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    SellerDAO sellerDAO = DAOFactory.createSellerDAO();
    DepartmentDAO departmentDAO = DAOFactory.createDepartmentDAO();

    /*
     * System.out.println("=== TEST 1: seller findById ===");
     * Seller seller = sellerDAO.findById(3);
     * System.out.println(seller);
     */
    System.out.println("=== TEST 1: department findById ===");
    Department department = departmentDAO.findById(1);
    System.out.println(department);

    /*
     * System.out.println("\n=== TEST 2: seller findByDepartment ===");
     * Department department = new Department(2, null);
     * List<Seller> list = sellerDAO.findByDepartment(department);
     * for (Seller obj : list) {
     * System.out.println(obj);
     * }
     * 
     * System.out.println("\n=== TEST 3: seller findAll ===");
     * list = sellerDAO.findAll();
     * for (Seller obj : list) {
     * System.out.println(obj);
     * }
     */
    System.out.println("\n=== TEST 2: department findAll ===");
    List<Department> list = departmentDAO.findAll();
    for (Department obj : list) {
      System.out.println(obj);
    }

    /*
     * System.out.println("\n=== TEST 4: seller insert ===");
     * Seller newSeller = new Seller(null, "Greg", "greg@gmail.com", new Date(),
     * 4000.0, department);
     * sellerDAO.insert(newSeller);
     * System.out.println("Inserted! New id = " + newSeller.getId());
     */
    System.out.println("\n=== TEST 3: department insert ===");
    Department newDeparment = new Department(null, "Teste");
    departmentDAO.insert(newDeparment);
    System.out.println("Inserted! New id = " + newDeparment.getId());

    /*
     * System.out.println("\n=== TEST 5: seller update ===");
     * seller = sellerDAO.findById(1);
     * seller.setName("Martha Waine");
     * sellerDAO.update(seller);
     * System.out.println("Update completed");
     */
    System.out.println("\n=== TEST 4: department update ===");
    department = DepartmentDAO.findById(2);
    department.setName("Electronics and Stuff");
    departmentDAO.update(department);
    System.out.println("Update completed");

    /*
     * System.out.println("\n=== TEST 6: seller delete ===");
     * System.out.print("Enter id for delete test: ");
     * int id = sc.nextInt();
     * sellerDAO.deleteById(id);
     * System.out.println("Delete completed");
     */

    sc.close();

  }

}
