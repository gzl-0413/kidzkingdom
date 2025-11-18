/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package da;

import java.util.*;
import java.sql.*;
import java.time.*;

import domain.Discount;
import domain.Product;

/**
 *
 * @author Yuki
 */
public class DiscountDA {
    private String host = "jdbc:derby://localhost:1527/kidzKingdom";
    private String user = "admuser";
    private String password = "admin1234@";    
    private Connection conn;
    private Statement stmt;
    private PreparedStatement prepareStmt;
    private String queryStr;
    private ProductDA prodDA;

    private ArrayList<Discount> discList;
    private boolean status;

    public DiscountDA(){
        createConnection();
        prodDA = new ProductDA();
        getAllRecord();
    }

    public ArrayList<Discount> getDiscList(){
        return discList;
    }

    public ArrayList<Discount> getNowDiscout(){
        LocalDate today = LocalDate.now();
        LocalDate startDate, endDate;
        ArrayList<Discount> record = new ArrayList<>();
        
        for (Discount disc : discList) {
            startDate = disc.getStartDate();
            endDate = disc.getEndDate();
            
            if(startDate.isEqual(today) || endDate.isEqual(today)){
                record.add(disc);
            } else if(startDate.isBefore(today) && endDate.isAfter(today)){
                record.add(disc);
            }
        }
        return record;
    }

    public boolean updatePic(String discID, String discImg){
        status = false;
        queryStr = "UPDATE discount SET pic = ? WHERE discID = ?";

        try{
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, discImg);
            prepareStmt.setString(2, discID);
            prepareStmt.executeUpdate();

            for(Discount disc : discList){
                if(disc.getDiscID().equals(discID)){
                    disc.setPic(discImg);
                    status = true;
                }
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public ArrayList<Discount> searchDiscDate(String startDate, String endDate){
        ArrayList<Discount> record = new ArrayList<>();
        ArrayList<Product> prodList;
        queryStr = "SELECT * FROM discount WHERE startDate >= ? AND endDate <= ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, startDate);
            prepareStmt.setString(2, endDate);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Discount disc = new Discount(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));
                prodList = getDiscountProd(disc.getDiscID());
                disc.setDiscProdList(prodList); 
                record.add(disc);
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return record;
    }

    public ArrayList<Discount> searchDiscDelivery(String opt){
        boolean freeDelivery;
        ArrayList<Discount> record = new ArrayList<>();
        ArrayList<Product> prodList;
        queryStr = "SELECT * FROM discount WHERE freeDelivery = ?";
        if(opt.equals("free")){
            freeDelivery = true;
        } else {
            freeDelivery = false;
        }
        
        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, opt);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Discount disc = new Discount(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));
                prodList = getDiscountProd(disc.getDiscID());
                disc.setDiscProdList(prodList); 
                record.add(disc);
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return record;
    }

    public Discount getDiscountRecord(String id){
        Discount record = null;
        
        for(Discount disc : discList){
            if(disc.getDiscID().equals(id)){
                record = disc;
            }
        }
        return record;
    }

    private ArrayList<Product> getDiscountProd(String discID){
        ArrayList<Product> record = new ArrayList<>();
        queryStr = "SELECT * FROM discountProductList WHERE discID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, discID);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Product prod = prodDA.getProductRecord(rs.getString("productID"));
                record.add(prod);
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return record;
    }

    private void getAllRecord(){
        int discRecord = 0;
        discList = new ArrayList<>();

        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("Select * from discount");
            while (rs.next()) {
                Discount disc = new Discount(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7));
                discList.add(disc);
                discRecord++;
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        if(discRecord != 0){
            Discount.setNextID(discList.get(discRecord - 1).getDiscID());
        }        

        if(!discList.isEmpty()){
            try {
                stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("Select * from discountProductList");
                while (rs.next()) {
                    Product prod = prodDA.getProductRecord(rs.getString("productID"));
                    for (Discount discount : discList) {
                        if(rs.getString("discID").equals(discount.getDiscID())){
                            discount.addDIscProd(prod);
                        }
                    }
                }
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    public boolean updateDiscProd(String[] prodID, String discID){
        status = false;
        ArrayList<Product> discProd = new ArrayList<>();
        Discount record = getDiscountRecord(discID);

        if(deleteDiscProd(discID)){
            for (String id : prodID) {
                Product prod = prodDA.getProductRecord(id);
                discProd.add(prod);
                if(!addNewDiscProd(discID, id)){
                    return false;
                }
            }
            record.setDiscProdList(discProd);
            status = true;
        }
        return status;
    }

    public boolean deleteDisc(String discID){
        status = false;
        Discount disc = getDiscountRecord(discID);
        queryStr = "DELETE FROM discount WHERE discID = ?";
        System.out.println(discID);

        if(disc != null){
            try {
                prepareStmt = conn.prepareStatement(queryStr);
                prepareStmt.setString(1, discID);
                int rows = prepareStmt.executeUpdate();
                System.out.println(prepareStmt.executeUpdate());
                if(rows > 0){
                    discList.remove(disc);
                    status = true;
                } else {
                    status = false;
                }
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
                status = false;
            }
        }
        System.out.println("status: " + status);
        return status;
    }

    public boolean deleteDiscProd(String discID){
        status = false;
        queryStr = "DELETE FROM discountProductList WHERE discID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, discID);
            prepareStmt.executeUpdate();
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public boolean updateDisc(Discount disc){
        status = false;
        queryStr = "UPDATE discount SET freeDelivery = ?, discPercentage = ?, minSpend = ?, startDate = ?, endDate = ? WHERE discID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);            
            prepareStmt.setString(1, "" + disc.getFreeDelivery());
            prepareStmt.setString(2, "" + disc.getDiscPercentage());
            prepareStmt.setString(3, "" + disc.getMinSpend());
            prepareStmt.setString(4, "" + disc.getStartDate());
            prepareStmt.setString(5, "" + disc.getEndDate());
            prepareStmt.setString(6, disc.getDiscID());
            prepareStmt.executeUpdate();

            for (Discount list : discList) {
                if(list.getDiscID().equals(disc.getDiscID())){
                    list = disc;
                    status = true;
                }
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public boolean addNewDiscount(Discount disc){
        status = false;
        queryStr = "INSERT INTO Discount VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, disc.getDiscID());
            prepareStmt.setString(2, "" + disc.getFreeDelivery());
            prepareStmt.setString(3, "" + disc.getDiscPercentage());
            prepareStmt.setString(4, "" + disc.getMinSpend());
            prepareStmt.setString(5, "" + disc.getStartDate());
            prepareStmt.setString(6, "" + disc.getEndDate());
            prepareStmt.setString(7, disc.getPic());
            prepareStmt.executeUpdate();

            for (Product prod : disc.getDiscProdList()) {
                if(!addNewDiscProd(disc.getDiscID(), prod.getProductID())){
                    return false;
                }
            }
    
            discList.add(disc);
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    private boolean addNewDiscProd(String discID, String prodID){
        status = false;
        queryStr = "INSERT INTO DiscountProductList VALUES (?, ?)";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, discID);
            prepareStmt.setString(2, prodID);
            prepareStmt.executeUpdate();
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }

        return status;
    }

    private void createConnection(){        
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            conn = DriverManager.getConnection(host, user, password);            
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
    }
    
    public ArrayList<String> getBasedOnProductID(String discProdID) {
        ArrayList<String> discountIDs = new ArrayList<>();
        String queryStr = "SELECT * FROM DiscountProductList WHERE PRODUCTID = ?";
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, discProdID);
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                discountIDs.add(rs.getString("DISCID"));
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        return discountIDs;
    }
}
