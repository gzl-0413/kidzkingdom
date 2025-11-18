/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package da;

import domain.Report;
import domain.ReportInterface;
import java.util.*;
import java.sql.*;
import java.time.*;

import javax.persistence.*;
import javax.annotation.Resource;
import javax.persistence.Query;
import javax.servlet.*;
import javax.servlet.http.*;

/**
 *
 * @author User
 */
@NamedQueries({
    @NamedQuery(name = "getCustomerPurchase", query = "SELECT cs.USERID, cs.USERNAME, SUM(p.PAYTOTAL) AS total_purchase, SUM(ol.QUANTITY) AS quantity "
        + "FROM CUSTSTAFF cs "
        + "INNER JOIN ORDERTABLE ot ON cs.USERID = ot.USERID "
        + "INNER JOIN PAYMENT p ON ot.ORDERID = p.ORDERID "
        + "INNER JOIN ORDERLIST ol ON ot.ORDERID = ol.ORDERID "
        + "WHERE p.DATE BETWEEN ?1 AND ?2 "
        + "GROUP BY cs.USERID, cs.USERNAME "
        + "ORDER BY total_purchase DESC "
        + "FETCH FIRST 10 ROWS ONLY")
})

public class CustomerPurchaseReport extends Report implements ReportInterface {

    private static final String PERSISTENCE_UNIT_NAME = "assignmentPU";
    private static EntityManagerFactory emf;
    private static String host = "jdbc:derby://localhost:1527/kidzKingdom";
    private static String user = "admuser";
    private static String password = "admin1234@";
    private Connection conn;
    private Statement stmt;
    private PreparedStatement prepareStmt;
    private String queryStr;
    private EntityManager em;
    private EntityTransaction transaction = null;
    private HttpSession session;

    public CustomerPurchaseReport() {
        super();
        createConnection();
        createEM();
    }

    public CustomerPurchaseReport(String name, String title, String startDate, String endDate) {
        super(name, title, startDate, endDate);
        createConnection();
        createEM();
    }

    public CustomerPurchaseReport(String name, String title, LocalDate starDate, LocalDate endDate) {
        super(name, title, starDate, endDate);
        createConnection();
        createEM();
    }

    @Override
    public void generateReport(HttpSession session) {
        List<Object[]> custPurList = null;
        try {
            Query query = em.createNativeQuery("SELECT cs.USERID, cs.USERNAME, SUM(p.PAYTOTAL) AS total_purchase, SUM(ol.QUANTITY) AS quantity "
                        + "FROM CUSTSTAFF cs "
                        + "INNER JOIN ORDERTABLE ot ON cs.USERID = ot.USERID "
                        + "INNER JOIN PAYMENT p ON ot.ORDERID = p.ORDERID "
                        + "INNER JOIN ORDERLIST ol ON ot.ORDERID = ol.ORDERID "
                        + "WHERE p.DATE BETWEEN ?1 AND ?2 "
                        + "GROUP BY cs.USERID, cs.USERNAME "
                        + "ORDER BY total_purchase DESC "
                        + "FETCH FIRST 10 ROWS ONLY");
            query.setParameter(1, getStartDate().atStartOfDay());
            query.setParameter(2, getEndDate().atStartOfDay());
            custPurList = query.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        session.setAttribute("custPurList", custPurList);

        if (custPurList != null) {
            for (Object[] result : custPurList) {
                String userID = (String) result[0];
                String username = (String) result[1];
                Double totalPurchase = (Double) result[2];
                Integer quantity = (Integer) result[3];
                System.out.println("User ID: " + userID + ", Username: " + username + ", Quantity: " + quantity + ", Total Purchase: " + totalPurchase + "\n");
            }
        } else {
            System.out.println("No results found for the named query.");
        }
    }


    private void createEM() {
        try {
            emf = Persistence.createEntityManagerFactory("assignmentPU");
            em = emf.createEntityManager();
        } catch (Exception ex) {
            System.out.println("error in create em: " + ex.getMessage());
        }
    }

    private void createConnection() {
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            conn = DriverManager.getConnection(host, user, password);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
}
