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
public class Category {
    private String categoryID, name;
    private ArrayList<Product> productList;
    private static int nextID = 1;

    public Category() {
        this("", "");
    }

    public Category(String id, String name) {
        this.categoryID = id;
        this.name = name;
        this.productList = new ArrayList<>();        
    }

    public Category(String name) {
        categoryID = "C" + String.format("%05d", nextID);
        this.name = name;
        this.productList = new ArrayList<>(); 
        nextID++;
    }

    public void setCategoryName(String name) {
        this.name = name;
    }

    public String getCategoryID() {
        return categoryID;
    }

    public String getCategoryName() {
        return name;
    }

    public ArrayList<Product> getProductList() {
        return productList;
    }

    public Product getProduct(String id) {
        Product record = new Product();
        for(Product prod: productList){
            if(prod.getProductID().equals(id)){
                record = prod;
            }
        }
        return record;
    }

    public void addProduct(Product product) {
        productList.add(product);
    }

    public void deleteProduct(Product prod) {
        productList.remove(prod);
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
