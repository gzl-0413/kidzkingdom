/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author User
 */
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Rating {

    private UserStaff user;
    private Order order;
    private Product product;
    private String ratingID;
    private String content;
    private String reply;
    private int rate;
    private LocalDateTime dateTime;

    public Rating() {

    }

    // create a new rating 
    public Rating(String content, int rate, UserStaff user, Product product, Order order) {
        this.content = content;
        this.rate = rate;
        ratingID = null;
        this.user = user;
        reply = null;
        this.product = product;
        dateTime = LocalDateTime.now();
        this.order = order;
    }

    //update rating
    public Rating(String id, String content, String reply, int rate) {
        this.ratingID = id;
        this.content = content;
        this.reply = reply;
        this.rate = rate;
        dateTime = LocalDateTime.now();
        user = null;
        product = null;
        order = null;
    }

    // store the rating information
    public Rating(String id, String content, String reply, int rate, LocalDateTime dateTime, UserStaff user, Product product, Order order) {
        this.ratingID = id;
        this.content = content;
        this.order = order;
        this.rate = rate;
        this.user = user;
        this.product = product;
        this.reply = reply;
        this.dateTime = dateTime;
    }

    public void setUser(UserStaff user) {
        this.user = user;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setRatingID(String ratingID) {
        this.ratingID = ratingID;
    }

    public void setReply(String reply) {
        this.reply = reply;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public UserStaff getUserID() {
        return user;
    }

    public Order getOrder() {
        return order;
    }

    public Product getProductID() {
        return product;
    }

    public String getRatingID() {
        return ratingID;
    }

    public String getReply() {
        return reply;
    }

    public String getContent() {
        return content;
    }

    public int getRate() {
        return rate;
    }

    public String getDateTimeformat() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDateTime = dateTime.format(formatter);
        return formattedDateTime;
    }

    public String getDateTimeformat1() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = dateTime.format(formatter);
        return formattedDateTime;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public boolean checkDateTime(LocalDateTime dateTime) {
        LocalDateTime currentDateTime = LocalDateTime.now();
        
        // Calculate the difference in days between dateTime and currentDateTime
        long daysDifference = ChronoUnit.DAYS.between(dateTime, currentDateTime);
        
        // Check if the difference is more than 3 days
        boolean isMoreThan3Days = daysDifference > 3;
        
        // Output the result
        if (isMoreThan3Days) {
            System.out.println("The difference is more than 3 days.");
        } else {
            System.out.println("The difference is not more than 3 days.");
        }
        return isMoreThan3Days;
    }

    //jx here i remove newRatingID()
}
