/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package da;

import java.sql.*;
import java.util.*;
import java.util.Locale.*;
import java.io.*;

import domain.Category;
import domain.Pic;
import domain.Product;

/**
 *
 * @author Yuki
 */
public class ProductDA {

    private String host = "jdbc:derby://localhost:1527/kidzKingdom";
    private String user = "admuser";
    private String password = "admin1234@";
    private Connection conn;
    private Statement stmt;
    private PreparedStatement prepareStmt;
    private String queryStr;
    private boolean status;

    private ArrayList<Category> categoryList;

    public ProductDA() {
        createConnection();
        getAllRecord();
    }

    public ArrayList<Category> getCategoryList() {
        return categoryList;
    }

    public Product getProductRecord(String id) {
        Product record = new Product();
        for (Category ctg : categoryList) {
            ArrayList<Product> prodList = ctg.getProductList();
            if (!prodList.isEmpty()) {
                for (Product prod : prodList) {
                    if (id.equals(prod.getProductID())) {
                        record = prod;
                    }
                }
            }
        }
        return record;
    }

    public Category getCategoryRecordFromProduct(String id) {
        Category record = null;
        for (Category ctg : categoryList) {
            ArrayList<Product> prodList = ctg.getProductList();
            if (!prodList.isEmpty()) {
                for (Product prod : prodList) {
                    if (id.equals(prod.getProductID())) {
                        record = ctg;
                    }
                }
            }
        }
        return record;
    }

    public Category getCategoryRecordFromID(String id) {
        Category record = null;
        for (Category ctg : categoryList) {
            if (ctg.getCategoryID().equals(id)) {
                record = ctg;
            }
        }
        return record;
    }

