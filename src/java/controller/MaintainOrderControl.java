/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Chloe
 */
package controller;

import javax.servlet.annotation.MultipartConfig;
import da.ProductDA;
import da.UserStaffDA;
import da.PaymentDA;
import da.OrderDA;
import domain.Order;
import domain.Cart;
import domain.Payment;
import domain.UserStaff;
import domain.Product;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@MultipartConfig

public class MaintainOrderControl extends HttpServlet {

    private Payment payDet;
    private PaymentDA payDA;
    private ProductDA productDA;
    private Product productDet;
    private OrderDA orderDA;
    private Order orderDet;
    private UserStaffDA userStaffDA;
    private ArrayList<UserStaff> userList;

    public MaintainOrderControl() {
        payDet = new Payment();
        payDA = new PaymentDA();
        productDA = new ProductDA();
        orderDA = new OrderDA();
        orderDet = new Order();
        userStaffDA = new UserStaffDA();
        userList = new ArrayList<>();
        userList = userStaffDA.getUserList();
    }

    public Order getOrderEditRecord(String ordID) {
        return orderDA.getRecordBasedOnID(ordID);
    }

    public ArrayList<Product> getOrderProductRecord(String ordID) {
        return orderDA.getProductInfoBasedOrderID(ordID);
    }

    public Order getPaymentRecord(String ordID) {
        return orderDA.getRecordBasedOnID(ordID);
    }

