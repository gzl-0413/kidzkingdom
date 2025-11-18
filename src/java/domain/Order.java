package domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import da.OrderDA;
import java.util.ArrayList;

public class Order {

    private String orderID;
    private LocalDateTime orderDT;
    private String shipAddress;
    private String city;
    private String state;
    private double orderTotal;
    private String orderStatus;
    private String userOrder;
    private String shipType;
    private Payment paymentDet;
    private ArrayList<Product> ordProdList;

    public Order() {
    }

    //wenling
    public Order(String orderID) {
        this.orderID = orderID;
    }

    public Order(String orderID, LocalDateTime orderDT, String shipAddress, String city, String state, double orderTotal, String orderStatus, String userOrder, String shipType, Payment paymentDet) {
        this.orderID = orderID;
        this.orderDT = orderDT;
        this.shipAddress = shipAddress;
        this.city = city;
        this.state = state;
        this.orderTotal = orderTotal;
        this.orderStatus = orderStatus;
        this.userOrder = userOrder;
        this.shipType = shipType;
        this.paymentDet = paymentDet;
    }

    public Order(String orderID, LocalDateTime orderDT, String shipAddress, String city, String state, double orderTotal, String orderStatus, String userOrder, String shipType) {
        this.orderID = orderID;
        this.orderDT = orderDT;
        this.shipAddress = shipAddress;
        this.city = city;
        this.state = state;
        this.orderTotal = orderTotal;
        this.orderStatus = orderStatus;
        this.userOrder = userOrder;
        this.shipType = shipType;
    }

    //add new Order
    public Order(LocalDateTime orderDT, String shipAddress, String city, String state, double orderTotal, String orderStatus, String userOrder, String shipType, ArrayList<Product> ordProdList) {
        this.orderDT = orderDT;
        this.shipAddress = shipAddress;
        this.city = city;
        this.state = state;
        this.orderTotal = orderTotal;
        this.orderStatus = orderStatus;
        this.userOrder = userOrder;
        this.shipType = shipType;
        this.ordProdList = ordProdList;
    }

    public String getFormattedOrderDT() {
        LocalDateTime dateTime = orderDT;
        return dateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    public String getOrderID() {
        return orderID;
    }

    public LocalDateTime getOrderDT() {
        return orderDT;
    }

    public String getShipAddress() {
        return shipAddress;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public double getOrderTotal() {
        return orderTotal;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public String getShipType() {
        return shipType;
    }

    public String getUserOrder() {
        //use to get user ID
        return userOrder;
    }

    public ArrayList<Product> getOrdProdList() {
        return this.ordProdList;
    }

    public Payment getPayment() {
        return paymentDet;
    }

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public void setOrderDT(LocalDateTime orderDT) {
        this.orderDT = orderDT;
    }

    public void setShipAddress(String shipAddress) {
        this.shipAddress = shipAddress;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setOrderTotal(double orderTotal) {
        this.orderTotal = orderTotal;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public void setShipType(String shipType) {
        this.shipType = shipType;
    }

    public void setUserOrder(String userOrder) {
        //set user ID
        this.userOrder = userOrder;
    }

    public void setOrdProdList(ArrayList<Product> ordProdList) {
        this.ordProdList = ordProdList;
    }

    public void setPayment(Payment paymentDet) {
        this.paymentDet = paymentDet;
    }

    @Override
    public String toString() {
        return orderID + orderDT + shipAddress + city + state + orderTotal
                + orderStatus + userOrder + paymentDet;
    }

    String format(DateTimeFormatter ofPattern) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
