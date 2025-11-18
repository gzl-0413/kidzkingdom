/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package da;

/**
 *
 * @author User
 */
import java.sql.*;
import java.util.*;
import javax.swing.*;
import domain.Product;
import domain.Rating;
import domain.UserStaff;
import domain.Order;
import java.time.LocalDateTime;

public class Rating_DA {

    private String host = "jdbc:derby://localhost:1527/kidzKingdom";
    private String user = "admuser";
    private String password = "admin1234@";
    private String tableName = "Rating";
    private Connection conn;
    private PreparedStatement stmt;

    public Rating_DA() {
        createConnection();
    }

    private void createConnection() {
        try {
            conn = DriverManager.getConnection(host, user, password);
            System.out.println("****Trace: Connection established");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void shutdown() {
        try {
            conn.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
    }

    //insert Rating
    public void insertRating(Rating rating) {
        // Prepare the SQL query
        String queryStr = "INSERT INTO " + tableName + " VALUES(?,?,?,?,?,?,?,?)";

        //jx here
        rating.setRatingID(newRatingID());
        try {
            // Prepare the SQL statement
            stmt = conn.prepareStatement(queryStr);

            // Set parameters for the prepared statement
            stmt.setString(1, rating.getRatingID()); // Rating ID
            stmt.setString(2, rating.getContent());   // Content
            stmt.setString(3, rating.getReply());    // Reply
            stmt.setInt(4, rating.getRate());        // Rate
            stmt.setTimestamp(5, Timestamp.valueOf(rating.getDateTime())); // Date and time
            stmt.setString(6, rating.getUserID().getUserID());           // User ID
            stmt.setString(7, rating.getProductID().getProductID());     // Product ID
            stmt.setString(8, rating.getOrder().getOrderID());           // Order ID

            // Execute the insert statement
            stmt.executeUpdate();
        } catch (SQLException ex) {
            // Handle any SQL exceptions
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void updateRating(Rating rating) {
        String queryStr = "UPDATE " + tableName + " SET comment = ?, reply =?, rate = ?, dateTime = ? WHERE Ratingid = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, rating.getContent());
            stmt.setString(2, rating.getReply());
            stmt.setInt(3, rating.getRate());
            stmt.setTimestamp(4, Timestamp.valueOf(rating.getDateTime()));
            stmt.setString(5, rating.getRatingID());
            stmt.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //delete Rating
    public void deleteRating(String id) {
        String queryStr = "DELETE FROM " + tableName + " WHERE RatingID = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, id);
            stmt.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //search function
    //date must be formula yyyy-mm-dd hh:mm:ss
    public Rating[] searchRating(int rate, String startDate, String endDate) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Rating[] search = null;

        startDate = startDate + " 00:00:00";
        endDate = endDate + " 23:59:59";

        // Building final query string
        String queryStr = "SELECT * FROM " + tableName + " WHERE (DateTime BETWEEN ? AND ?) AND Rate = ? ";

        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, startDate);
            stmt.setString(2, endDate);
            stmt.setInt(3, rate);

            rs = stmt.executeQuery();

            ArrayList<Rating> searchList = new ArrayList<>();
            while (rs.next()) {
                searchList.add(new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                ));
            }
            // Convert list to array
            search = searchList.toArray(new Rating[0]);
            return search;
        } catch (SQLException ex) {
            // Log the error or throw a custom exception
            ex.printStackTrace(); // Print stack trace for debugging
            // Consider logging the error or throwing a custom exception here
            return null;
        } finally {
            // Close resources
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace(); // Print stack trace for debugging
            }
        }
    }

    public Rating[] searchRateEndDate(int rate, String endDate) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Rating[] search = null;

        endDate = endDate + " 23:59:59";

        // Building final query string
        String queryStr = "SELECT * FROM " + tableName + " WHERE (DateTime <= ?) AND (Rate = ?) ";

        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, endDate);
            stmt.setInt(2, rate);

            rs = stmt.executeQuery();

            ArrayList<Rating> searchList = new ArrayList<>();
            while (rs.next()) {
                searchList.add(new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                ));
            }
            // Convert list to array
            search = searchList.toArray(new Rating[0]);
            return search;
        } catch (SQLException ex) {
            // Log the error or throw a custom exception
            ex.printStackTrace(); // Print stack trace for debugging
            // Consider logging the error or throwing a custom exception here
            return null;
        } finally {
            // Close resources
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace(); // Print stack trace for debugging
            }
        }
    }

    public Rating[] searchRateStartDate(int rate, String startDate) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Rating[] search = null;

        startDate = startDate + " 00:00:00";
        Rating rating = new Rating();
        LocalDateTime date = LocalDateTime.now();
        // Building final query string
        String queryStr = "SELECT * FROM " + tableName + " WHERE (DateTime BETWEEN ? AND ?) AND (Rate = ?) ";

        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, startDate);
            stmt.setTimestamp(2, Timestamp.valueOf(date));
            stmt.setInt(3, rate);

            rs = stmt.executeQuery();

            ArrayList<Rating> searchList = new ArrayList<>();
            while (rs.next()) {
                searchList.add(new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                ));
            }
            // Convert list to array
            search = searchList.toArray(new Rating[0]);
            return search;
        } catch (SQLException ex) {
            // Log the error or throw a custom exception
            ex.printStackTrace(); // Print stack trace for debugging
            // Consider logging the error or throwing a custom exception here
            return null;
        } finally {
            // Close resources
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace(); // Print stack trace for debugging
            }
        }
    }

    public Rating[] searchDate(String startDate, String endDate) {
        System.out.println("hello 4");
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Rating[] search = null;

        // Corrected date format for comparison
        startDate = startDate + " 00:00:00";
        endDate = endDate + " 23:59:59";

        // Building final query string
        String queryStr = "SELECT * FROM " + tableName + " WHERE (DateTime > ?) AND (DateTime < ?)";

        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, startDate);
            stmt.setString(2, endDate);

            rs = stmt.executeQuery();

            ArrayList<Rating> searchList = new ArrayList<>();
            while (rs.next()) {
                searchList.add(new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                ));
            }
            // Convert list to array
            search = searchList.toArray(new Rating[0]);
            return search;
        } catch (SQLException ex) {
            // Log the error or throw a custom exception
            ex.printStackTrace(); // Print stack trace for debugging
            // Consider logging the error or throwing a custom exception here
            return null;
        } finally {
            // Close resources
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace(); // Print stack trace for debugging
            }
        }
    }

    public Rating[] searchEndDate(String endDate) {
        System.out.println("hello 5");
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Rating[] search = null;

        endDate = endDate + " 23:59:59"; // Corrected end time

        // Building final query string
        String queryStr = "SELECT * FROM " + tableName + " WHERE (DateTime < ?)";

        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, endDate);

            rs = stmt.executeQuery();

            ArrayList<Rating> searchList = new ArrayList<>();
            while (rs.next()) {
                searchList.add(new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                ));
            }
            // Convert list to array
            search = searchList.toArray(new Rating[0]);
            return search;
        } catch (SQLException ex) {
            // Log the error or throw a custom exception
            ex.printStackTrace(); // Print stack trace for debugging
            // Consider logging the error or throwing a custom exception here
            return null;
        } finally {
            // Close resources
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace(); // Print stack trace for debugging
            }
        }
    }

    public Rating[] searchStartDate(String startDate) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Rating[] search = null;

        startDate = startDate + " 00:00:00";

        // Building final query string
        String queryStr = "SELECT * FROM " + tableName + " WHERE (DateTime > ?)";

        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, startDate);

            rs = stmt.executeQuery();

            ArrayList<Rating> searchList = new ArrayList<>();
            while (rs.next()) {
                searchList.add(new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                ));
            }
            // Convert list to array
            search = searchList.toArray(new Rating[searchList.size()]);
            return search;
        } catch (SQLException ex) {
            // Log the error or throw a custom exception
            ex.printStackTrace(); // Print stack trace for debugging
            // Consider logging the error or throwing a custom exception here
            return null;
        } finally {
            // Close resources
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace(); // Print stack trace for debugging
            }
        }
    }

    public Rating[] searchRate(int rate) {
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Rating[] search = null;

        // Building final query string
        String queryStr = "SELECT * FROM " + tableName + " WHERE Rate = ? ";

        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setInt(1, rate);

            rs = stmt.executeQuery();

            ArrayList<Rating> searchList = new ArrayList<>();
            while (rs.next()) {
                searchList.add(new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                ));
            }
            // Convert list to array
            search = searchList.toArray(new Rating[0]);
            return search;
        } catch (SQLException ex) {
            // Log the error or throw a custom exception
            ex.printStackTrace(); // Print stack trace for debugging
            // Consider logging the error or throwing a custom exception here
            return null;
        } finally {
            // Close resources
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace(); // Print stack trace for debugging
            }
        }
    }

    public Rating ratingBasedOnRatingID(String ratingID) {
        String queryStr = "SELECT * FROM " + tableName + " WHERE RatingID = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, ratingID);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                );
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }

    public Rating[] ratingBasedOnUserID(String userID) {
        createConnection();
        Rating[] rbouID = null;
        String queryStr = "SELECT * FROM " + tableName + " WHERE UserID = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, userID);
            ResultSet rs = stmt.executeQuery();
            ArrayList<Rating> rbouIDList = new ArrayList<>();
            while (rs.next()) {
                Rating rating = new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                );
                rbouIDList.add(rating);
            }
            rbouID = rbouIDList.toArray(new Rating[0]);
            return rbouID;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        } finally {
            // Close connection in a finally block to ensure it's always executed
            closeConnection();
        }
        return null;
    }

