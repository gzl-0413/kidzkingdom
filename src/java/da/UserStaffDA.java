/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package da;

import domain.UserStaff;
import controller.MaintainUserStaffControl;
import controller.PasswordEncryption;
import java.io.IOException;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.time.LocalDate;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class UserStaffDA {
    private String host = "jdbc:derby://localhost:1527/kidzKingdom";
    private String user = "admuser";
    private String password = "admin1234@";
    private String tableName = "CUSTSTAFF";
    private Connection conn;
    private Statement stmt;
    private PreparedStatement prepareStmt;
    private ArrayList<UserStaff> userList;
    
    public UserStaffDA() {
        createConnection();
        getAllRecords();
    }
    
    public ArrayList<UserStaff> getUserList() {
        return userList;
    }

    public boolean insertRecord(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String SQL_INSERT = "INSERT INTO " + tableName + " (USERID, USERNAME, PASSWORD, ADDRESS, CITY, STATE, CONTACTNO, EMAIL, PIC, REGISTERDATE, IC, POSITION, STATUS) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(SQL_INSERT);
            
            MaintainUserStaffControl maintainUserControl = new MaintainUserStaffControl();
            String newUserID = maintainUserControl.generateNewUserID();

            HttpSession session = request.getSession();
            String username = (String) session.getAttribute("username");
            String encrypPass = (String) session.getAttribute("hashedPassword");
            String address = (String) session.getAttribute("address");
            String city = (String) session.getAttribute("city");
            String state = (String) session.getAttribute("state");
            String email = (String) session.getAttribute("email");
            String contactNumber = (String) session.getAttribute("contactNumber");
            String icNumber = (String) session.getAttribute("icNumber");
            String pictureName = (String) session.getAttribute("uploadedPictureUUID");
            
            LocalDate currentDate = maintainUserControl.getCurrentDate();
            System.out.println("Current Date: " + currentDate);
            
            long parsedContactNo = Long.parseLong(contactNumber);
            long parsedIC = Long.parseLong(icNumber);
            prepareStmt.setString(1, newUserID);
            prepareStmt.setString(2, username);
            prepareStmt.setString(3, encrypPass);
            prepareStmt.setString(4, address);
            prepareStmt.setString(5, city);
            prepareStmt.setString(6, state);
            prepareStmt.setLong(7, parsedContactNo);
            prepareStmt.setString(8, email);
            prepareStmt.setString(9, pictureName);
            prepareStmt.setDate(10, java.sql.Date.valueOf(currentDate));
            prepareStmt.setLong(11, parsedIC);
            prepareStmt.setString(12, "Customer");
            prepareStmt.setString(13, "Active");

            int rowsInserted = prepareStmt.executeUpdate();
            
            if (rowsInserted > 0) {
                System.out.println("A new user was registered successfully!");
                return true;
            } else {
                System.out.println("Failed to register the user.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("SQL Error: " + e.getMessage());
        } finally {
            closeResources();
        }
        return false;
    }
    
    public boolean insertRecordForGoogle(String username, String email, String pictureName, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String SQL_INSERT = "INSERT INTO " + tableName + " (USERID, USERNAME, EMAIL, REGISTERDATE, POSITION, STATUS) VALUES (?, ?, ?, ?, ?, ?)";
        
        try {
            conn = DriverManager.getConnection(host, user, password);
            prepareStmt = conn.prepareStatement(SQL_INSERT);
            
            MaintainUserStaffControl maintainUserControl = new MaintainUserStaffControl();
            String newUserID = maintainUserControl.generateNewUserID();
            
            LocalDate currentDate = maintainUserControl.getCurrentDate();
            System.out.println("Current Date: " + currentDate);
            
            prepareStmt.setString(1, newUserID);
            prepareStmt.setString(2, username);
            prepareStmt.setString(3, email);
            prepareStmt.setDate(4, java.sql.Date.valueOf(currentDate));
            prepareStmt.setString(5, "Customer");
            prepareStmt.setString(6, "Active");

            int rowsInserted = prepareStmt.executeUpdate();
            
            if (rowsInserted > 0) {
                System.out.println("A new google user was registered successfully!");
                return true;
            } else {
                System.out.println("Failed to register the user.");
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("SQL Error: " + e.getMessage());
        } finally {
            closeResources();
        }
        return false;
    }

    public boolean managerAddCustStaff(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String SQL_INSERT = "INSERT INTO " + tableName + " (USERID, USERNAME, PASSWORD, ADDRESS, CITY, STATE, CONTACTNO, EMAIL, PIC, REGISTERDATE, IC, POSITION, STATUS) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    
    try {
        conn = DriverManager.getConnection(host, user, password);
        prepareStmt = conn.prepareStatement(SQL_INSERT);
        
        MaintainUserStaffControl maintainUserControl = new MaintainUserStaffControl();
        String newUserID = maintainUserControl.generateNewUserID();

        HttpSession session = request.getSession();
        String username = (String) session.getAttribute("username");
        String address = (String) session.getAttribute("address");
        String city = (String) session.getAttribute("city");
        String state = (String) session.getAttribute("state");
        String email = (String) session.getAttribute("email");
        String contactNumber = (String) session.getAttribute("contactNumber");
        String icNumber = (String) session.getAttribute("icNumber");
        String pictureName = (String) session.getAttribute("uploadedPictureUUID");
        String position = (String) session.getAttribute("position");
        LocalDate currentDate = maintainUserControl.getCurrentDate();
        System.out.println("Current Date: " + currentDate);
        
        PasswordEncryption pe = new PasswordEncryption();
        String hashedPassword = pe.hashPassword("defaultPassword");
        
        long parsedContactNo = Long.parseLong(contactNumber);
        long parsedIC = Long.parseLong(icNumber);
        prepareStmt.setString(1, newUserID);
        prepareStmt.setString(2, username);
        prepareStmt.setString(3, hashedPassword);
        prepareStmt.setString(4, address);
        prepareStmt.setString(5, city);
        prepareStmt.setString(6, state);
        prepareStmt.setLong(7, parsedContactNo);
        prepareStmt.setString(8, email);
        prepareStmt.setString(9, pictureName);
        prepareStmt.setDate(10, java.sql.Date.valueOf(currentDate));
        prepareStmt.setLong(11, parsedIC);
        prepareStmt.setString(12, position);
        prepareStmt.setString(13, "Active");

        int rowsInserted = prepareStmt.executeUpdate();
        
        if (rowsInserted > 0) {
            System.out.println("A new user was registered successfully!");
            return true;
        } else {
            System.out.println("Failed to register the user.");
            return false;
        }
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("SQL Error: " + e.getMessage());
    } finally {
        closeResources();
    }
    return false;
}

    public boolean updateUser(HttpServletRequest request, String action) {
        HttpSession session = request.getSession();
        String userID = "";
        
        if (action.equals("managerModifyCust") || action.equals("managerModifyStaff") || action.equals("managerModifyStaffOTP")) {
            userID = (String) session.getAttribute("userID");
        } else {
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals("UserID")) {
                        userID = cookie.getValue();
                        break;
                    }
                }
            }
        }
        
        if (userID != null) {
            String username = (String) session.getAttribute("username");
            String address = (String) session.getAttribute("address");
            String city = (String) session.getAttribute("city");
            String state = (String) session.getAttribute("state");
            String email = (String) session.getAttribute("email");
            String contactNumber = (String) session.getAttribute("contactNumber");
            String icNumber = (String) session.getAttribute("icNumber");
            String pictureName = (String) session.getAttribute("uploadedPictureUUID");
            System.out.println("contactNumber" + contactNumber);
            if (pictureName.equals("null")) {
                pictureName = null;
            }
            
            try {
                conn = DriverManager.getConnection(host, user, password);
                String query = "UPDATE " + tableName + " SET USERNAME = ?, ADDRESS = ?, CITY = ?, STATE = ?, CONTACTNO = ?, EMAIL = ?, PIC = ?, IC = ? WHERE USERID = ?";
                prepareStmt = conn.prepareStatement(query);
               
                long parsedContactNo = Long.parseLong(contactNumber);
                System.out.println("parsedContactNo" + parsedContactNo);
                long parsedIC = Long.parseLong(icNumber);
                prepareStmt.setString(1, username);
                prepareStmt.setString(2, address);
                prepareStmt.setString(3, city);
                prepareStmt.setString(4, state);
                prepareStmt.setLong(5, parsedContactNo);
                prepareStmt.setString(6, email);
                prepareStmt.setString(7, pictureName);
                prepareStmt.setLong(8, parsedIC);
                prepareStmt.setString(9, userID);

                int rowsUpdated = prepareStmt.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("User details updated successfully for user ID: " + userID);
                    return true;
                } else {
                    System.out.println("Fail modify user.");
                    return false;
                }
            } catch (SQLException e) {
                e.printStackTrace();
                System.out.println("SQL Error: " + e.getMessage());
                return false;
            } finally {
                closeResources();
            }
        } else {
            System.out.println("No user found with the user ID: " + userID);
            return false;
        }
    }

    public boolean updateGoogleUser(HttpServletRequest request, String action) {
        HttpSession session = request.getSession();
        String userID = "";
        
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("UserID")) {
                    userID = cookie.getValue();
                    break;
                }
            }
        }
        
        if (userID != null) {
            String passw = (String) session.getAttribute("hashedpassword");
            String address = (String) session.getAttribute("address");
            String city = (String) session.getAttribute("city");
            String state = (String) session.getAttribute("state");
            String contactNumber = (String) session.getAttribute("contNo");
            String icNumber = (String) session.getAttribute("icNum");
            String pictureName = (String) session.getAttribute("uploadedPictureUUID");
            
            try {
                conn = DriverManager.getConnection(host, user, password);
                String query = "UPDATE " + tableName + " SET PASSWORD = ?, ADDRESS = ?, CITY = ?, STATE = ?, CONTACTNO = ?, PIC = ?, IC = ? WHERE USERID = ?";
                prepareStmt = conn.prepareStatement(query);
               
                long parsedContactNo = Long.parseLong(contactNumber);
                System.out.println("parsedContactNo" + parsedContactNo);
                long parsedIC = Long.parseLong(icNumber);
                
                prepareStmt.setString(1, passw);
                prepareStmt.setString(2, address);
                prepareStmt.setString(3, city);
                prepareStmt.setString(4, state);
                prepareStmt.setLong(5, parsedContactNo);
                prepareStmt.setString(6, pictureName);
                prepareStmt.setLong(7, parsedIC);
                prepareStmt.setString(8, userID);

                int rowsUpdated = prepareStmt.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("Google User details updated successfully for user ID: " + userID);
                    return true;
                } else {
                    System.out.println("Fail modify user.");
                    return false;
                }
            } catch (SQLException e) {
                e.printStackTrace();
                System.out.println("SQL Error: " + e.getMessage());
                return false;
            } finally {
                closeResources();
            }
        } else {
            System.out.println("No user found with the user ID: " + userID);
            return false;
        }
    }

    public boolean updatePassword(HttpServletRequest request, String hashedPassword) {
        String userID = "";
        
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("UserID")) {
                    userID = cookie.getValue();
                    break;
                }
            }
        }

        if (userID != null) {

            try {
                conn = DriverManager.getConnection(host, user, password);
                String query = "UPDATE " + tableName + " SET PASSWORD = ? WHERE USERID = ?";
                prepareStmt = conn.prepareStatement(query);

                prepareStmt.setString(1, hashedPassword);
                prepareStmt.setString(2, userID);

                int rowsUpdated = prepareStmt.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("User password updated successfully for user ID: " + userID);
                    return true;
                } else {
                    System.out.println("Fail update password.");
                    return false;
                }
            } catch (SQLException e) {
                e.printStackTrace();
                System.out.println("SQL Error: " + e.getMessage());
                return false;
            } finally {
                closeResources();
            }
        } else {
            System.out.println("No user found with the user ID: " + userID);
            return false;
        }
    }
    
    public UserStaff getRecordBasedOnID(String userID) {
        String queryStr = "SELECT * FROM " + tableName + " WHERE USERID = ?";
        UserStaff userDetail = null;
        try {
            conn = DriverManager.getConnection(host, user, password);//add new
            prepareStmt = conn.prepareStatement(queryStr);
            prepareStmt.setString(1, userID);
            ResultSet rs = prepareStmt.executeQuery();

            if (rs.next()) {
                userDetail = new UserStaff(
                    rs.getString("USERID"),
                    rs.getString("USERNAME"),
                    rs.getString("PASSWORD"),
                    rs.getString("ADDRESS"),
                    rs.getString("CITY"),
                    rs.getString("STATE"),
                    rs.getLong("CONTACTNO"),
                    rs.getString("EMAIL"),
                    rs.getString("PIC"),
                    rs.getDate("REGISTERDATE"),
                    rs.getLong("IC"),
                    rs.getString("POSITION"),
                    rs.getString("STATUS")
                );
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
        } finally {
            closeResources();
        }
        return userDetail;
    }

    private void getAllRecords() {
        userList = new ArrayList<>();
        String queryStr = "SELECT * FROM " + tableName;
        try {
            stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(queryStr);
            System.out.println("TESTINGABC");
            while (rs.next()) {
                UserStaff ur = new UserStaff(
                    rs.getString("USERID"),
                    rs.getString("USERNAME"),
                    rs.getString("PASSWORD"),
                    rs.getString("ADDRESS"),
                    rs.getString("CITY"),
                    rs.getString("STATE"),
                    rs.getLong("CONTACTNO"),
                    rs.getString("EMAIL"),
                    rs.getString("PIC"),
                    rs.getDate("REGISTERDATE"),
                    rs.getLong("IC"),
                    rs.getString("POSITION"),
                    rs.getString("STATUS")
                );
                userList.add(ur);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("SQL Error: " + ex.getMessage());
        } finally {
            closeResources();
        }
    }
    
    private void createConnection(){
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
            conn = DriverManager.getConnection(host, user, password);
        } catch (Exception ex) {
            ex.getMessage();
        }
    }

    private void closeResources() {
        try {
            if (stmt != null) {
                stmt.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("Error closing resources: " + ex.getMessage());
        }
    }
    
    public void updatePassword(String hashedPassword, HttpServletRequest request) {
        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");

        if (email != null) {
            String query = "UPDATE " + tableName + " SET PASSWORD = ? WHERE EMAIL = ?";
            try {
                conn = DriverManager.getConnection(host, user, password);
                prepareStmt = conn.prepareStatement(query);
                prepareStmt.setString(1, hashedPassword);
                prepareStmt.setString(2, email);

                int rowsUpdated = prepareStmt.executeUpdate();
                if (rowsUpdated > 0) {
                    System.out.println("Password updated successfully for email: " + email);
                } else {
                    System.out.println("No user found with the email: " + email);
                }
            } catch (SQLException e) {
                e.printStackTrace();
                System.out.println("SQL Error: " + e.getMessage());
            } finally {
                closeResources();
            }
        } else {
            System.out.println("No email found in the session.");
        }
    }

    public void deleteRow(String id) {
        try {
            conn = DriverManager.getConnection(host, user, password);

            // Delete records from PAYMENT table
            String deletePaymentQuery = "DELETE FROM PAYMENT WHERE ORDERID IN (SELECT ORDERID FROM ORDERTABLE WHERE USERID = ?)";
            prepareStmt = conn.prepareStatement(deletePaymentQuery);
            prepareStmt.setString(1, id);
            while (true) {
                int rowsAffected = prepareStmt.executeUpdate();
                if (rowsAffected <= 0) {
                    break;  // Break out of the loop when no more rows are affected
                }
            }

            // Delete records from ORDERLIST table
            String deleteOrderListQuery = "DELETE FROM ORDERLIST WHERE ORDERID IN (SELECT ORDERID FROM ORDERTABLE WHERE USERID = ?)";
            prepareStmt = conn.prepareStatement(deleteOrderListQuery);
            prepareStmt.setString(1, id);
            while (true) {
                int rowsAffected = prepareStmt.executeUpdate();
                if (rowsAffected <= 0) {
                    break;  // Break out of the loop when no more rows are affected
                }
            }
            
            // Delete records from RATING
            String deleteRatingQuery = "DELETE FROM RATING WHERE USERID = ?";
            prepareStmt = conn.prepareStatement(deleteRatingQuery);
            prepareStmt.setString(1, id);
            while (true) {
                int rowsAffected = prepareStmt.executeUpdate();
                if (rowsAffected <= 0) {
                    break;  // Break out of the loop when no more rows are affected
                }
            }

            // Delete records from ORDERTABLE
            String deleteOrderQuery = "DELETE FROM ORDERTABLE WHERE USERID = ?";
            prepareStmt = conn.prepareStatement(deleteOrderQuery);
            prepareStmt.setString(1, id);
            prepareStmt.executeUpdate();



            // Finally, delete the customer record from CUSTSTAFF
            String deleteQuery = "DELETE FROM CUSTSTAFF WHERE USERID = ?";
            prepareStmt = conn.prepareStatement(deleteQuery);
            prepareStmt.setString(1, id);
            int rowsAffected = prepareStmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Customer with ID " + id + " deleted successfully.");
            } else {
                System.out.println("No rows found with ID " + id + ". Nothing deleted.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("SQL Error: " + e.getMessage());
        } finally {
            closeResources();
        }
    }
}

