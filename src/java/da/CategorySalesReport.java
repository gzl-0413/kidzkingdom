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
import javax.servlet.*;
import javax.servlet.http.*;

/**
 *
 * @author Yuki
 */


public class CategorySalesReport extends Report implements ReportInterface {

    private static final String PERSISTENCE_UNIT_NAME = "assignmentPU";
    private static EntityManagerFactory emf;
    private EntityManager em;
    private HttpSession session;

    public CategorySalesReport() {
        super();
        createEM();
    }

    public CategorySalesReport(String name, String title, String startDate, String endDate) {
        super(name, title, startDate, endDate);
        createEM();
    }

    public CategorySalesReport(String name, String title, LocalDate starDate, LocalDate endDate) {
        super(name, title, starDate, endDate);
        createEM();
    }

    @Override
    public void generateReport(HttpSession session) {
        List<Object[]> ctgSales = null;
        try {
            Query query = em.createNativeQuery("SELECT c.categoryID, c.name, SUM(ol.quantity) "
                    + "FROM orderList ol "
                    + "JOIN ordertable o ON ol.orderID = o.orderID "
                    + "JOIN payment py ON o.orderID = py.orderID "
                    + "JOIN product p ON ol.productID = p.productID "
                    + "JOIN category c ON p.categoryID = c.categoryID "
                    + "WHERE py.date BETWEEN ?1 AND ?2 "
                    + "GROUP BY c.categoryID, c.name "
                    + "ORDER BY SUM(ol.quantity) DESC"); 
            query.setParameter(1, getStartDate().atStartOfDay());
            query.setParameter(2, getEndDate().atStartOfDay());
            ctgSales = query.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        session.setAttribute("ctgSales", ctgSales);
        
        for (Object[] data : ctgSales) {
            String categoryID = (String) data[0];
            String categoryName = (String) data[1];
            Integer totalQuantity = ((Number) data[2]).intValue();
            System.out.println("id: " + categoryID + ", name: " + categoryName + ", qty: " + totalQuantity );
        }

        List<Object[]> ctgProdSales = null;
        Object[] topCtg = (Object[]) ctgSales.get(0);
        String topCtgID = (String) topCtg[0];
        try {
            Query query = em.createNativeQuery("SELECT p.productID, p.name, SUM(ol.quantity) "
                    + "FROM orderList ol "
                    + "JOIN ordertable o ON ol.orderID = o.orderID "
                    + "JOIN payment py ON o.orderID = py.orderID "
                    + "JOIN product p ON ol.productID = p.productID "
                    + "JOIN category c ON p.categoryID = c.categoryID "
                    + "WHERE py.date BETWEEN ?1 AND ?2 "
                    + "AND p.categoryID = ?3 "
                    + "GROUP BY p.productID, p.name "
                    + "ORDER BY SUM(ol.quantity) DESC"); 
            query.setParameter(1, getStartDate().atStartOfDay());
            query.setParameter(2, getEndDate().atStartOfDay());
            query.setParameter(3, topCtgID);
            ctgProdSales = query.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        session.setAttribute("ctgProdSales", ctgProdSales);
    }

    private void createEM() {
        try {
            emf = Persistence.createEntityManagerFactory("assignmentPU");
            em = emf.createEntityManager();
        } catch (Exception ex) {
            System.out.println("error in create em: " + ex.getMessage());
        }
    }

}