// Add this method to close the connection
    private void closeConnection() {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException ex) {
                // Log or handle the exception
                ex.printStackTrace();
            }
        }
    }

    //display the rating based on Product ID
    public Rating[] ratingBasedOnProductID(String productID) {
        Rating[] rbopID = null;
        String queryStr = "SELECT * FROM " + tableName + " WHERE ProductID = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, productID);
            ResultSet rs = stmt.executeQuery();
            ArrayList<Rating> rbopIDList = new ArrayList<>();
            while (rs.next()) {
                rbopIDList.add(new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                ));
            }
            rbopID = rbopIDList.toArray(new Rating[0]);
            return rbopID;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    //used for display all the record of Rating
    public Rating[] displayAllRating() {
        int count = countRating();
        Rating[] all = new Rating[count];
        String queryStr = "SELECT * FROM " + tableName;
        try {
            stmt = conn.prepareStatement(queryStr);
            ResultSet rs = stmt.executeQuery();
            int i = 0;
            while (rs.next()) {
                all[i] = new Rating(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getInt(4),
                        convertToLocalDateTime(rs.getTimestamp(5)),
                        new UserStaff(rs.getString(6)),
                        new Product(rs.getString(7)),
                        new Order(rs.getString(8))
                );
                i++; // Increment i for each iteration
            }
            return all;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    //get the total count of Rating
    public int countRating() {
        String queryCount = "SELECT COUNT(ratingid) AS total FROM " + tableName;
        try {
            stmt = conn.prepareStatement(queryCount);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int totalRecord = rs.getInt("total");
                return totalRecord;
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        return 0;
    }

    public void updateReply(String reply, String id) {
        String queryStr = "UPDATE " + tableName + " SET reply =? WHERE Ratingid = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, reply);
            stmt.setString(2, id);
            stmt.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private LocalDateTime convertToLocalDateTime(Timestamp timestamp) {
        return timestamp.toLocalDateTime();
    }

    public String newRatingID() {
        try {
            Rating[] allrating = displayAllRating();
            // Extract the integer part from the last FAQ ID
            int index = allrating.length - 1;
            String lastID = allrating[index].getRatingID();
            int lastNumber = Integer.parseInt(lastID.replaceAll("\\D", ""));

            // Increment the integer part
            lastNumber++;

            // Generate the new padded integer part
            String paddedNumber = String.format("%05d", lastNumber);

            // Construct the new ID
            String newID = "R" + paddedNumber;

            return newID;
        } catch (ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
            return "R00001";
        }
    }

    public Map<Integer, Integer> retrieveAllRatings() {
        createConnection();
        String queryStr = "SELECT RATE, COUNT(RATINGID) AS Total FROM RATING WHERE DateTime >= {fn TIMESTAMPADD(SQL_TSI_DAY, -30, CURRENT_TIMESTAMP)} GROUP BY RATE";

        // Initialize the map with counts initialized to zero
        Map<Integer, Integer> ratingsMap = new HashMap<>();
        for (int i = 1; i <= 5; i++) {
            ratingsMap.put(i, 0); // Initialize all ratings from 1 to 5 with count 0
        }

        try {
            PreparedStatement pstmt = conn.prepareStatement(queryStr);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                int rate = rs.getInt("RATE");
                int count = rs.getInt("Total");
                ratingsMap.put(rate, count);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
            // You may handle this exception as needed
        } finally {
            shutdown();
        }
        return ratingsMap;
    }

    public double overallAvg() {
        double average = 0;
        String queryStr = "SELECT AVG(rate) AS Average FROM RATING WHERE DateTime >= {fn TIMESTAMPADD(SQL_TSI_DAY, -30, CURRENT_TIMESTAMP)}";
        try {
            stmt = conn.prepareStatement(queryStr);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) { // Use if instead of while since there will be only one row
                average = rs.getDouble("Average"); // Corrected case of "Average"
            }
            return average;
        } catch (SQLException ex) {
            // Log the exception
            ex.printStackTrace();
            // Throw a custom exception or return a default value
            throw new RuntimeException("An error occurred while calculating overall average rating.", ex);
        }
    }

    public int countRatingDashBoard() {
        createConnection();
        String queryCount = "SELECT COUNT(ratingid) AS total FROM " + tableName + " WHERE DateTime >= ?";
        try (PreparedStatement stmt = conn.prepareStatement(queryCount)) {
            // Set the parameter for the timestamp
            LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);
            stmt.setTimestamp(1, Timestamp.valueOf(thirtyDaysAgo));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        } catch (SQLException ex) {
            // Log the error
            ex.printStackTrace();
            // Or throw the exception for the calling code to handle
            throw new RuntimeException("Error counting ratings", ex);
        }
        return 0; // Or any other appropriate default value
    }

    //new method for valid that the user can be rating or not
    public boolean validRating(String orderID, String productID) {
        String queryStr = "SELECT * FROM " + tableName + " WHERE OrderID = ? AND ProductID = ? ";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, orderID);
            stmt.setString(2, productID);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return true;
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public Map<String, Map<Double, Integer>> ratingProductDashBoard() {
        createConnection();
        String queryCount = "SELECT ProductID, AVG(RATE) AS AVGRATE, COUNT(ratingid) AS total FROM " + tableName + " WHERE DateTime >= ? GROUP BY ProductID";
        Map<String, Map<Double, Integer>> rpMap = new HashMap<>();

        try (PreparedStatement stmt = conn.prepareStatement(queryCount)) {
            // Set the parameter for the timestamp
            LocalDateTime thirtyDaysAgo = LocalDateTime.now().minusDays(30);
            stmt.setTimestamp(1, Timestamp.valueOf(thirtyDaysAgo));

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    String pid = rs.getString("ProductID");
                    double avg = rs.getDouble("AVGRATE");
                    int count = rs.getInt("total");
                    // Check if the product ID is already in the map
                    rpMap.computeIfAbsent(pid, k -> new HashMap<>()).put(avg, count);
                }
            }
        } catch (SQLException ex) {
            // Log the error
            ex.printStackTrace();
            // Or throw the exception for the calling code to handle
            throw new RuntimeException("Error counting ratings", ex);
        }

        return rpMap;
    }

    public Map.Entry<String, Map<Double, Integer>> findLowestRatingProduct(Map<String, Map<Double, Integer>> rpMap) {
        Map.Entry<String, Map<Double, Integer>> lowestProduct = null;
        double lowestCombinedValue = Double.POSITIVE_INFINITY;

        for (Map.Entry<String, Map<Double, Integer>> entry : rpMap.entrySet()) {
            double combinedValue = entry.getValue().keySet().iterator().next() + entry.getValue().values().iterator().next();
            if (combinedValue < lowestCombinedValue) {
                lowestCombinedValue = combinedValue;
                lowestProduct = entry;
            }
        }

        return lowestProduct;
    }

    public Map.Entry<String, Map<Double, Integer>> findHighestRatingProduct(Map<String, Map<Double, Integer>> rpMap) {
        Map.Entry<String, Map<Double, Integer>> highestProduct = null;
        double highestCombinedValue = Double.NEGATIVE_INFINITY;

        for (Map.Entry<String, Map<Double, Integer>> entry : rpMap.entrySet()) {
            double combinedValue = entry.getValue().keySet().iterator().next() + entry.getValue().values().iterator().next();
            if (combinedValue > highestCombinedValue) {
                highestCombinedValue = combinedValue;
                highestProduct = entry;
            }
        }

        return highestProduct;
    }
}
