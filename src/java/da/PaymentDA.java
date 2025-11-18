/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Chloe
 */
package da;

import java.time.LocalDateTime;
import domain.Payment;
import domain.Order;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class PaymentDA {

    private String host = "jdbc:derby://localhost:1527/kidzKingdom";
    private String user = "admuser";
    private String password = "admin1234@";
    private Connection conn;
    private PreparedStatement prepareStmt;
    private String queryStr;

    private ArrayList<Payment> payList;

    public PaymentDA() {
        createConnection();
        getPayOrderList();
    }

    public ArrayList<Payment> getPayList() {
        return payList;
    }

    //get all payment record in ascending order
    public ArrayList<Payment> getAllPayment() {
        ArrayList<Payment> payAllList = new ArrayList<>();
        String queryStr = "SELECT * FROM Payment ORDER BY PAYMENTID ASC";
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Payment payment = new Payment(
                        rs.getString("PAYMENTID"),
                        convertToLocalDateTime(rs.getTimestamp("DATE")),
                        rs.getString("PAYMETHOD"),
                        rs.getDouble("PAYTOTAL"),
                        new Order(rs.getString("ORDERID"))
                );
                payAllList.add(payment);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
        } finally {
            shutDown();
        }
        return payAllList;
    }

    //get payment record based on payment method
    public ArrayList<Payment> getRecordBasedOnMethod(String payMethod) {
        ArrayList<Payment> payDetailList = new ArrayList<>();
        String queryStr = "SELECT p.*, u.USERID FROM Payment p, CustStaff u, OrderTable o WHERE o.ORDERID = p.ORDERID AND o.USERID = u.USERID AND p.PAYMETHOD = ?";

        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, payMethod);
            ResultSet rs = prepareStmt.executeQuery();

            while (rs.next()) {
                Payment payDetail = new Payment();
                payDetail.setPaymentID(rs.getString("PAYMENTID"));
                payDetail.setPayDT(convertToLocalDateTime(rs.getTimestamp("DATE")));
                payDetail.setPayMethod(rs.getString("PAYMETHOD"));
                payDetail.setPayTotal(rs.getDouble("PAYTOTAL"));
                payDetail.setOrderValue(rs.getString("ORDERID"));
                payDetail.setUserValue(rs.getString("USERID"));
                payDetailList.add(payDetail);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
        }
        return payDetailList;
    }

    //get payment record based on orderID
    public ArrayList<Payment> getRecordBasedOnID(String orderID) {
        ArrayList<Payment> payDetailList = new ArrayList<>();
        String queryStr = "SELECT p.* FROM Payment p, OrderTable o WHERE o.ORDERID = p.ORDERID AND o.ORDERID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, orderID);
            ResultSet rs = prepareStmt.executeQuery();

            while (rs.next()) {
                Payment payDetail = new Payment();
                payDetail.setPaymentID(rs.getString("PAYMENTID"));
                payDetail.setPayDT(convertToLocalDateTime(rs.getTimestamp("DATE")));
                payDetail.setPayMethod(rs.getString("PAYMETHOD"));
                payDetail.setPayTotal(rs.getDouble("PAYTOTAL"));
                payDetail.setOrderValue(rs.getString("ORDERID"));
                payDetail.setUserValue(rs.getString("USERID"));
                payDetailList.add(payDetail);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
        }
        return payDetailList;
    }

    //get all the data from payment table, order table, user table 
    public void getPayOrderList() {
        payList = new ArrayList<>();
        String queryStr = "SELECT p.*, o.USERID, o.ORDERID FROM Payment p, CustStaff u, OrderTable o WHERE o.ORDERID = p.ORDERID AND o.USERID = u.USERID";
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Payment paymentOrder = new Payment();
                paymentOrder.setPaymentID(rs.getString("PAYMENTID"));
                paymentOrder.setPayDT(convertToLocalDateTime(rs.getTimestamp("DATE")));
                paymentOrder.setPayMethod(rs.getString("PAYMETHOD"));
                paymentOrder.setPayTotal(rs.getDouble("PAYTOTAL"));
                paymentOrder.setOrderValue(rs.getString("ORDERID"));
                paymentOrder.setUserValue(rs.getString("USERID"));
                payList.add(paymentOrder);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

    }

    //add new payment 
    public void addNewPayment(Payment payment) {
        Payment payDomain = new Payment();
        String newPaymentId = newPaymentID();
        payment.setPaymentID(newPaymentId);
        System.out.println("NEW PAYMENT ID GENERATED > " + newPaymentId);
        queryStr = "INSERT INTO Payment VALUES (?, ?, ?, ?, ?)";

        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, payment.getPaymentID());
            prepareStmt.setTimestamp(2, Timestamp.valueOf(payment.getPayDT()));
            prepareStmt.setString(3, payment.getPayMethod());
            prepareStmt.setDouble(4, payment.getPayTotal());
            prepareStmt.setString(5, payment.getOrderValue());
            prepareStmt.executeUpdate();
            System.out.println("PAYMENT ADDED SUCCESSFULLY");
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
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

    private void shutDown() {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    //NEW ADD LIZHEN
    //get the last ID from orderTable and set the next orderID
    public String newPaymentID() {
        try {
            ArrayList<Payment> allPayment = getAllPayment();
            // Extract the integer part from the last payment ID
            if (!allPayment.isEmpty()) {
                //Get the last index -1 because start from 0
                int lastIndex = allPayment.size() - 1;
                String lastID = allPayment.get(lastIndex).getPaymentID();
                //replace all non integer part and 4 digits(year) to empty string
                int lastNumber = Integer.parseInt(lastID.replaceAll("PY\\d{4}", ""));
                //Increase the integer part
                lastNumber++;
                //Generate the new integer part
                String newNumber = String.format("%05d", lastNumber);
                //Get the current date year
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy");
                String year = now.format(formatter);
                //Construct the new payment ID
                String newPaymentID = "PY" + year + newNumber;
                return newPaymentID;
            } else {
                //Return first ID if the payment table is empty
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy");
                String year = now.format(formatter);
                return "PY" + year + "00001";
            }
        } catch (Exception e) {
            // Log or handle the exception
            e.printStackTrace();
            return null;
        }
    }

    private LocalDateTime convertToLocalDateTime(Timestamp timestamp) {
        return timestamp.toLocalDateTime();
    }

}
