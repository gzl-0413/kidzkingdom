/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Chloe
 */
package da;

import java.sql.*;
import java.util.*;
import domain.Product;
import domain.Payment;
import domain.Order;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class OrderDA {

    private String host = "jdbc:derby://localhost:1527/kidzKingdom";
    private String user = "admuser";
    private String password = "admin1234@";
    private Connection conn;
    private Statement stmt;
    private PreparedStatement prepareStmt;
    private PreparedStatement prepareStatement;
    private String queryStr;
    private String queryString;

    private ArrayList<Order> orderList;

    public OrderDA() {
        createConnection();
        getAllOrderHistory();
    }

    public ArrayList<Order> getOrderList() {
        return orderList;
    }

    //get all order record
    private void getAllOrderHistory() {
        orderList = new ArrayList<>();
        String queryStr = "SELECT * FROM OrderTable";
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Order order = new Order(
                        rs.getString("ORDERID"),
                        convertToLocalDateTime(rs.getTimestamp("DATE")),
                        rs.getString("ADDRESS"),
                        rs.getString("CITY"),
                        rs.getString("STATE"),
                        rs.getDouble("TOTAL"),
                        rs.getString("STATUS"),
                        rs.getString("USERID"),
                        rs.getString("ORDERSHIP")
                );
                orderList.add(order);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
        } finally {
            shutDown();
        }
    }

    //get order record based on user ID
    public ArrayList<Order> getRecordBasedOnUserID(String userID) {
        String queryStr = "SELECT * FROM OrderTable WHERE USERID = ?";
        orderList = new ArrayList<>();
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, userID);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Order ord = new Order(
                        rs.getString("ORDERID"),
                        convertToLocalDateTime(rs.getTimestamp("DATE")),
                        rs.getString("ADDRESS"),
                        rs.getString("CITY"),
                        rs.getString("STATE"),
                        rs.getDouble("TOTAL"),
                        rs.getString("STATUS"),
                        rs.getString("USERID"),
                        rs.getString("ORDERSHIP")
                );
                orderList.add(ord);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
        } finally {
            shutDown();
        }
        return orderList;
    }

    //get order record based on order ID from payment table and order table
    public Order getRecordBasedOnID(String orderID) {
        String queryStr = "SELECT o.*, p.PAYMENTID, p.PAYTOTAL, p.DATE, p.PAYMETHOD FROM OrderTable o, Payment p WHERE p.ORDERID = o.ORDERID AND o.ORDERID = ?";
        Order orderDetail = null;
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, orderID);
            ResultSet rs = prepareStmt.executeQuery();

            while (rs.next()) {
                // Retrieve payment details from the result set
                Payment payment = new Payment();
                payment.setPaymentID(rs.getString("PAYMENTID"));
                payment.setPayTotal(rs.getDouble("PAYTOTAL"));
                payment.setPayDT(convertToLocalDateTime(rs.getTimestamp("DATE")));
                payment.setPayMethod(rs.getString("PAYMETHOD"));

                orderDetail = new Order(
                        rs.getString("ORDERID"),
                        convertToLocalDateTime(rs.getTimestamp("DATE")),
                        rs.getString("ADDRESS"),
                        rs.getString("CITY"),
                        rs.getString("STATE"),
                        rs.getDouble("TOTAL"),
                        rs.getString("STATUS"),
                        rs.getString("USERID"),
                        rs.getString("ORDERSHIP"),
                        payment
                );

                // Set payment details in the order detail
                orderDetail.setPayment(payment);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
        } finally {
            shutDown();
        }
        return orderDetail;
    }

    //get all the data from order table, order list table, product table
    public ArrayList<Product> getProductInfoBasedOrderID(String orderID) {
        ArrayList<Product> productOrderList = new ArrayList<>();
        String queryStr = "SELECT p.*, ol.QUANTITY, c.PICNAME FROM Product p, OrderList ol, OrderTable o, PIC c WHERE o.ORDERID = ol.ORDERID AND ol.PRODUCTID = p.PRODUCTID AND p.PRODUCTID = c.PRODUCTID AND o.ORDERID = ? AND c.MAIN = true";
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, orderID);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Product productOrder = new Product(rs.getString("PRODUCTID"));
                productOrder.setProductName(rs.getString("NAME"));
                productOrder.setDescribe(rs.getString("DESCRIPTION"));
                productOrder.setPrice(Double.parseDouble(rs.getString("PRICE")));
                productOrder.setStock(Integer.parseInt(rs.getString("STOCK")));
                productOrder.setAgeGroup(Integer.parseInt(rs.getString("AGEGROUP")));
                productOrder.setPicName(rs.getString("PICNAME"));
                productOrder.setQuantity(rs.getInt("QUANTITY"));
                productOrderList.add(productOrder);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        } finally {
            shutDown();
        }
        return productOrderList;
    }

    //get all the data from order table, order list table, product table based on order status
    public ArrayList<Product> getProductOrderStatus(String orderStatus) {
        ArrayList<Product> productOrderList = new ArrayList<>();
        String queryStr = "SELECT p.*, ol.QUANTITY, c.PICNAME, o.ORDERID FROM Product p, OrderList ol, OrderTable o, PIC c WHERE o.ORDERID = ol.ORDERID AND ol.PRODUCTID = p.PRODUCTID AND p.PRODUCTID = c.PRODUCTID AND o.STATUS = ? AND c.MAIN = true";
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, orderStatus);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Product productOrder = new Product(rs.getString("PRODUCTID"));
                productOrder.setOrderID(rs.getString("ORDERID"));
                productOrder.setProductName(rs.getString("NAME"));
                productOrder.setDescribe(rs.getString("DESCRIPTION"));
                productOrder.setPrice(Double.parseDouble(rs.getString("PRICE")));
                productOrder.setStock(Integer.parseInt(rs.getString("STOCK")));
                productOrder.setAgeGroup(Integer.parseInt(rs.getString("AGEGROUP")));
                productOrder.setPicName(rs.getString("PICNAME"));
                productOrder.setQuantity(rs.getInt("QUANTITY"));
                productOrderList.add(productOrder);
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        } finally {
            shutDown();
        }
        return productOrderList;
    }

    //add new order 
    public void addNewOrder(Order order, ArrayList<Product> products) {
        Order orderDomain = new Order();
        String newOrderId = newOrderID();
        order.setOrderID(newOrderId);
        System.out.println("NEW ORDER ID GENERATED > " + newOrderId);
        queryStr = "INSERT INTO OrderTable VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, order.getOrderID());
            prepareStmt.setTimestamp(2, Timestamp.valueOf(order.getOrderDT()));
            prepareStmt.setString(3, order.getShipAddress());
            prepareStmt.setString(4, order.getCity());
            prepareStmt.setString(5, order.getState());
            prepareStmt.setDouble(6, order.getOrderTotal());
            prepareStmt.setString(7, "" + order.getOrderStatus());
            prepareStmt.setString(8, order.getUserOrder());
            prepareStmt.setString(9, order.getShipType());
            prepareStmt.executeUpdate();

            System.out.println("ADD ORDER DONE");

            if (products != null && !products.isEmpty()) {
                System.out.println("Order product list is not empty");
                for (Product prod : products) {

                    System.out.println("Adding order product");
                    queryString = "INSERT INTO OrderList VALUES (?, ?, ?)";

                    try {
                        conn = DriverManager.getConnection(host, user, password);
                        prepareStatement = conn.prepareStatement(queryString);
                        prepareStatement.setString(1, newOrderId);
                        prepareStatement.setString(2, prod.getProductID());
                        prepareStatement.setInt(3, prod.getQuantity());
                        prepareStatement.executeUpdate();
                        System.out.println("ADD ORDER LIST DONE");
                    } catch (Exception ex) {
                        System.out.println(ex.getMessage());
                    }
                }
                System.out.println("GO INTO ADD ORD PROD");
            } else {
                System.out.println("Order product list is empty");
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }

    //update order status
    public void updateOrder(String orderID, String newStatus) {
        queryStr = "UPDATE OrderTable SET STATUS = ? WHERE ORDERID = ?";

        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, newStatus);
            prepareStmt.setString(2, orderID);
            prepareStmt.executeUpdate();
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        } finally {
            shutDown();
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
            } finally {
                conn = null; //Set to null to avoid reuse
            }
        }
    }
    
    //NEW LIZHEN ADD
    //get the last ID from orderTable and set the next orderID
    public String newOrderID() {
        String newOrderID = null;
        try {
            ArrayList<Order> allOrder = getOrderList();
            // Extract the integer part from the last order ID
            if (!allOrder.isEmpty()) {
                //Get the last index -1 because start from 0
                int lastIndex = allOrder.size() - 1;
                String lastID = allOrder.get(lastIndex).getOrderID();
                
                //replace all non integer part and 4 digits(year) to empty string
                int lastNumber = Integer.parseInt(lastID.replaceAll("OR\\d{4}", ""));
                //Increase the integer part
                lastNumber++;
                //Generate the new integer part
                String newNumber = String.format("%05d", lastNumber);
                //Get the current date year
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy");
                String year = now.format(formatter);
                //Construct the new order ID
                newOrderID = "OR" + year + newNumber;
                return newOrderID;
            } else {
                //Return first ID if the order table is empty
                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy");
                String year = now.format(formatter);
                return "OR" + year + "00001";
            }
        } catch (Exception e) {
            // Log or handle the exception
            e.printStackTrace();
            return null;
        }
    }

    //wenling
    //this used for display the top sale in homepage
    //all the product sales quantity
    public Map<String, Integer> totalSales() {
        createConnection();
        String queryStr = "SELECT PRODUCTID, SUM(QUANTITY) AS TOTAL FROM ORDERLIST GROUP BY PRODUCTID ORDER BY PRODUCTID";
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(queryStr);
            Map<String, Integer> salesMap = new HashMap<>();
            while (rs.next()) {
                String productId = rs.getString("PRODUCTID"); // Retrieve as String
                int totalQuantity = rs.getInt("TOTAL");
                salesMap.put(productId, totalQuantity);
            }
            return salesMap;
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
            return null; // Return null in case of exception
        } finally {
            shutDown();
        }
    }

    // Method to retrieve the top 5 products based on quantity
    public Map<String, Integer> top5Products(Map<String, Integer> salesMap) {
        // Create a list of entries from the salesMap
        List<Map.Entry<String, Integer>> list = new LinkedList<>(salesMap.entrySet());

        // Sort the list based on the values (total quantity) in descending order
        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });

        // Create a new map to store the top 5 products
        Map<String, Integer> top5Products = new LinkedHashMap<>();
        int count = 0;
        for (Map.Entry<String, Integer> entry : list) {
            if (count < 5) {
                top5Products.put(entry.getKey(), entry.getValue());
                count++;
            } else {
                break; // Exit loop once we have the top 5 products
            }
        }
        return top5Products;
    }

    private LocalDateTime convertToLocalDateTime(Timestamp timestamp) {
        return timestamp.toLocalDateTime();
    }

}
