package domain;

import da.PaymentDA;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Payment {

    private Order orderID;
    private String orderValue;
    private UserStaff userID;
    private String userValue;
    private String paymentID;
    private LocalDateTime payDT;
    private String payMethod;
    private double payTotal;

    public Payment() {

    }

    //get all payment
    public Payment(String paymentID, LocalDateTime payDT, String payMethod, double payTotal, Order orderID) {
        this.paymentID = paymentID;
        this.payDT = payDT;
        this.payMethod = payMethod;
        this.payTotal = payTotal;
        this.orderID = orderID;
    }

    //add new payment
    public Payment(LocalDateTime payDT, String payMethod, double payTotal, Order orderID) {
        this.payDT = payDT;
        this.payMethod = payMethod;
        this.payTotal = payTotal;
        this.orderID = orderID;
    }
    
    public Order getOrderID() {
        return orderID;
    }

    public String getOrderValue() {
        return orderValue;
    }

    public UserStaff getUserID() {
        return userID;
    }

    public String getUserValue() {
        return userValue;
    }

    public String getPaymentID() {
        return paymentID;
    }

    public LocalDateTime getPayDT() {
        return payDT;
    }

    public String getFormattedPayDT() {
        LocalDateTime dateTime = payDT;
        return dateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    }

    public String getPayMethod() {
        return payMethod;
    }

    public double getPayTotal() {
        return payTotal;
    }

    public void setOrderID(Order orderID) {
        this.orderID = orderID;
    }
    
    public void setOrderValue(String orderValue) {
        this.orderValue = orderValue;
    }

    public void setUserID(UserStaff userID) {
        this.userID = userID;
    }

    public void setUserValue(String userValue) {
        this.userValue = userValue;
    }

    public void setPaymentID(String paymentID) {
        this.paymentID = paymentID;
    }

    public void setPayDT(LocalDateTime payDT) {
        this.payDT = payDT;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    public void setPayTotal(double payTotal) {
        this.payTotal = payTotal;
    }

    public double calcPayTotal() {
        double total = 0.0;
        return total;
    }

    @Override
    public String toString() {
        return paymentID + payDT + payMethod + payTotal + orderID.getOrderID();
    }
}
