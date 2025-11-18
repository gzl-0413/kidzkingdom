/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import com.google.gson.Gson;
import da.UserStaffDA;
import domain.UserStaff;
import java.io.BufferedReader;
import java.io.File;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import static java.lang.System.out;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.Part;

@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
@WebServlet(urlPatterns = {"/customer/maintainUserStaff", "/staff/maintainUserStaff"})
public class MaintainUserStaffControl extends HttpServlet{

    private UserStaffDA userDA;
    private ArrayList<UserStaff> userList;

    public MaintainUserStaffControl() {
        userDA = new UserStaffDA();
        userList = new ArrayList<>();
        userList = userDA.getUserList();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String realPath = getServletContext().getRealPath("");

        for (int i = 0; i < 2; i++) {
            File currentDirectory = new File(realPath);
            File parentDirectory = currentDirectory.getParentFile();
            realPath = parentDirectory.getAbsolutePath();
        }
        
        String action = request.getParameter("action");
        if (action != null && action.equals("resendOTP")) {
            HttpSession session = request.getSession();
            String email = (String) session.getAttribute("email");

            if (email != null && !email.isEmpty()) {
                sendOTP(email, realPath, request, response);
            } else {
                System.out.println("Email not found in session.");
            }
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        System.out.println("Action: " + action);

        if (action.equals("verifyOTP") || action.equals("STAFFverifyOTP") || action.equals("ManagerverifyOTP") || action.equals("managerModifyStaffOTP")) {
            verifyOTP(request, response, action);
        } else if (action.equals("verifyPASS")) {
            verifyPassword(request, response);
        } else if (action.equals("STAFFverifyPASS")) {
            staffVerifyPassword(request, response);
        } else if (action.equals("updatePASScust") || action.equals("updatePASSstaff")) {
            updateVerifyPassword(request, response, action);
        } else if (action.equals("forgetPASS") || action.equals("STAFFforgetPASS")) {
            String realPath = getServletContext().getRealPath("");

            for (int i = 0; i < 2; i++) {
                File currentDirectory = new File(realPath);
                File parentDirectory = currentDirectory.getParentFile();
                realPath = parentDirectory.getAbsolutePath();
            }
            
            String email = request.getParameter("email");
            verifyForgetPass(email, realPath, request, response, action);
        } else if (action.equals("verifyREGISTER")){
            String realPath = getServletContext().getRealPath("");

            for (int i = 0; i < 2; i++) {
                File currentDirectory = new File(realPath);
                File parentDirectory = currentDirectory.getParentFile();
                realPath = parentDirectory.getAbsolutePath();
            }

            String uploadPath = realPath + "\\web\\image";
            System.out.println("uploadPath:" + uploadPath);

            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdir();
            }

            Part imagePart = request.getPart("picture");
            String pictureName = null;
            
            if (imagePart != null && imagePart.getSize() > 0) {
                System.out.println("imagePart:" + imagePart);

                String extension = extractFileExtension(imagePart);
                pictureName = UUID.randomUUID().toString() + extension;
                System.out.println("pictureName:" + pictureName);

                try {
                    saveFile(imagePart, uploadPath, pictureName);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("NoimagePart:" + imagePart);
            }

            HttpSession session = request.getSession();
            session.setAttribute("uploadedPictureUUID", pictureName);

            processRequest(realPath, request, response, action);
        } else if (action.equals("verifyPROFILE") || action.equals("STAFFverifyPROFILE") || action.equals("managerModifyCust") || action.equals("managerModifyStaff")) {
            Part ProfileImagePart = request.getPart("profileImage");
            String fileName = ProfileImagePart.getSubmittedFileName();
            System.out.println("fileName" + fileName);
            if (!"".equals(fileName)) {
                //modify profile with upload pic
                HttpSession session = request.getSession();
                session.setAttribute("isModifyProfile", "true");

                String realPath = getServletContext().getRealPath("");

                for (int i = 0; i < 2; i++) {
                    File currentDirectory = new File(realPath);
                    File parentDirectory = currentDirectory.getParentFile();
                    realPath = parentDirectory.getAbsolutePath();
                }

                String uploadPath = realPath + "\\web\\image";
                System.out.println("uploadPath:" + uploadPath);

                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdir();
                }

                Part imagePart = request.getPart("profileImage");
                System.out.println("imagePart:" + imagePart);
                String pictureName = null;
                
                if (imagePart != null && imagePart.getSize() > 0) {
                    String extension = extractFileExtension(imagePart);
                    pictureName = UUID.randomUUID().toString() + extension;
                    System.out.println("pictureName:" + pictureName);
                    session.setAttribute("uploadedPictureUUID", pictureName);

                    try {
                        saveFile(imagePart, uploadPath, pictureName);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    session.setAttribute("uploadedPictureUUID", pictureName);
                }
                
                processRequest(realPath, request, response, action);
            } else if ("".equals(fileName)) {
                //modify profile without upload pic
                String realPath = getServletContext().getRealPath("");

                for (int i = 0; i < 2; i++) {
                    File currentDirectory = new File(realPath);
                    File parentDirectory = currentDirectory.getParentFile();
                    realPath = parentDirectory.getAbsolutePath();
                }
                    HttpSession session = request.getSession();
                    String userPic = request.getParameter("userPic");
                    session.setAttribute("isModifyProfile", "true");
                    session.setAttribute("uploadedPictureUUID", userPic);
                    processRequest(realPath, request, response, action);
            }
        } else if (action.equals("deleteCust")) {
            String custID = request.getParameter("custID");
            UserStaffDA da = new UserStaffDA();
            da.deleteRow(custID);
            response.getWriter().write("Selected user delete successfully.");
        } else if (action.equals("userLogin")) {
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            System.out.println("username" + username);
            System.out.println("password" + password);
            MaintainUserStaffControl maintainUserControl = new MaintainUserStaffControl();
            maintainUserControl.verifyUserLogin(username, password, request, response);
        }
    }
    
    protected void processRequest(String realPath, HttpServletRequest request, HttpServletResponse response, String action) throws ServletException, IOException {
        HttpSession session = request.getSession();
        String isModifyProfile = (String) session.getAttribute("isModifyProfile");
        if (action.equals("managerModifyCust") || action.equals("managerModifyStaff")) {
            String userID = request.getParameter("userID");
            String custName = request.getParameter("custName");
            String custAddress = request.getParameter("custAddress");
            String custCity = request.getParameter("custCity");
            String custState = request.getParameter("custState");
            String custOriEmail = request.getParameter("custOriEmail");
            String custEmail = request.getParameter("custEmail");
            String custContact = request.getParameter("custContact");
            String custIC = request.getParameter("custIC");
            String pictureName = (String) session.getAttribute("uploadedPictureUUID");
            
            List<String> errorMessages = validationManagerModify(request, userID, custName, custAddress, custCity, custState, custEmail, custContact, custIC, pictureName);
                try {
                    if (errorMessages.isEmpty()) {
                        session.setAttribute("userID", userID);
                        session.setAttribute("username", custName);
                        session.setAttribute("address", custAddress);
                        session.setAttribute("city", custCity);
                        session.setAttribute("state", custState);
                        session.setAttribute("email", custEmail);
                        session.setAttribute("contactNumber", custContact);
                        session.setAttribute("icNumber", custIC);
                        // No validation errors
                        if (custOriEmail.equals(custEmail)) {
                            //manage modify customer or staff without changing email
                            UserStaffDA userStaffDa = new UserStaffDA();
                            boolean successModify = userStaffDa.updateUser(request, action);
                            if (successModify) {
                                session.invalidate();
                                if (action.equals("managerModifyCust")) {
                                    String alertMessage = "Selected customer successfully modified!";
                                    request.setAttribute("alertMessage", alertMessage);
                                    request.getRequestDispatcher("customer_edit.jsp?id=" + userID).forward(request, response);
                                } else if (action.equals("managerModifyStaff")) {
                                    String alertMessage = "Selected staff successfully modified!";
                                    request.setAttribute("alertMessage", alertMessage);
                                    RequestDispatcher dispatcher = request.getRequestDispatcher("staff_edit.jsp?id=" + userID);
                                    dispatcher.forward(request, response);
                                }
                                return;
                            }
                        } else {
                            //manage modify staff with changing email
                            session.setAttribute("email", custEmail);
                            sendOTPManagerModify(custEmail, realPath, request, response);
                            return;
                        }
                    }

                    // Validation errors occurred or redirection happened before
                    // Set error messages as request attribute and forward to the JSP page
                    request.setAttribute("errorMessages", errorMessages);
                    if ("true".equals(isModifyProfile)) {
                        // Redirect to profile page if modifying and validation failed
                        if (action.equals("managerModifyCust")) {
                            request.getRequestDispatcher("customer_edit.jsp?id=" + userID).forward(request, response);
                        } else if (action.equals("managerModifyStaff")) {
                            request.getRequestDispatcher("staff_edit.jsp?id=" + userID).forward(request, response);
                        }
                    }
                } catch (IOException | ServletException e) {
                    e.printStackTrace();
                }
        } else {
            try {
                String username = request.getParameter("username");
                String address = request.getParameter("address");
                String city = request.getParameter("city");
                String state = request.getParameter("state");
                String originalEmail = request.getParameter("userEmail");
                String email = request.getParameter("email");
                String contactNumber = request.getParameter("contNo");
                String icNumber = request.getParameter("icNum");
                String pictureName = (String) session.getAttribute("uploadedPictureUUID");

                List<String> errorMessages = validationUserRegister(request, username, address, city, state, email, contactNumber, icNumber, pictureName);
                String positionAction = request.getParameter("position");
                if (errorMessages.isEmpty()) {
                    // No validation errors
                    if (!"empty".equals(originalEmail) && !email.isEmpty() && originalEmail.equals(email)) {
                        //modify profile
                        session.setAttribute("username", username);
                        session.setAttribute("address", address);
                        session.setAttribute("city", city);
                        session.setAttribute("state", state);
                        session.setAttribute("email", email);
                        session.setAttribute("contactNumber", contactNumber);
                        session.setAttribute("icNumber", icNumber);

                        UserStaffDA userStaffDa = new UserStaffDA();
                        boolean successModify = userStaffDa.updateUser(request, action);
                        if (successModify) {
                            String alertMessage = "Profile successfully modified!";
                            request.setAttribute("alertMessage", alertMessage);
                            
                            session.removeAttribute("username");
                            session.removeAttribute("address");
                            session.removeAttribute("city");
                            session.removeAttribute("state");
                            session.removeAttribute("email");
                            session.removeAttribute("contactNumber");
                            session.removeAttribute("icNumber");
                            
                            if (action.equals("STAFFverifyPROFILE")) {
                                RequestDispatcher dispatcher = request.getRequestDispatcher("staff_profile.jsp");
                                dispatcher.forward(request, response);
                            } else if (action.equals("verifyPROFILE")) {
                                RequestDispatcher dispatcher = request.getRequestDispatcher("customer_profile.jsp");
                                dispatcher.forward(request, response);
                            }
                            return;
                        }
                    } else if (positionAction.equals("managerAddcust") || positionAction.equals("managerAddstaff")) {
                        //manager add customer/staff
                        session.setAttribute("username", username);
                        session.setAttribute("address", address);
                        session.setAttribute("city", city);
                        session.setAttribute("state", state);
                        session.setAttribute("email", email);
                        session.setAttribute("contactNumber", contactNumber);
                        session.setAttribute("icNumber", icNumber);
                        session.setAttribute("adminTask", "managerAdd");
                        if (positionAction.equals("managerAddcust")) {
                            session.setAttribute("position", "Customer");
                        } else if (positionAction.equals("managerAddstaff")) {
                            session.setAttribute("position", "Staff");
                        }
                        managerSendOTP(email, realPath, request, response);
                        return;
                    } else {
                        //register
                        session.setAttribute("username", username);
                        session.setAttribute("address", address);
                        session.setAttribute("city", city);
                        session.setAttribute("state", state);
                        session.setAttribute("email", email);
                        session.setAttribute("contactNumber", contactNumber);
                        session.setAttribute("icNumber", icNumber);

                        sendOTP(email, realPath, request, response);
                        return;
                    }
                } else {
                    // Validation errors occurred or redirection happened before
                    // Set error messages as request attribute and forward to the JSP page
                    request.setAttribute("errorMessages", errorMessages);
                    if ("true".equals(isModifyProfile)) {
                        // Redirect to profile page if modifying and validation failed
                        if (action.equals("STAFFverifyPROFILE")) {
                            request.getRequestDispatcher("staff_profile.jsp").forward(request, response);
                        } else if (action.equals("verifyPROFILE")) {
                            request.getRequestDispatcher("customer_profile.jsp").forward(request, response);
                        }
                    } else {
                        // Redirect to registration page if registering and validation failed
                        if (positionAction.equals("managerAddcust")) {
                            request.getRequestDispatcher("manager_add_customer.jsp").forward(request, response);
                        } else if (positionAction.equals("managerAddstaff")) {
                            request.getRequestDispatcher("manager_add_staff.jsp").forward(request, response);
                        } else {
                            request.getRequestDispatcher("register.jsp").forward(request, response);
                        }
                    }
                }
            } catch (IOException | ServletException e) {
                e.printStackTrace();
            }
        }
    }

    public UserStaff selectRecord(String userID) {
        return userDA.getRecordBasedOnID(userID);
    }

    public void sendOTP(String email, String realPath, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        SendEmail sm = new SendEmail();
        String code = sm.getPTO();
        boolean test = sm.sendEmail(email, code, realPath, request, response);

        if (test) {
            HttpSession session = request.getSession();
            session.setAttribute("otpStartTime", System.currentTimeMillis());
            session.setAttribute("otp", code);
            try {
                response.sendRedirect("oneTimePassword.jsp");
            } catch (IOException e) {
                System.out.println("Failed to redirect to oneTimePassword.jsp: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Failed to send OTP to " + email);
        }
    }
    
    public void managerSendOTP(String email, String realPath, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        SendEmail sm = new SendEmail();
        String code = sm.getPTO();
        boolean test = sm.sendEmail(email, code, realPath, request, response);

        if (test) {
            HttpSession session = request.getSession();
            session.setAttribute("otpStartTime", System.currentTimeMillis());
            session.setAttribute("otp", code);
            try {
                response.sendRedirect("staff_managerAddCustomerOTP.jsp");
            } catch (IOException e) {
                System.out.println("Failed to redirect to oneTimePassword.jsp: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Failed to send OTP to " + email);
        }
    }

    public void sendOTPManagerModify(String email, String realPath, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        SendEmail sm = new SendEmail();
        String code = sm.getPTO();
        boolean test = sm.sendEmail(email, code, realPath, request, response);

        if (test) {
            HttpSession session = request.getSession();
            session.setAttribute("otpStartTime", System.currentTimeMillis());
            session.setAttribute("otp", code);
            try {
                response.sendRedirect("manager_edit_staff_OTP.jsp");
            } catch (IOException e) {
                System.out.println("Failed to redirect to oneTimePassword.jsp: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("Failed to send OTP to " + email);
        }
    }

    
    public void verifyOTP(HttpServletRequest request, HttpServletResponse response, String action) throws IOException, ServletException {
        String otp = request.getParameter("otp1") +
                     request.getParameter("otp2") +
                     request.getParameter("otp3") +
                     request.getParameter("otp4") +
                     request.getParameter("otp5") +
                     request.getParameter("otp6");

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("email");
        String generatedOTP = (String) session.getAttribute("otp");
        long otpStartTime = (Long) session.getAttribute("otpStartTime");

        long currentTime = System.currentTimeMillis();
        long elapsedTime = currentTime - otpStartTime;
        long remainingTime = 5 * 60 * 1000 - elapsedTime;

        System.out.println("Remaining time for OTP validity: " + (remainingTime / 1000) + " seconds");
        String isModifyProfile = (String) session.getAttribute("isModifyProfile");
        UserStaffDA userStaffDa = new UserStaffDA();
        System.out.println("isModifyProfile" + isModifyProfile);
        if (isModifyProfile == null) {
            if (remainingTime <= 0) {
                session.setAttribute("otp", null);
                response.sendRedirect("oneTimePassword.jsp?error=1");
            } else if (action.equals("STAFFverifyOTP") || action.equals("verifyOTP")) {
                if (otp.equals(generatedOTP)) {
                    System.out.println("OTP Match");
                    if (action.equals("STAFFverifyOTP")) {
                        response.sendRedirect("staff_set_password.jsp");
                    } else {
                        response.sendRedirect("customer_set_password.jsp");
                    }
                } else {
                    response.sendRedirect("oneTimePassword.jsp?error=2&remainingTime=" + remainingTime);
                }
            } else if (action.equals("ManagerverifyOTP")) {
                if (otp.equals(generatedOTP)) {
                    System.out.println("OTP Match");
                    boolean successRegister = userStaffDa.managerAddCustStaff(request, response);
                    if (successRegister) {
                        try {
                            String position = (String) session.getAttribute("position");
                            if (position.equals("Staff")) {
                                session.invalidate();
                                String alertMessage = "Staff successfully added!";
                                request.setAttribute("alertMessage", alertMessage);
                                RequestDispatcher dispatcher = request.getRequestDispatcher("manager_staff.jsp");
                                dispatcher.forward(request, response);
                            } else if (position.equals("Customer")) {
                                session.invalidate();
                                String alertMessage = "Customer successfully added!";
                                request.setAttribute("alertMessage", alertMessage);
                                RequestDispatcher dispatcher = request.getRequestDispatcher("staff_customer.jsp");
                                dispatcher.forward(request, response);
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    response.sendRedirect("oneTimePassword.jsp?error=2&remainingTime=" + remainingTime);
                }
            }
        } else if (action.equals("managerModifyStaffOTP")) {
            System.out.println("OTP MATCH");
            System.out.println("OTP " + otp);
            System.out.println("generatedOTP " + generatedOTP);
            if (otp.equals(generatedOTP)) {
                System.out.println("OTP Match");
                boolean successUpdate = userStaffDa.updateUser(request, action);
                if (successUpdate) {
                    try {
                        session.invalidate();
                        response.sendRedirect("manager_staff.jsp");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else {
                response.sendRedirect("manager_edit_staff_OTP.jsp?error=2&remainingTime=" + remainingTime);
            }
        } else {
            if (remainingTime <= 0) {
                session.setAttribute("otp", null);
                response.sendRedirect("oneTimePassword.jsp?error=1");
            } else {
                if (otp.equals(generatedOTP)) {
                    System.out.println("OTP Match");

                    boolean successModify = userStaffDa.updateUser(request, action);
                    if (successModify) {
                        try {
                            session.removeAttribute("username");
                            session.removeAttribute("address");
                            session.removeAttribute("city");
                            session.removeAttribute("state");
                            session.removeAttribute("email");
                            session.removeAttribute("contactNumber");
                            session.removeAttribute("icNumber");
                            
                            response.sendRedirect("customer_profile.jsp");
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                } else {
                    response.sendRedirect("oneTimePassword.jsp?error=2&remainingTime=" + remainingTime);
                }
            }  
        }
    }
    
    
    public void verifyPassword(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        boolean isValid = true;
        StringBuilder errorMessage = new StringBuilder();

        String password = request.getParameter("password");
        String Cpassword = request.getParameter("Cpassword");
        if (password.length() < 8) {
            errorMessage.append("Password must be at least 8 characters long.\n");
            isValid = false;
        }

        if (!password.matches(".*[a-z].*")) {
            errorMessage.append("Password must contain at least 1 lowercase letter.\n");
            isValid = false;
        }

        if (!password.matches(".*[A-Z].*")) {
            errorMessage.append("Password must contain at least 1 uppercase letter.\n");
            isValid = false;
        }

        if (!password.matches(".*\\d.*")) {
            errorMessage.append("Password must contain at least 1 digit.\n");
            isValid = false;
        }

        Pattern pattern = Pattern.compile("[^a-zA-Z0-9]");
        Matcher matcher = pattern.matcher(password);
        if (!matcher.find()) {
            errorMessage.append("Password must contain at least 1 symbol.\n");
            isValid = false;
        }

        if (!password.equals(Cpassword)) {
            errorMessage.append("Passwords do not match.\n");
            isValid = false;
        }

        if (isValid) {
            System.out.println("Password is valid.");
            PasswordEncryption pe = new PasswordEncryption();
            String hashedPassword = pe.hashPassword(password);
            System.out.println(hashedPassword);

            HttpSession session = request.getSession();
            session.setAttribute("hashedPassword", hashedPassword);
            UserStaffDA userStaffDa = new UserStaffDA();
            
            String task = (String) session.getAttribute("task");
            if ("forgetPASS".equals(task)) {
                userStaffDa.updatePassword(hashedPassword, request);
                try {
                    response.sendRedirect("customer_login.jsp");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if ("changePass".equals(task)) {
                String cPass = (String) session.getAttribute("cPass");
                if (!cPass.equals(password)) {
                    userStaffDa.updatePassword(hashedPassword, request);
                    try {
                        String alertMessage = "Password change successfully!";
                        request.setAttribute("alertMessage", alertMessage);
                        RequestDispatcher dispatcher = request.getRequestDispatcher("customer_profile.jsp");
                        dispatcher.forward(request, response);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    errorMessage.append("The new password is same as the current password. \nPlease change another password.\n");
                    request.setAttribute("errorMessage", errorMessage.toString());
                    RequestDispatcher dispatcher = request.getRequestDispatcher("customer_set_password.jsp");
                    dispatcher.forward(request, response);
                }
            } else {
                boolean successRegister = userStaffDa.insertRecord(request, response);
                if (successRegister) {
                    try {
                        session.invalidate();
                        logout(request, response);
                        response.sendRedirect("customer_login.jsp");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        } else {
            request.setAttribute("errorMessage", errorMessage.toString());
            RequestDispatcher dispatcher = request.getRequestDispatcher("customer_set_password.jsp");
            dispatcher.forward(request, response);
        }
    }
    
    public void staffVerifyPassword(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        boolean isValid = true;
        StringBuilder errorMessage = new StringBuilder();

        String password = request.getParameter("password");
        String Cpassword = request.getParameter("Cpassword");
        if (password.length() < 8) {
            errorMessage.append("Password must be at least 8 characters long.\n");
            isValid = false;
        }

        if (!password.matches(".*[a-z].*")) {
            errorMessage.append("Password must contain at least 1 lowercase letter.\n");
            isValid = false;
        }

        if (!password.matches(".*[A-Z].*")) {
            errorMessage.append("Password must contain at least 1 uppercase letter.\n");
            isValid = false;
        }

        if (!password.matches(".*\\d.*")) {
            errorMessage.append("Password must contain at least 1 digit.\n");
            isValid = false;
        }

        Pattern pattern = Pattern.compile("[^a-zA-Z0-9]");
        Matcher matcher = pattern.matcher(password);
        if (!matcher.find()) {
            errorMessage.append("Password must contain at least 1 symbol.\n");
            isValid = false;
        }

        if (!password.equals(Cpassword)) {
            errorMessage.append("Passwords do not match.\n");
            isValid = false;
        }

        if (isValid) {
            System.out.println("Password is valid - staff.");
            PasswordEncryption pe = new PasswordEncryption();
            String hashedPassword = pe.hashPassword(password);
            System.out.println(hashedPassword);

            HttpSession session = request.getSession();
            session.setAttribute("hashedPassword", hashedPassword);
            UserStaffDA userStaffDa = new UserStaffDA();
            
            String task = (String) session.getAttribute("task");
            if ("forgetPASS".equals(task)) {
                userStaffDa.updatePassword(hashedPassword, request);
                try {
                    response.sendRedirect("staff_login.jsp");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else if ("changePass".equals(task)) {
                String cPass = (String) session.getAttribute("cPass");
                if (!cPass.equals(password)) {
                    userStaffDa.updatePassword(hashedPassword, request);
                    try {
                        String alertMessage = "Password change successfully!";
                        request.setAttribute("alertMessage", alertMessage);
                        RequestDispatcher dispatcher = request.getRequestDispatcher("staff_profile.jsp");
                        dispatcher.forward(request, response);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    errorMessage.append("The new password is same as the current password. \nPlease change another password.\n");
                    request.setAttribute("errorMessage", errorMessage.toString());
                    RequestDispatcher dispatcher = request.getRequestDispatcher("staff_set_password.jsp");
                    dispatcher.forward(request, response);
                }
            } else {
                boolean successRegister = userStaffDa.insertRecord(request, response);
                if (successRegister) {
                    try {
                        session.invalidate();
                        logout(request, response);
                        response.sendRedirect("staff_login.jsp");
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        } else {
            request.setAttribute("errorMessage", errorMessage.toString());
            RequestDispatcher dispatcher = request.getRequestDispatcher("staff_set_password.jsp");
            dispatcher.forward(request, response);
        }
    }

    public void updateVerifyPassword(HttpServletRequest request, HttpServletResponse response, String action) throws IOException, ServletException {
        boolean isValid = true;
        StringBuilder errorMessage = new StringBuilder();

        String password = request.getParameter("password");
        String Cpassword = request.getParameter("Cpassword");
        if (password.length() < 8) {
            errorMessage.append("Password must be at least 8 characters long.\n");
            isValid = false;
        }

        if (!password.matches(".*[a-z].*")) {
            errorMessage.append("Password must contain at least 1 lowercase letter.\n");
            isValid = false;
        }

        if (!password.matches(".*[A-Z].*")) {
            errorMessage.append("Password must contain at least 1 uppercase letter.\n");
            isValid = false;
        }

        if (!password.matches(".*\\d.*")) {
            errorMessage.append("Password must contain at least 1 digit.\n");
            isValid = false;
        }

        Pattern pattern = Pattern.compile("[^a-zA-Z0-9]");
        Matcher matcher = pattern.matcher(password);
        if (!matcher.find()) {
            errorMessage.append("Password must contain at least 1 symbol.\n");
            isValid = false;
        }

        if (!password.equals(Cpassword)) {
            errorMessage.append("Passwords do not match.\n");
            isValid = false;
        }

        if (isValid) {
            PasswordEncryption pe = new PasswordEncryption();
            String hashedPassword = pe.hashPassword(password);
            System.out.println(hashedPassword);

            UserStaffDA userStaffDa = new UserStaffDA();
            boolean successUpdatePass = userStaffDa.updatePassword(request, hashedPassword);
            if (successUpdatePass) {
                String alertMessage = "Password update successfully!";
                if (action.equals("updatePASScust")) {
                    request.setAttribute("alertMessage", alertMessage);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("customer_profile.jsp");
                    dispatcher.forward(request, response);
                } else if (action.equals("updatePASSstaff")) {
                    request.setAttribute("alertMessage", alertMessage);
                    RequestDispatcher dispatcher = request.getRequestDispatcher("staff_profile.jsp");
                    dispatcher.forward(request, response);
                }
            }
        } else {
            if (action.equals("updatePASScust")) {
                request.setAttribute("errorMessage", errorMessage.toString());
                RequestDispatcher dispatcher = request.getRequestDispatcher("customer_updatePassword.jsp");
                dispatcher.forward(request, response);
            } else if (action.equals("updatePASSstaff")) {
                request.setAttribute("errorMessage", errorMessage.toString());
                RequestDispatcher dispatcher = request.getRequestDispatcher("staff_updatePassword.jsp");
                dispatcher.forward(request, response);
            }
        }
    }
    
    private void saveFile(Part part, String filePath, String fileName) throws IOException {
        try (InputStream inputStream = part.getInputStream()) {
            Files.copy(inputStream, Paths.get(filePath, fileName), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    private String extractFileExtension(Part part) {
        String fileName = part.getSubmittedFileName();
        return fileName.substring(fileName.lastIndexOf('.'));
    }

    public List<String> validationUserRegister(HttpServletRequest request, String username, String address, String city, String state, String email, String contactNumber, String icNumber, String picturePath) {
        List<String> errorMessages = new ArrayList<>();

        if (email == null || !email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
            errorMessages.add("Invalid email format.");
        }

        if (contactNumber == null || !contactNumber.matches("\\d{10,11}")) {
            errorMessages.add("Invalid contact number format.");
            System.out.println("contactNumber" + contactNumber);
            System.out.println("here1" + errorMessages);
        }

        if (icNumber == null || !icNumber.matches("\\d{12}") || !icNumber.matches("[0-9]+")) {
            errorMessages.add("Invalid IC number format.");
        }

        HttpSession session = request.getSession();
        String isModifyProfile = (String) session.getAttribute("isModifyProfile");
        Cookie[] cookies = request.getCookies();
        String userID = "";
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("UserID")) {
                    userID = cookie.getValue();
                    break;
                }
            }
        }

        if (!"true".equals(isModifyProfile)) {
            for (UserStaff user : userList) {
                Long userIC = user.getIcNumber(); 
                long icNumberValue = Long.parseLong(icNumber);
                if (userIC  == icNumberValue) {
                    errorMessages.add("IC number already exists.");
                }

                if (user.getUsername().equals(username)) {
                    errorMessages.add("Username already exists.");
                }

                if (user.getEmail().equals(email)) {
                    System.out.println(user.getEmail() + "vs" + email);
                    errorMessages.add("Email already exists.");
                }
            }
        } else if ("true".equals(isModifyProfile)) {
            if (userID != null) {
                for (UserStaff user : userList) {
                    if (!user.getUserID().equals(userID)) {
                        Long userIC = user.getIcNumber(); 
                        long icNumberValue = Long.parseLong(icNumber);
                        if (userIC  == icNumberValue) {
                            errorMessages.add("IC number already exists.");
                        }

                        if (user.getUsername().equals(username)) {
                            errorMessages.add("Username already exists.");
                        }

                        if (user.getEmail().equals(email)) {
                            errorMessages.add("Email already exists.");
                        }
                    }
                }
            } else {
                errorMessages.add("User ID not found in the cookie.");
            }
        }
        System.out.println("here" + errorMessages);
        return errorMessages;
    }

    public List<String> validationManagerModify(HttpServletRequest request, String userID, String username, String address, String city, String state, String email, String contactNumber, String icNumber, String picturePath) {
        List<String> errorMessages = new ArrayList<>();

        if (email == null || !email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
            errorMessages.add("Invalid email format.");
        }

        if (contactNumber == null || !contactNumber.matches("\\d{10,11}")) {
            errorMessages.add("Invalid contact number format.");
            System.out.println("contactNumber" + contactNumber);
            System.out.println("here1" + errorMessages);
        }

        if (icNumber == null || !icNumber.matches("\\d{12}") || !icNumber.matches("[0-9]+")) {
            errorMessages.add("Invalid IC number format.");
        }

        if (userID != null) {
            for (UserStaff user : userList) {
                if (!user.getUserID().equals(userID)) {
                    Long userIC = user.getIcNumber(); 
                    long icNumberValue = Long.parseLong(icNumber);
                    if (userIC  == icNumberValue) {
                        errorMessages.add("IC number already exists.");
                    }

                    if (user.getUsername().equals(username)) {
                        errorMessages.add("Username already exists.");
                    }

                    if (user.getEmail().equals(email)) {
                        errorMessages.add("Email already exists.");
                    }
                }
            }
        } else {
            errorMessages.add("User ID not found in the cookie.");
        }
            
        System.out.println("here" + errorMessages);
        return errorMessages;
    }
    
    public void verifyUserLogin(String input, String password, HttpServletRequest request, HttpServletResponse response) throws ServletException {
        HttpSession session = request.getSession();
        Integer wrongCount = (Integer) session.getAttribute("wrongCount");
        if (wrongCount == null) {
            wrongCount = 0;
        }

        boolean isValid = false;
        boolean isDefaultPass = false;
        
        PasswordEncryption pe = new PasswordEncryption();
        String hashedPassword = pe.hashPassword(password);
        System.out.println(hashedPassword);

        for (UserStaff user : userList) {
            String unameLogin = user.getUsername();
            String userEmail = user.getEmail();
            String staffID = user.getUserID();
            String passLogin = user.getPassword();
            String position = user.getPosition();

            if ((unameLogin.equals(input) || staffID.equals(input)) || userEmail.equals(input)) {
                if (passLogin.equals(hashedPassword)) {
                    isValid = true;
                    System.out.println("Login successfully");
                    setCookie(user.getUserID(), response);
                    if (password.equals("defaultPassword")) {
                        isDefaultPass = true;
                    }
                    System.out.println("isDefaultPass" + isDefaultPass);
                    try {
                        if (position.equals("Customer")) {
                            if (isDefaultPass == true) {
                                System.out.println("here1");
                                String alertMessage = "The password you are using currently is unsafety. Would you like to change a new password?";
                                request.setAttribute("alertMessage", alertMessage);
                                RequestDispatcher dispatcher = request.getRequestDispatcher("../customer/homepage.jsp");
                                dispatcher.forward(request, response);
                            } else {
                                System.out.println("here2");
                                response.sendRedirect("../customer/homepage.jsp");
                            }
                        } else if (position.equals("Staff") || position.equals("Manager")) {
                            if (isDefaultPass == true) {
                                String alertMessage = "The password you are using currently is unsafety. Would you like to change a new password?";
                                request.setAttribute("alertMessage", alertMessage);
                                RequestDispatcher dispatcher = request.getRequestDispatcher("../staff/dashboard.jsp");
                                dispatcher.forward(request, response);
                            } else {
                                response.sendRedirect("../staff/dashboard.jsp");
                            }
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;
                }
            }
        }

        if (!isValid) {
            wrongCount++;
            session.setAttribute("wrongCount", wrongCount);
            String errorMessage;
            if (wrongCount >= 3) {
                errorMessage = "Invalid username or password. You have exceeded the maximum number of attempts. Please try again later.";
            } else {
                errorMessage = "Invalid username or password. You have " + (3 - wrongCount) + " attempts left.";
            }
            // Add JavaScript to display the error message in an alert box
            String alertScript = "<script>alert('" + errorMessage + "');</script>";
            try {
                response.getWriter().println(alertScript);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    
    public void verifyForgetPass(String email, String realPath, HttpServletRequest request, HttpServletResponse response, String action) throws ServletException, IOException {
        HttpSession session = request.getSession();
        session.setAttribute("email", email);
        session.setAttribute("task", "forgetPASS");
        UserStaff foundUser = null;

        for (UserStaff user : userList) {
            if (user.getEmail().equals(email)) {
                foundUser = user;
                break;
            }
        }

        if (foundUser != null) {
            sendOTP(foundUser.getEmail(), realPath, request, response);
        } else {
            if (action.equals("forgetPASS")) {
                String errorMessage = "This email hasn't been registered.";
                request.setAttribute("errorMessage", errorMessage);
                RequestDispatcher dispatcher = request.getRequestDispatcher("customer_forget_password.jsp");
                dispatcher.forward(request, response);
            } else {
                String errorMessage = "This email hasn't been registered.";
                request.setAttribute("errorMessage", errorMessage);
                RequestDispatcher dispatcher = request.getRequestDispatcher("staff_forget_password.jsp");
                dispatcher.forward(request, response);
            }
        }
    }

    public String generateNewUserID() {
        if (!userList.isEmpty()) {
            List<Integer> numericParts = new ArrayList<>();

            for (UserStaff user : userList) {
                String userID = user.getUserID();
                int numericPart = Integer.parseInt(userID.substring(1)); 
                numericParts.add(numericPart);
            }

            int highestNumericPart = Collections.max(numericParts);
            int newNumericPart = highestNumericPart + 1;

            return String.format("U%05d", newNumericPart);
        } else {
            return "U00001"; 
        }
    }
    
    public LocalDate getCurrentDate() {
        return LocalDate.now();
    }
    
    public void setCookie(String userID, HttpServletResponse response) {
        Cookie cookie = new Cookie("UserID", userID);
        cookie.setMaxAge(30 * 24 * 60 * 60);
        response.addCookie(cookie);
    }
    
    public void logout(HttpServletRequest request, HttpServletResponse response) { 
        System.out.println("logout");
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("UserID")) {
                    cookie.setMaxAge(0);
                    response.addCookie(cookie);
                    break;
                }
            }
        }
    }
    
    public void validateCurrentPassword(String cPass, HttpServletRequest request, HttpServletResponse response) throws IOException {
        Cookie[] cookies = request.getCookies();
        String userID = "";
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                System.out.println(cookie.getName());
                if (cookie.getName().equals("UserID")) {
                    userID = cookie.getValue();
                    break;
                }
            }
        }
        
        PasswordEncryption pe = new PasswordEncryption();
        String hashedPassword = pe.hashPassword(cPass);
        String currentPass = "";
        String UserID = "";
        for (UserStaff user : userList) {
            currentPass = user.getPassword();
            UserID = user.getUserID();
            if (UserID.equals(userID) && hashedPassword.equals(currentPass)) {
                HttpSession session = request.getSession();
                session.setAttribute("task", "changePass");
                session.setAttribute("email", user.getEmail());
                String action = (String) session.getAttribute("action");
                if (action.equals("staffChangePass")) {
                    response.sendRedirect("staff_set_password.jsp");
                } else {
                    response.sendRedirect("customer_set_password.jsp");
                }
                break;
            }
        }
        String alertScript = "<script>alert('Invalid Password');</script>";
        try {
            response.getWriter().println(alertScript);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public String checkLogin(HttpServletRequest request, HttpServletResponse response) {
        String gotUserID = "";
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("UserID")) {
                    gotUserID = cookie.getValue();
                    break;
                }
            }
        }
        return gotUserID;
    } 
    
}
