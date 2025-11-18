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
 * @author zyk14
 */

public class CustomerStateReport extends Report implements ReportInterface {

    private static final String PERSISTENCE_UNIT_NAME = "assignmentPU";
    private static EntityManagerFactory emf;
    private EntityManager em;
    private HttpSession session;

    public CustomerStateReport() {
        super();
        createEM();
    }

    public CustomerStateReport(String name, String title, String startDate, String endDate) {
        super(name, title, startDate, endDate);
        createEM();
    }

    public CustomerStateReport(String name, String title, LocalDate starDate, LocalDate endDate) {
        super(name, title, starDate, endDate);
        createEM();
    }
    
    //
    @Override
    public void generateReport(HttpSession session) {
        System.out.println("generate report method");
        List<Object[]> custState = null;
        
        try {
            Query query = em.createNativeQuery("SELECT cs.state, COUNT(cs.userID) "
                    + "FROM custstaff cs "
                    + "WHERE cs.REGISTERDATE BETWEEN ?1 AND ?2 AND cs.position = 'customer' "
                    + "GROUP BY cs.state "
                    + "ORDER BY COUNT(cs.userID) DESC");
            query.setParameter(1, getStartDate());
            query.setParameter(2, getEndDate());
            custState = query.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        session.setAttribute("custState", custState);

        //
        List<Object[]> stateSales = null;
        try {
            Query query = em.createNativeQuery("SELECT ot.state, COUNT(ol.orderID) "
                    + "FROM orderTable ot "
                    + "JOIN orderList ol ON ot.orderID = ol.orderID "
                    + "JOIN payment py ON ot.orderID = py.orderID "
                    + "WHERE py.date BETWEEN ?1 AND ?2 "
                    + "GROUP BY ot.state "
                    + "ORDER BY COUNT(ol.orderID) DESC ");
            query.setParameter(1, getStartDate().atStartOfDay());
            query.setParameter(2, getEndDate().atStartOfDay());
            stateSales = query.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        session.setAttribute("stateSales", stateSales);

        if (custState != null) {
            for (Object[] result : custState) {
                String stateName = (String) result[0];
                Integer quantity = ((Number) result[1]).intValue();
                System.out.println("State: " + stateName
                        + ", Quantity: " + quantity);
            }
        } else {
            System.out.println("Sorry, unable to generate the report");
        }
        
        //
        if (stateSales != null) {
            for (Object[] result : stateSales) {
                String sOrder = (String) result[0];
                Integer sQty = ((Number) result[1]).intValue();
                System.out.println("State: " + sOrder
                        + ", Sales Quantity: " + sQty);
            }
        } else {
            System.out.println("Sorry, unable to generate the report");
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