    public ArrayList<Category> searchCtgIDName(String search) {
        ArrayList<Category> record = new ArrayList<>();
        queryStr = "SELECT * FROM category WHERE categoryID = ? OR name LIKE ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, search);
            prepareStmt.setString(2, "%" + search + "%");
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Category ctg = new Category(rs.getString(1), rs.getString(2));
                record.add(ctg);
            }
        } catch (Exception ex) {
            System.out.println("Search Category ID or Name Error: " + ex.getMessage());
        }
        record = getProdIntoCtg(record);
        return record;
    }

    public ArrayList<Product> searchFromIDName(String search) {
        ArrayList<Product> record = new ArrayList<>();
        queryStr = "SELECT * FROM product WHERE productID = ? OR name LIKE ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, search);
            prepareStmt.setString(2, "%" + search + "%");
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Product prodt = new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                        rs.getString(5), rs.getString(6));
                record.add(prodt);
            }
        } catch (Exception ex) {
            System.out.println("Search Product ID or Name Error: " + ex.getMessage());
        }
        record = getPicIntoProduct(record);
        return record;
    }

    public ArrayList<Product> searchCategoryAgePrice(String[] ctgSelect, String[] ageSelect, String[] priceSelect) {
        ArrayList<Product> record = new ArrayList<>();
        ArrayList<Product> list = new ArrayList<>();
        Set<String> uniqueProductIds = new HashSet<>();

        queryStr = "SELECT p.* from product p, category c WHERE p.categoryID = c.categoryID ";

        if (!ctgSelect[0].equals("*") && !ctgSelect[0].equals("")) {
            queryStr += "AND p.categoryID IN ('" + String.join("', '", ctgSelect) + "') ";
        }

        if (!ageSelect[0].equals("*") && !ageSelect[0].equals("")) {
            queryStr += "AND ageGroup IN (" + String.join(", ", ageSelect) + ") ";
        }

        if (!priceSelect[0].equals("*") && !priceSelect[0].equals("")) {
            for (int i = 0; i < priceSelect.length; i++) {
                System.out.println(priceSelect[i]);
                if (priceSelect[i].equals("49.99")) {
                    list.addAll(searchFromPrice(queryStr + "AND price between 0 AND 49.99 "));
                } else if (priceSelect[i].equals("99.99")) {
                    list.addAll(searchFromPrice(queryStr + "AND price between 50 AND 99.99 "));
                } else if (priceSelect[i].equals("149.99")) {
                    list.addAll(searchFromPrice(queryStr + "AND price between 100 AND 149.99 "));
                } else if (priceSelect[i].equals("199.99")) {
                    list.addAll(searchFromPrice(queryStr + "AND price between 150 AND 199.99 "));
                } else {
                    list.addAll(searchFromPrice("AND price >= 200"));
                }
            }
        }

        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(queryStr);
            while (rs.next()) {
                Product prodt = new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                        rs.getString(5), rs.getString(6));
                list.add(prodt);
            }
        } catch (Exception ex) {
            System.out.println("Search From CategoryAgePrice Error: " + ex.getMessage());
        }

        for (Product prod : list) {
            if (uniqueProductIds.add(prod.getProductID())) {
                record.add(prod);
            }
        }

        record = getPicIntoProduct(record);
        return record;
    }

    public ArrayList<Product> searchProduct(String ctgID, String ageGroup, String price) {
        ArrayList<Product> record = new ArrayList<>();
        queryStr = "SELECT p.* from product p, category c WHERE p.categoryID = c.categoryID ";

        if (!ctgID.equals("*")) {
            queryStr += "AND p.categoryID = '" + ctgID + "' ";
        }
        if (!ageGroup.equals("*")) {
            queryStr += "AND ageGroup = " + ageGroup + " ";
        }

        if (!price.equals("*")) {
            if (price.equals("49.99")) {
                queryStr += "AND price BETWEEN 0 AND 49.99 ";
            } else if (price.equals("99.99")) {
                queryStr += "AND price BETWEEN 50 AND 99.99 ";
            } else if (price.equals("149.99")) {
                queryStr += "AND price BETWEEN 100 AND 149.99 ";
            } else if (price.equals("199.99")) {
                queryStr += "AND price BETWEEN 50 AND 4=199.99 ";
            } else {
                queryStr += "AND price >= 200 ";
            }
        }

        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(queryStr);
            while (rs.next()) {
                Product prodt = new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                        rs.getString(5), rs.getString(6));
                record.add(prodt);
            }
        } catch (Exception ex) {
            System.out.println("Search Product Error: " + ex.getMessage());
        }

        record = getPicIntoProduct(record);
        return record;
    }

    public ArrayList<Product> searchFromPrice(String query) {
        ArrayList<Product> record = new ArrayList<>();
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                Product prodt = new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                        rs.getString(5), rs.getString(6));
                record.add(prodt);
            }
        } catch (Exception ex) {
            System.out.println("Search From Price Error: " + ex.getMessage());
        }

        record = getPicIntoProduct(record);
        return record;
    }

    public ArrayList<Product> getAllProduct() {
        ArrayList<Product> record = new ArrayList<>();
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("Select * from Product");
            while (rs.next()) {
                Product prodt = new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                        rs.getString(5), rs.getString(6));
                record.add(prodt);
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        record = getPicIntoProduct(record);
        return record;
    }

    private ArrayList<Category> getProdIntoCtg(ArrayList<Category> list) {
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("Select * from product");
            while (rs.next()) {
                Product prodt = new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                        rs.getString(5), rs.getString(6));
                for (Category ctg : list) {
                    if (rs.getString(7).equalsIgnoreCase(ctg.getCategoryID())) {
                        ctg.addProduct(prodt);
                    }
                }
            }
        } catch (Exception ex){
            System.out.println(ex.getMessage());
        }
        return list;
    }

    private ArrayList<Product> getPicIntoProduct(ArrayList<Product> list) {
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("Select * from Pic");
            while (rs.next()) {
                Pic pic = new Pic(rs.getString(1), rs.getString(2), Boolean.parseBoolean(rs.getString(3)));
                for (Product prod : list) {
                    if (rs.getString(4).equalsIgnoreCase(prod.getProductID())) {
                        prod.addPic(pic);
                    }
                }
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        return list;
    }

    private void getAllRecord() {
        int categoryRecord = 0;
        categoryList = new ArrayList<>();
        try {
            stmt = conn.createStatement();
            ResultSet result = stmt.executeQuery("Select * from Category");
            while (result.next()) {
                Category ctg = new Category(result.getString(1), result.getString(2));
                categoryList.add(ctg);
                ++categoryRecord;
            }
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        if (categoryRecord != 0) {
            Category.setNextID(categoryList.get(categoryRecord - 1).getCategoryID());
        }

        if (!categoryList.isEmpty()) {
            String lastID = "";
            try {
                stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("Select * from Product");
                while (rs.next()) {
                    Product prodt = new Product(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
                            rs.getString(5), rs.getString(6));
                    for (Category ctg : categoryList) {
                        if (rs.getString(7).equalsIgnoreCase(ctg.getCategoryID())) {
                            ctg.addProduct(prodt);
                        }
                    }
                    lastID = rs.getString(1);
                }
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }

            if (!lastID.equals("")) {
                Product.setNextID(lastID);
            }

            try {
                stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("Select * from Pic");
                while (rs.next()) {
                    Pic pic = new Pic(rs.getString(1), rs.getString(2), Boolean.parseBoolean(rs.getString(3)));
                    for (Category ctg : categoryList) {
                        for (Product prod : ctg.getProductList()) {
                            if (rs.getString(4).equalsIgnoreCase(prod.getProductID())) {
                                prod.addPic(pic);
                            }
                        }
                    }
                    lastID = rs.getString(1);
                }
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }

            if (!lastID.equals("")) {
                Pic.setNextID(lastID);
            }
        }
    }

    public boolean deleteCtg(String ctgID) {
        status = false;
        Category ctg = getCategoryRecordFromID(ctgID);

        if (ctg != null) {
            if (deleteProdFromCtg(ctg)) {
                queryStr = "DELETE FROM category WHERE categoryID = ?";

                try {
                    prepareStmt = conn.prepareStatement(queryStr);
                    prepareStmt.setString(1, ctgID);
                    prepareStmt.executeUpdate();
                    categoryList.remove(ctg);
                    status = true;
                } catch (Exception ex) {
                    System.out.println(ex.getMessage());
                    status = false;
                }
            }
        }
        return status;
    }

    public boolean deleteProdFromCtg(Category ctg) {
        status = false;

        for (Product prod : ctg.getProductList()) {
            if (!deletePic(prod.getProductID())) {
                return false;
            }
        }
        queryStr = "DELETE FROM product WHERE categoryID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, ctg.getCategoryID());
            prepareStmt.executeUpdate();
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public boolean deleteProduct(String prodID, String ctgID) {
        status = false;

        if (deletePic(prodID)) {
            queryStr = "DELETE FROM product WHERE productID = ?";

            try {
                prepareStmt = conn.prepareStatement(queryStr);
                prepareStmt.setString(1, prodID);
                prepareStmt.executeUpdate();

                Product prod = getProductRecord(prodID);
                for (Category ctg : categoryList) {
                    if (ctg.getCategoryID().equals(ctgID)) {
                        ctg.deleteProduct(prod);
                    }
                }
                status = true;
            } catch (Exception ex) {
                System.out.println(ex.getMessage());
                status = false;
            }
        } else {
            status = false;
        }

        return status;
    }

    public boolean deleteOnePic(String picID) {
        status = false;
        queryStr = "DELETE FROM pic WHERE picID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, picID);
            prepareStmt.executeUpdate();
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    private boolean deletePic(String prodID) {
        status = false;
        queryStr = "DELETE FROM pic WHERE productID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, prodID);
            prepareStmt.executeUpdate();
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public boolean updateProdPic(String prodID, Pic pic) {
        status = false;
        queryStr = "UPDATE pic SET picName = ?, main = ?, productID = ? where picID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, pic.getPicName());
            prepareStmt.setString(2, "" + pic.getMainImg());
            prepareStmt.setString(3, prodID);
            prepareStmt.setString(4, pic.getPicID());

            prepareStmt.executeUpdate();
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public boolean updateCtg(Category ctg) {
        status = false;
        queryStr = "UPDATE category SET name = ? WHERE categoryID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, ctg.getCategoryName());
            prepareStmt.setString(2, ctg.getCategoryID());
            prepareStmt.executeUpdate();
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public boolean updateProduct(Product prod, String ctgID, String oldCtg) {
        status = false;

        Product oldProd = getProductRecord(prod.getProductID());
        for (Category ctg : categoryList) {
            if (ctg.getCategoryID().equals(oldCtg)) {
                ctg.deleteProduct(oldProd);
            }
        }

        queryStr = "UPDATE product SET name = ?, description = ?, price = ?, stock = ?, ageGroup = ?, categoryID = ? WHERE productID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, prod.getProductName());
            prepareStmt.setString(2, prod.getDescribe());
            prepareStmt.setString(3, "" + prod.getPrice());
            prepareStmt.setString(4, "" + prod.getStock());
            prepareStmt.setString(5, "" + prod.getAgeGroup());
            prepareStmt.setString(6, ctgID);
            prepareStmt.setString(7, prod.getProductID());
            prepareStmt.executeUpdate();

            for (Category ctg : categoryList) {
                if (ctgID.equals(ctg.getCategoryID())) {
                    ctg.addProduct(prod);
                }
            }
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public boolean addNewProduct(Product prod, String ctgID) {
        status = false;
        queryStr = "INSERT INTO Product VALUES (?, ?, ?, ?, ?, ?, ?)";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, prod.getProductID());
            prepareStmt.setString(2, prod.getProductName());
            prepareStmt.setString(3, prod.getDescribe());
            prepareStmt.setString(4, "" + prod.getPrice());
            prepareStmt.setString(5, "" + prod.getStock());
            prepareStmt.setString(6, "" + prod.getAgeGroup());
            prepareStmt.setString(7, ctgID);
            prepareStmt.executeUpdate();

            for (Category ctg : categoryList) {
                if (ctgID.equals(ctg.getCategoryID())) {
                    ctg.addProduct(prod);
                }
            }
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public boolean addNewPic(Pic pic, String prodID) {
        status = false;
        queryStr = "INSERT INTO Pic VALUES (?, ?, ?, ?)";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, pic.getPicID());
            prepareStmt.setString(2, pic.getPicName());
            prepareStmt.setString(3, "" + pic.getMainImg());
            prepareStmt.setString(4, prodID);

            prepareStmt.executeUpdate();
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }
        return status;
    }

    public boolean addNewCategory(String name) {
        status = false;
        Category newCategory = new Category(name);

        queryStr = "INSERT INTO Category VALUES (?, ?)";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, newCategory.getCategoryID().trim());
            prepareStmt.setString(2, newCategory.getCategoryName().trim());
            prepareStmt.execute();

            categoryList.add(newCategory);
            status = true;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            status = false;
        }

        return status;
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
    
    public int getProductStock(String productID) {
        int stock = 0;
        queryStr = "SELECT stock FROM product WHERE productID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, productID);
            ResultSet rs = prepareStmt.executeQuery();
            if (rs.next()) {
                stock = rs.getInt("stock");
            }
            rs.close();
            prepareStmt.close();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        return stock;
    }
    
    public void setProductStock(String productID, int newStock) {
        queryStr = "UPDATE product SET stock = ? WHERE productID = ?";

        try {
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setInt(1, newStock);
            prepareStmt.setString(2, productID);
            prepareStmt.executeUpdate();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }
    
    public List<Object[]> getPastProductSales() {
        List<Object[]> result = new ArrayList<>();
        queryStr = "SELECT p.PRODUCTID, p.NAME, SUM(ol.QUANTITY) AS TOTAL_QUANTITY, "
                + "SUM(p.PRICE * ol.quantity) AS REVENUE "
                + "FROM ORDERLIST ol "
                + "JOIN PRODUCT p ON ol.PRODUCTID = p.PRODUCTID "
                + "JOIN ORDERTABLE o ON ol.ORDERID = o.ORDERID "
                + "JOIN PAYMENT py ON o.ORDERID = py.ORDERID "
                + "WHERE py.DATE >= ? "
                + "GROUP BY p.PRODUCTID, p.NAME "
                + "ORDER BY SUM(ol.quantity) DESC, SUM(p.PRICE * ol.quantity) DESC "
                + "FETCH FIRST 5 ROWS ONLY";
        try {
            if (conn == null || conn.isClosed()) {
                createConnection(); // Create connection if not already established
            }
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setDate(1, java.sql.Date.valueOf(java.time.LocalDate.now().minusDays(30)));
            ResultSet rs = prepareStmt.executeQuery();
            while (rs.next()) {
                Object[] row = new Object[4];
                row[0] = rs.getString("PRODUCTID");
                row[1] = rs.getString("NAME");
                row[2] = rs.getInt("TOTAL_QUANTITY");
                row[3] = rs.getDouble("REVENUE");
                result.add(row);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
        }

        return result;
    }
}
