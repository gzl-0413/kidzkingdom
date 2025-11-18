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
 * @author Chloe
 */

public class SalesProductReport extends Report implements ReportInterface {

    private static final String PERSISTENCE_UNIT_NAME = "assignmentPU";
    private static EntityManagerFactory emf;
    private EntityManager em;
    private HttpSession session;

    public SalesProductReport() {
        super();
        createEM();
    }

    public SalesProductReport(String name, String title, String startDate, String endDate) {
        super(name, title, startDate, endDate);
        createEM();
    }

    public SalesProductReport(String name, String title, LocalDate starDate, LocalDate endDate) {
        super(name, title, starDate, endDate);
        createEM();
    }

    @Override
    public void generateReport(HttpSession session) {
        List<Object[]> prodSales = null;
        try {
            //Get Product Sales
            Query query = em.createNativeQuery("SELECT p.PRODUCTID, p.NAME, SUM(ol.QUANTITY) AS TOTAL_QUANTITY, SUM(p.PRICE * ol.quantity) AS REVENUE "
            + "FROM ORDERLIST ol "
            + "JOIN PRODUCT p ON ol.PRODUCTID = p.PRODUCTID "
            + "JOIN ORDERTABLE o ON ol.ORDERID = o.ORDERID "
            + "JOIN PAYMENT py ON o.ORDERID = py.ORDERID "
            + "WHERE py.DATE BETWEEN ?1 AND ?2 "
            + "GROUP BY p.PRODUCTID, p.NAME "
            + "ORDER BY SUM(ol.quantity) DESC, SUM(p.PRICE * ol.quantity) DESC "
            + "FETCH FIRST 10 ROWS ONLY");
            query.setParameter(1, getStartDate().atStartOfDay());
            query.setParameter(2, getEndDate().atStartOfDay());
            prodSales = query.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        session.setAttribute("prodSales", prodSales);

        if (prodSales != null) {
            for (Object[] result : prodSales) {
                String productID = (String) result[0];
                String productName = (String) result[1];
                Integer totalQuantity = ((Number) result[2]).intValue();
                Double revenue = (Double) result[3];
                System.out.println("Product ID: " + productID
                        + ", Product Name: " + productName
                        + ", Total Product Quantity Sold: " + totalQuantity
                        + ", Revenue: " + revenue);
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
}
