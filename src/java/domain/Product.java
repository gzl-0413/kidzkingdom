/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.util.*;
import java.util.regex.*;

/**
 *
 * @author Yuki
 */

public class Product {
    private String productID, name, describe;
    private double price;
    private ArrayList<Pic> pic;
    private int stock, ageGroup;
    private static int nextID = 1;
    private int quantity;
    private String picName;
    private String orderID;

    public Product() {
        this("", "", "", "0.0", "0", "0");
    }
    
    public Product(String productID) {
        this.productID = productID;
    }

    public Product(String productID, String name, String describe, String price, String stock, String ageGroup) {
        this.productID = productID;
        this.name = name;
        this.describe = describe;
        this.price = Double.parseDouble(price);
        this.stock = Integer.parseInt(stock);
        this.ageGroup = Integer.parseInt(ageGroup);
        this.pic = new ArrayList<>();
    }

    public Product(String name, String describe, double price, int stock, int ageGroup, ArrayList<Pic> pic) {
        productID = "P" + String.format("%05d", nextID);
        this.name = name;
        this.describe = describe;
        this.price = price;
        this.stock = stock;
        this.ageGroup = ageGroup;
        this.pic = pic;
        nextID++;
    }

    public void setProductName(String name) {
        this.name = name;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setPic(ArrayList<Pic> pic) {
        this.pic = pic;
    }
    
    public void setAgeGroup(int ageGroup) {
        this.ageGroup = ageGroup;
    }
    
    public void setProductID(String productID) {
        this.productID = productID;
    }

    public void setPicName(String picName) {
        this.picName = picName;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    
    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public String getProductID() {
        return productID;
    }

    public String getProductName() {
        return name;
    }

    public String getDescribe() {
        return describe;
    }

    public ArrayList<Pic> getPicList() {
        return pic;
    }

    public Pic getPic(int index) {
        return pic.get(index);
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public int getAgeGroup() {
        return ageGroup;
    }
    
    public int getQuantity() {
        return quantity;
    }

    public String getPicName() {
        return picName;
    }
    
    public String getOrderID() {
        return orderID;
    }

    public void addPic(Pic newPic){
        pic.add(newPic);
    }

    public void addPic(String picName, boolean mainImg) {
        Pic newPic = new Pic(picName, mainImg);
        pic.add(newPic);
    }

    public void deletePic(int index) {
        pic.remove(index);
    }
    
    public String ageGroupStr(int ageGroup){
        String str;
        switch (ageGroup) {
            case 1:
                str = "0-2 Years";
                break;
            case 2:
                str = "3-4 Years";
                break;
            case 3:
                str = "5-7 Years";
                break;
            case 4:
                str = "8+ Years";
                break;
            default:
                str = "";
                break;
        }
        return str;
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
