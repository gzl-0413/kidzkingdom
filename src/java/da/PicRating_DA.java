/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package da;

import domain.PicRating;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;

/**
 *
 * @author User
 */
public class PicRating_DA {

    private String host = "jdbc:derby://localhost:1527/kidzKingdom";
    private String user = "admuser";
    private String password = "admin1234@";
    private String tableName = "PicRating";
    private Connection conn;
    private PreparedStatement stmt;

    public PicRating_DA() {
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

    public void addNewPic(PicRating pic) {
        String queryStr = "INSERT INTO " + tableName + " VALUES (?, ?, ?)";
        
        //jx here
        pic.setPicID(newID());
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, pic.getPicRID());
            stmt.setString(2, pic.getPicName());
            stmt.setString(3, "" + pic.getRID());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    // Display the picture information based on the rating ID 
    public PicRating[] disPicBasedOnRatingID(String ratingID) {
        PicRating[] dpcboRID = null;
        String queryStr = "SELECT * FROM " + tableName + " WHERE RatingID = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, ratingID);
            ResultSet rs = stmt.executeQuery();
            ArrayList<PicRating> dpcboRIDList = new ArrayList<>();
            while (rs.next()) {
                dpcboRIDList.add(new PicRating(
                        rs.getString("PicRID"),
                        rs.getString("PicName"),
                        rs.getString("RatingID")
                ));
            }
            dpcboRID = dpcboRIDList.toArray(new PicRating[0]);
            return dpcboRID;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    //delete Rating and pic
    public void deleteRating(String rid) {
        String queryStr = "DELETE FROM " + tableName + " WHERE RatingID = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, rid);
            stmt.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //delete one pic
    public void delPicRating(String id) {
        String queryStr = "DELETE FROM " + tableName + " WHERE PicRID = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, id);
            stmt.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public PicRating[] displayAllPicRating() {
        int count = countRecord();
        PicRating[] all = new PicRating[count];
        String queryStr = "SELECT * FROM " + tableName;
        try {
            stmt = conn.prepareStatement(queryStr);
            ResultSet rs = stmt.executeQuery();
            int i = 0;
            while (rs.next()) {
                String pid = rs.getString("Picrid");
                String pName = rs.getString("PicName");
                String rid = rs.getString("RatingID");
                all[i] = new PicRating(pid, pName, rid);
                i++;
            }
            return all;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }

    public int countRecord() {
        String queryCount = "SELECT COUNT(Picrid) AS total FROM " + tableName;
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
    
    //jx here
    public String newID() {
        try {
            PicRating[] allpic = displayAllPicRating();
            // Extract the integer part from the last FAQ ID
            int index = allpic.length - 1;
            String lastID = allpic[index].getPicRID();
            int lastNumber = Integer.parseInt(lastID.replaceAll("\\D", ""));

            // Increment the integer part
            lastNumber++;

            // Generate the new padded integer part
            String paddedNumber = String.format("%05d", lastNumber);

            // Construct the new ID
            String newID = "PR" + paddedNumber;

            return newID;
        } catch (ArrayIndexOutOfBoundsException e) {
            e.printStackTrace();
            return "PR00001";
        }
    }
}
