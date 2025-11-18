/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package da;

/**
 *
 * @author User
 */
import domain.FAQ;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.*;

public class FAQ_DA {

    private String host = "jdbc:derby://localhost:1527/kidzKingdom";
    private String user = "admuser";
    private String password = "admin1234@";
    private String tableName = "FAQ";
    private Connection conn;
    private PreparedStatement stmt;

    public FAQ_DA() {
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

    public void insertFAQ(FAQ faq) {
        String queryStr = "INSERT INTO " + tableName + " VALUES (?, ?, ?)";
        
        //jx here
        faq.setFAQID(newID());
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, faq.getFAQID());
            stmt.setString(2, faq.getQuestion());
            stmt.setString(3, faq.getAnswer());
            stmt.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void updateFAQ(String id, String question, String answer) {
        String queryStr = "UPDATE " + tableName + " SET question = ?, answer = ? WHERE faqid = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, question);
            stmt.setString(2, answer);
            stmt.setString(3, id);
            stmt.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public FAQ getFAQDetail(String id) {
        String queryStr = "SELECT * FROM " + tableName + " WHERE faqid = ?";
        FAQ search = null;
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String question = rs.getString("question");
                String answer = rs.getString("answer");
                search = new FAQ(id, question, answer);
            }
            return search;
        } catch (SQLException ex) {
            // Log the error or throw a custom exception
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public void deleteFAQ(String id) {
        String queryStr = "DELETE FROM " + tableName + " WHERE faqid = ?";
        try {
            stmt = conn.prepareStatement(queryStr);
            stmt.setString(1, id);
            stmt.execute();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public FAQ[] getFAQ(String keyword) {
        String queryStr = "SELECT * FROM " + tableName + " WHERE (LOWER(question) LIKE LOWER(?)) OR (LOWER(answer) LIKE LOWER(?))";
        FAQ[] search = null;
        try {
            stmt = conn.prepareStatement(queryStr);
            // Concatenate '%' wildcard characters with the keyword
            String keywordPattern = "%" + keyword + "%";
            // Bind parameter values with wildcard characters
            stmt.setString(1, keywordPattern);
            stmt.setString(2, keywordPattern);
            ResultSet rs = stmt.executeQuery();

            ArrayList<FAQ> searchList = new ArrayList<>();
            while (rs.next()) {
                String id = rs.getString("faqid");
                String question = rs.getString("question");
                String answer = rs.getString("answer");
                searchList.add(new FAQ(id, question, answer));
            }
            // Convert list to array
            search = searchList.toArray(new FAQ[0]);
            return search;
        } catch (SQLException ex) {
            // Log the error or throw a custom exception
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public FAQ[] displayAllFAQ() {
        int count = countRecord();
        FAQ[] all = new FAQ[count];
        String queryStr = "SELECT * FROM " + tableName;
        try {
            stmt = conn.prepareStatement(queryStr);
            ResultSet rs = stmt.executeQuery();
            int i = 0;
            while (rs.next()) {
                String id = rs.getString("faqid");
                String question = rs.getString("question");
                String answer = rs.getString("answer");
                all[i] = new FAQ(id, question, answer);
                i++;
            }
            return all;
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public int countRecord() {
        String queryCount = "SELECT COUNT(faqid) AS total FROM " + tableName;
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
            FAQ[] allFAQ = displayAllFAQ();
            if(allFAQ != null){
                // Extract the integer part from the last FAQ ID
                int index = allFAQ.length - 1;
                String lastID = allFAQ[index].getFAQID();
                int lastNumber = Integer.parseInt(lastID.replaceAll("\\D", ""));

                // Increment the integer part
                lastNumber++;

                // Generate the new padded integer part
                String paddedNumber = String.format("%05d", lastNumber);

                // Construct the new ID
                String newID = "FAQ" + paddedNumber;

                return newID;
            }else{
                return "FAQ00001";
            }
        } catch (Exception e) {
            // Log or handle the exception
            e.printStackTrace();
            return null;
        }
    }
}