    private HttpSession getSession(HttpServletRequest request) {
        HttpSession session = request.getSession(true);

        if (session.getAttribute("orderProductSession") == null) {
            session.setAttribute("orderProductSession", new ArrayList<Cart>());
        }
        return session;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        System.out.println("DoPost here action: " + action);

        if (action != null) {
            if (action.equalsIgnoreCase("getAllOrder")) {
                String userCookie = request.getParameter("userCookie");
                getAllStatusOrder(request, response, userCookie);
            } else if (action.equalsIgnoreCase("getOrderStatus")) {
                String userCookie = request.getParameter("userCookie");
                String status = request.getParameter("status");
                getOrderByStatus(request, response, userCookie, status);
            } else if (action.equalsIgnoreCase("getAll")) {
                String userCookie = request.getParameter("userCookie");
                getAllOrder(request, response, userCookie);
            } else if (action.equalsIgnoreCase("updateOrder")) {
                //for staff to update order
                String updateID = request.getParameter("orderStatus");
                String updateStatus = request.getParameter("updateStatus");
                updateOrderRecord(request, response, updateID, updateStatus);
            } else if (action.equalsIgnoreCase("submitOrder")) {
                System.out.println("SUBMIT ORDER GO IN");

                //add what to get real path
                addToOrder(request, response);
            } else if (action.equalsIgnoreCase("filterOrdersByDateAndStatus")) {
                System.out.println("SUBMIT DATE GO IN");
                filterOrdersByDateAndStatus(request, response);
            }
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    //display all order based on user
    public void getAllStatusOrder(HttpServletRequest request, HttpServletResponse response, String userID) throws ServletException, IOException {
        System.out.println("GET USER PURCHASE HISTORY > " + userID);
        HttpSession session = getSession(request);
        session.removeAttribute("orderProductSession");

        ArrayList<Order> orders = orderDA.getRecordBasedOnUserID(userID);
        ArrayList<ArrayList<Object>> orderProductDetails = new ArrayList<>();

        if (userID != null) {
            if (orders != null && !orders.isEmpty()) {
                for (Order order : orders) {
                    System.out.println("ITERATE ORDER > ");
                    ArrayList<Object> details = new ArrayList<>();
                    details.add(order); //Add the order info as array

                    //get payment details for this order
                    Order orderDetails = orderDA.getRecordBasedOnID(order.getOrderID());
                    if (orderDetails != null) {
                        Payment payment = orderDetails.getPayment();
                        details.add(payment);

                        ArrayList<Product> productList = orderDA.getProductInfoBasedOrderID(order.getOrderID());
                        if (productList != null && !productList.isEmpty()) {
                            ArrayList<Object> productDetails = new ArrayList<>();

                            for (Product product : productList) {
                                productDetails.add(product); //Add the product info as array
                            }
                            details.add(productDetails); //Add the product array into the order list
                        } else {
                            System.out.println("No products found for this order.");
                        }
                        orderProductDetails.add(details); //Add the complete order and product details as a single entry in array
                    }
                }
            } else {
                System.out.println("No purchase history found");
            }
        } else {
            System.out.println("User ID not found");
        }
        session.setAttribute("orderProductSession", orderProductDetails);
    }
    //display all order after user clicked 'all' header

    private void getAllOrder(HttpServletRequest request, HttpServletResponse response, String userID) throws ServletException, IOException {
        System.out.println("USER ID > " + userID);
        ArrayList<Order> orders = orderDA.getRecordBasedOnUserID(userID);
        ArrayList<ArrayList<Object>> orderProductDetails = new ArrayList<>();

        if (userID != null) {
            if (orders != null && !orders.isEmpty()) {
                for (Order order : orders) {
                    ArrayList<Object> details = new ArrayList<>();
                    details.add(order); //Add the order info as array

                    //get payment details for this order
                    Order orderDetails = orderDA.getRecordBasedOnID(order.getOrderID());
                    Payment payment = orderDetails.getPayment();
                    details.add(payment);

                    ArrayList<Product> productList = orderDA.getProductInfoBasedOrderID(order.getOrderID());
                    if (productList != null && !productList.isEmpty()) {
                        ArrayList<Object> productDetails = new ArrayList<>();

                        for (Product product : productList) {
                            productDetails.add(product); //Add the product info as array
                        }
                        details.add(productDetails); //Add the product array into the order list
                    } else {
                        System.out.println("No products found for this order.");
                    }
                    orderProductDetails.add(details); //Add the complete order and product details as a single entry in array
                }
            } else {
                System.out.println("No purchase history found");
            }
        } else {
            System.out.println("User ID not found");
        }
        writeHtmlResponse(response, orderProductDetails);
    }

    //display all order based on user + status
    private void getOrderByStatus(HttpServletRequest request, HttpServletResponse response, String userID, String status) throws ServletException, IOException {
        System.out.println("STATUS ORDER IN CONTROL HERE");
        System.out.println(userID);
        System.out.println(status);

        ArrayList<Order> orders = orderDA.getRecordBasedOnUserID(userID);
        ArrayList<ArrayList<Object>> orderProductDetails = new ArrayList<>();

        if (userID != null) {
            if (orders != null && !orders.isEmpty()) {
                for (Order order : orders) {
                    if (order.getOrderStatus().equals(status)) {
                        System.out.println("STATUS MATCH");
                        ArrayList<Object> details = new ArrayList<>();
                        details.add(order); //Add the order info as array

                        //get payment details for this order
                        Order orderDetails = orderDA.getRecordBasedOnID(order.getOrderID()); // Assuming this returns the complete Order with Payment info
                        Payment payment = orderDetails.getPayment();
                        details.add(payment);

                        ArrayList<Product> productList = orderDA.getProductInfoBasedOrderID(order.getOrderID());
                        if (productList != null && !productList.isEmpty()) {
                            ArrayList<Object> productDetails = new ArrayList<>();

                            for (Product product : productList) {
                                productDetails.add(product); //Add the product info as array
                            }
                            details.add(productDetails); //Add the product array into the order list
                        } else {
                            System.out.println("No products found for this order.");
                        }
                        orderProductDetails.add(details); //Add the complete order and product details as a single entry in array
                    }
                }
            } else {
                System.out.println("No purchase history found");
            }
        } else {
            System.out.println("User ID not found");
        }
        writeHtmlResponse(response, orderProductDetails);
    }

    //filter both start date and end date
    private void filterOrdersByDateAndStatus(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userID = request.getParameter("userCookie");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        String status = request.getParameter("status");

        System.out.println("User ID: " + userID);
        System.out.println("Start Date: " + startDateStr);
        System.out.println("End Date: " + endDateStr);
        System.out.println("Status: " + status);

        if (startDateStr != null && !startDateStr.isEmpty() && endDateStr != null && !endDateStr.isEmpty()) {
            //change date to LocalDate Data Type
            LocalDate startLocalDate = LocalDate.parse(startDateStr);
            LocalDate endLocalDate = LocalDate.parse(endDateStr);

            System.out.println("Start Local Date: " + startLocalDate);
            System.out.println("End Local Date: " + endLocalDate);

            ArrayList<Order> orders = orderDA.getRecordBasedOnUserID(userID);
            ArrayList<ArrayList<Object>> orderProductDetails = new ArrayList<>();

            if (userID != null && orders != null) {
                for (Order order : orders) {
                    LocalDateTime orderTime = order.getOrderDT();
                    LocalDate orderDate = orderTime.toLocalDate();
                    System.out.println("Order Date > " + orderDate);

                    if ((("allOrder".equals(status) || order.getOrderStatus().equals(status))
                            && (startLocalDate != null && endLocalDate != null && !startLocalDate.isAfter(endLocalDate))
                            && ((orderDate.isEqual(startLocalDate) || orderDate.isAfter(startLocalDate)) && (orderDate.isEqual(endLocalDate) || orderDate.isBefore(endLocalDate))))) {
                        System.out.println("ITERATE MATCH DATE ORDER > ");
                        ArrayList<Object> details = new ArrayList<>();
                        details.add(order); //Add the order info as array

                        //get payment details for this order
                        Order orderDetails = orderDA.getRecordBasedOnID(order.getOrderID());
                        if (orderDetails != null) {
                            Payment payment = orderDetails.getPayment();
                            details.add(payment);

                            ArrayList<Product> productList = orderDA.getProductInfoBasedOrderID(order.getOrderID());
                            if (productList != null && !productList.isEmpty()) {
                                ArrayList<Object> productDetails = new ArrayList<>();

                                for (Product product : productList) {
                                    productDetails.add(product); //Add the product info as array
                                }
                                details.add(productDetails); //Add the product array into the order list
                            } else {
                                System.out.println("No products found for this order.");
                            }
                        }
                        orderProductDetails.add(details);
                    }
                }
            } else {
                System.out.println("No purchase history found or User ID not found");
            }

            HttpSession session = request.getSession();
            session.setAttribute("orderProductSession", orderProductDetails);
            response.setStatus(HttpServletResponse.SC_OK);
            System.out.println("ORDER LIST SIZE: " + orderProductDetails.size());
            for (ArrayList<Object> details : orderProductDetails) {
                Order order = (Order) details.get(0);
                Payment payment = (Payment) details.get(1);
                ArrayList<Product> products = (ArrayList<Product>) details.get(2);

                // Print Order Details
                System.out.println("Order ID: " + order.getOrderID());
                // Print Payment Details
                System.out.println("Payment ID: " + payment.getPaymentID());
                // Print Product Details
                for (Product product : products) {
                    System.out.println("Product ID: " + product.getProductID());
                }
            }
            writeHtmlResponse(response, orderProductDetails);
        } else {
            // Handle the case where dates are not selected
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    private void writeHtmlResponse(HttpServletResponse response, ArrayList<ArrayList<Object>> orderProductDetails) throws ServletException, IOException {
        System.out.println("GOING INTO WRITE ");
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        if (orderProductDetails.isEmpty()) {
            out.print("<tr><td colspan='7' style='text-align: center;'>NO ITEMS IN THE PURCHASE HISTORY</td></tr>");
        } else {
            StringBuilder sb = new StringBuilder();
            Set<String> processedOrderIDs = new HashSet<>();

            for (ArrayList<Object> details : orderProductDetails) {
                Order order = (Order) details.get(0);
                Payment orderPayment = (Payment) details.get(1);
                ArrayList<Product> products = (ArrayList<Product>) details.get(2);

                if (!processedOrderIDs.contains(order.getOrderID())) {
                    processedOrderIDs.add(order.getOrderID());
                    sb.append("<tr style='border-top: 4px solid rgba(0,0,0,.125); border-bottom: 4px solid rgba(0,0,0,.125)'>");
                    sb.append("<th scope='col' colspan='2' style='text-align: left;'>Payment ID : ").append(orderPayment.getPaymentID()).append("</th>");
                    sb.append("<th scope='col' colspan='2' style='width: 250px;'>Date: ");
                    if (orderPayment.getPayDT() != null) {
                        sb.append(orderPayment.getFormattedPayDT());
                    } else {
                        sb.append("N/A"); // Display "N/A" if orderDT is not available
                    }
                    sb.append("</th>");
                    sb.append("<th scope='col' style='width: 200px;'>Status : ").append(order.getOrderStatus()).append("</th>");
                    sb.append("</tr>");

                    sb.append("<tr style='border-top: 4px solid rgba(0,0,0,.125)'>");
                    sb.append("<th colspan='2'>Product Info</th>");
                    sb.append("<th>Price</th>");
                    sb.append("<th>Quantity</th>");
                    sb.append("</tr>");

                    for (Product product : products) {
                        sb.append("<tr>");
                        sb.append("<td><img src='../image/").append(product.getPicName()).append("' alt='Image of ").append(product.getProductName()).append("' class='img-sm' height='250' weight='250'/></td>");
                        sb.append("<td style='text-align:left;'>").append(product.getProductName()).append("</td>");
                        sb.append("<td>RM ").append(String.format("%.2f", product.getPrice())).append("</td>");
                        sb.append("<td>").append(product.getQuantity()).append("</td>");
                        sb.append("<td style='width: 50px; text-align: center;'>");
                        if(order.getOrderStatus().equals("Completed")){
                        sb.append("<div style='margin: auto; display: flex; justify-content: center; align-items: center;'>");
                        sb.append("<button data-product-id='").append(product.getProductID()).append("' data-order-id='").append(order.getOrderID()).append("' type='button' name='ratingBtn' id='ratingBtn' class='btn-outline-dark-2 btn-block mb-3' style='width: 130px; height: 30px; border-radius: 10px; border: #c96 1px solid; background-color: transparent; color: #c96; cursor: pointer;' onmouseover=\"this.style.backgroundColor = '#c96'; this.style.color = 'white';\" onmouseout=\"this.style.backgroundColor = 'transparent'; this.style.color = '#c96';\">Rate</button>");
                        sb.append("</div></td>");
                        }
                        sb.append("</tr>");
                    }

                    sb.append("<tr style='border-bottom: 3px solid rgba(0,0,0,.125); border-top: 3px solid rgba(0,0,0,.125);'>");
                    sb.append("<td>");
                    sb.append("<div style='margin: 5px 25px 0 0; display: flex; justify-content: right; align-items: center;'>");
                    sb.append("<button data-pay-date='").append(orderPayment.getFormattedPayDT()).append("' type='button' name='cancelBtn' id='cancelBtn' class='btn-outline-dark-2 btn-block mb-3' style='width: 130px; height: 30px; border-radius: 10px; border: #c96 1px solid; background-color: transparent; color: #c96; cursor: pointer;' onmouseover=\"this.style.backgroundColor = '#c96'; this.style.color = 'white';\" onmouseout=\"this.style.backgroundColor = 'transparent'; this.style.color = '#c96';\">Cancel Order</button>");
                    sb.append("</div></td>");
                    sb.append("<th style='text-align: right;'>Total Price</th>");
                    sb.append("<td>RM ").append(String.format("%.2f", orderPayment.getPayTotal())).append("</td>");
                    sb.append("<td colspan='2'>");
                    sb.append("<div style='margin: 5px 25px 0 0; display: flex; justify-content: right; align-items: center;'>");
                    sb.append("<button data-order-id='").append(order.getOrderID()).append("' type='button' name='receiptBtn' id='receiptBtn' class='btn-outline-dark-2 btn-block mb-3' style='width: 130px; height: 30px; border-radius: 10px; border: #c96 1px solid; background-color: transparent; color: #c96; cursor: pointer;' onmouseover=\"this.style.backgroundColor = '#c96'; this.style.color = 'white';\" onmouseout=\"this.style.backgroundColor = 'transparent'; this.style.color = '#c96';\">View Receipt</button>");
                    sb.append("</div></td>");
                    sb.append("</tr>");
                    sb.append("<tr style='height: 20px; border: white solid 3px;'></tr>");
                }
            }
            out.print(sb.toString());
        }
    }

    public ArrayList<Order> getAllRecord() {
        return orderDA.getOrderList();
    }

    public void updateOrderRecord(HttpServletRequest request, HttpServletResponse response, String updateID, String updateStatus) throws IOException {
        System.out.println("UPDATE > " + updateID + " AND " + updateStatus);
        orderDA.updateOrder(updateID, updateStatus);
        response.setContentType("application/json");
        try (PrintWriter out = response.getWriter()) {
            out.println("{ \"success\": true }");
        }
    }

    //add new order to database
    public void addToOrder(HttpServletRequest request, HttpServletResponse response) throws IOException {
        System.out.println("ADD TO ORDER IN CONTROL HERE");
        try {
            // Retrieve billing information
            String billUserID = request.getParameter("billUserID");
            String billName = request.getParameter("billName");
            String billDate = request.getParameter("billDate");
            String billPhone = request.getParameter("billPhone");
            String billEmail = request.getParameter("billEmail");
            String billAddress = request.getParameter("billAddress");
            String billCity = request.getParameter("billCity");
            String billState = request.getParameter("billState");
            String billMethod = request.getParameter("billMethod");
            String billSubtotal = request.getParameter("billSubtotal");
            String billDiscount = request.getParameter("billDiscount");
            String[] billProdDisc = request.getParameterValues("billProdDisc[]");
            String billShip = request.getParameter("billShip");
            String billShipType = request.getParameter("billShipType");
            String billGrandtotal = request.getParameter("billGrandtotal");
            String[] productPic = request.getParameterValues("productPic[]");
            String[] productIds = request.getParameterValues("productIds[]");
            String[] qty = request.getParameterValues("qty[]");

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime billDateTime = LocalDateTime.parse(billDate, formatter);

            ArrayList<Product> products = new ArrayList<>();
            for (int i = 0; i < productIds.length; i++) {
                Product product = new Product(productIds[i]);
                if (qty[i] != null && !qty[i].isEmpty()) {
                    try {
                        int quantity = Integer.parseInt(qty[i]);
                        product.setQuantity(quantity);
                    } catch (NumberFormatException e) {
                        // Handle the case where qty[i] cannot be parsed into an integer
                        System.out.println("Invalid quantity format for product " + productIds[i]);
                    }
                } else {
                    // Handle the case where qty[i] is null or empty
                    System.out.println("Quantity parameter is null or empty for product " + productIds[i]);
                }
                products.add(product);
            }

            System.out.println("Products List Products:");
            for (Product product : products) {
                System.out.println("Product ID: " + product.getProductID());
                System.out.println("Quantity: " + product.getQuantity());
                // Add more details if needed
                System.out.println("-----------------------");
            }

            //Set the data to add in database
            Order orderDetails = new Order();
            orderDetails.setOrderDT(billDateTime);
            orderDetails.setShipAddress(billAddress);
            orderDetails.setCity(billCity);
            orderDetails.setState(billState);
            orderDetails.setOrderTotal(Double.parseDouble(billSubtotal));
            orderDetails.setOrderStatus("Shipping");
            orderDetails.setUserOrder(billUserID);
            orderDetails.setShipType(billShipType);

            Payment payDetails = new Payment();
            if (orderDA != null) {
                orderDA.addNewOrder(orderDetails, products);
                String orderID = orderDetails.getOrderID();
                System.out.println("ORDER DETAILS ID > " + orderID);
                payDetails.setPayDT(billDateTime);
                payDetails.setPayMethod(billMethod);
                payDetails.setPayTotal(Double.parseDouble(billGrandtotal));
                payDetails.setOrderValue(orderID);
                payDA.addNewPayment(payDetails);

                for (Product product : products) {
                    String productID = product.getProductID();
                    int purchasedQuantity = product.getQuantity();
                    int currentStock = productDA.getProductStock(productID);
                    System.out.println("CURRENT STOCK >" + currentStock);
                    int updatedStock = currentStock - purchasedQuantity;
                    productDA.setProductStock(productID, updatedStock);
                    System.out.println("UPDATED STOCK >" + updatedStock);
                }
            } else {
                throw new ServletException("OrderDAO is not initialized.");
            }

            // Store billing information in a Map
            Map<String, Object> paymentInfo = new HashMap<>();
            paymentInfo.put("billUserID", billUserID);
            paymentInfo.put("billOrderID", orderDetails.getOrderID());
            paymentInfo.put("productPic", productPic);
            paymentInfo.put("billPayID", payDetails.getPaymentID());
            paymentInfo.put("billOrderDT", billDate);
            paymentInfo.put("billName", billName);
            paymentInfo.put("billPhone", billPhone);
            paymentInfo.put("billEmail", billEmail);
            paymentInfo.put("billAddress", billAddress);
            paymentInfo.put("billCity", billCity);
            paymentInfo.put("billState", billState);
            paymentInfo.put("billMethod", billMethod);
            paymentInfo.put("billSubtotal", billSubtotal);
            paymentInfo.put("billProdDisc", billProdDisc);
            paymentInfo.put("billDiscount", billDiscount);
            paymentInfo.put("billShip", billShip);
            paymentInfo.put("billShipType", billShipType);
            paymentInfo.put("billGrandtotal", billGrandtotal);
            paymentInfo.put("billProduct", productIds);
            paymentInfo.put("qty", qty);

            //Store paymentInfo inside a session
            HttpSession session = request.getSession();
            session.setAttribute("paymentSession", paymentInfo);

            //Print the items set in the session
            System.out.println("Items in paymentSession:");
            paymentInfo.forEach((key, value) -> System.out.println(key + ": " + value));

            System.out.println("Billing Details");
            System.out.println("Billing User ID: " + billUserID);
            System.out.println("Billing Order ID: " + orderDetails.getOrderID());
            System.out.println("Billing Payment ID: " + payDetails.getPaymentID());

            response.setContentType("text/plain");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write("Order added successfully.");
        } catch (Exception e) {
            // Print the error message if an exception occurs
            System.out.println("Error adding order:");
            e.printStackTrace();
            response.setContentType("text/plain");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write("Failed to add order: " + e.getMessage());
        }
    }

    //wenling
    public Map<String, Integer> top5(Map<String, Integer> salesMap) {
        orderDA = new OrderDA();

        Map<String, Integer> top5Products = orderDA.top5Products(salesMap);
        
        return top5Products;
    }
    
    //wenling
    public Map<String, Integer> product() {
        orderDA = new OrderDA();

        // Call totalSales to get all sales data
        Map<String, Integer> salesMap = orderDA.totalSales();
        
        return salesMap;
    }
}
