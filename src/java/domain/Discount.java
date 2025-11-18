/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.util.*;
import java.util.regex.*;
import java.time.*;
import java.time.format.*;

/**
 *
 * @author Yuki
 */
public class Discount {
    private String discID, pic;
    private boolean freeDelivery;
    private int percentage;
    private double minSpend;
    private LocalDate startDate, endDate;    
    private ArrayList<Product> prodList;
    private static int nextID = 1;
    private DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Discount(){
        this(false, 0, 0.0, LocalDate.now(), LocalDate.now(), "", new ArrayList<>());
    }

    public Discount(String discID, String freeDelivery, String percentage, String minSpend, String startDate, String endDate, String pic){
        this.discID = discID;
        this.freeDelivery = Boolean.parseBoolean(freeDelivery);
        this.percentage = Integer.parseInt(percentage);
        this.minSpend = Double.parseDouble(minSpend);
        this.startDate = LocalDate.parse(startDate, dateFormat);
        this.endDate = LocalDate.parse(endDate, dateFormat);
        this.pic = pic;
        prodList = new ArrayList<>();
    }

    public Discount(boolean freeDelivery, int percentage, double minSpend, LocalDate startDate, LocalDate endDate, String pic, ArrayList<Product> prodList){
        this.discID = "D" + String.format("%05d", nextID);
        this.freeDelivery = freeDelivery;
        this.percentage = percentage;
        this.minSpend = minSpend;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pic = pic;
        this.prodList = prodList;
        nextID++;
    }

    public void setFreeDelivery (boolean freeDelivery){
        this.freeDelivery = freeDelivery;
    }

    public void setDiscPercentage (int percentage){
        this.percentage = percentage;
    }

    public void setMinSpend (double minSpend){
        this.minSpend = minSpend;
    }

    public void setStartDate (LocalDate startDate){
        this.startDate = startDate;
    }

    public void setEndDate (LocalDate endDate){
        this.endDate = endDate;
    }

    public void setPic (String pic){
        this.pic = pic;
    }

    public void setDiscProdList(ArrayList<Product> prodList){
        this.prodList = prodList;
    }    

    public String getDiscID(){
        return discID;
    }

    public boolean getFreeDelivery(){
        return freeDelivery;
    }

    public int getDiscPercentage(){
        return percentage;
    }

    public double getMinSpend(){
        return minSpend;
    }

    public LocalDate getStartDate(){
        return startDate;
    }

    public LocalDate getEndDate(){
        return endDate;
    }

    public String getPic(){
        return pic;
    }

    public ArrayList<Product> getDiscProdList(){
        return prodList;
    }

    public void addDIscProd(Product prod){
        prodList.add(prod);
    }

    public void delectDiscProd(Product prod){
        prodList.remove(prod);
    }

    public void updateRecord(boolean freeDelivery, int percentage, double minSpend, LocalDate startDate, LocalDate endDate){
        this.freeDelivery = freeDelivery;
        this.percentage = percentage;
        this.minSpend = minSpend;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String freeDeliveryStr(){
        if(freeDelivery){
            return "Free";
        } else {
            return "Chargeable";
        }
    }

    public String dateStr(LocalDate date){
        return date.format(dateFormat);
    }

    public static void setNextID(String id) {
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(id);
        if (matcher.find()) {
            String matchedDigits = matcher.group();
            int num = Integer.parseInt(matchedDigits);
            nextID = ++num;
        }
    }
    
}
