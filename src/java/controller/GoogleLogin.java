/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import da.UserStaffDA;
import domain.UserStaff;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

/**
 *
 * @author USER
 */
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024 * 2,  // 2MB
    maxFileSize = 1024 * 1024 * 10,       // 10MB
    maxRequestSize = 1024 * 1024 * 50     // 50MB
)
@WebServlet(urlPatterns = {"/customer/googleLogin"})
public class GoogleLogin extends HttpServlet {
    
    private UserStaffDA userDA;
    private ArrayList<UserStaff> userList;
    
    public GoogleLogin() {
        userDA = new UserStaffDA();
        userList = new ArrayList<>();
        userList = userDA.getUserList();
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        System.out.println("action" + action);
        
        if (action.equals("googleLogin")) {
            String username = request.getParameter("userName");
            String email = request.getParameter("userEmail");
            String picName = request.getParameter("userProfilePicture");

            System.out.println("username" + username);
            System.out.println("email" + email);
            System.out.println("picName" + picName);

            MaintainUserStaffControl custstaffc = new MaintainUserStaffControl();
            boolean isSuccess;
            UserStaffDA userStaffDA = new UserStaffDA();
            ArrayList<UserStaff> userListD = userStaffDA.getUserList();
            for (UserStaff user : userListD) {
                if (user.getEmail().equals(email)) {
                    System.out.println("Login successfully");
                    custstaffc.setCookie(user.getUserID(), response);
                    response.sendRedirect("homepage.jsp");
                    return;
                }
            }
            isSuccess = userStaffDA.insertRecordForGoogle(username, email, picName, request, response);
            if (isSuccess) {
                request.setAttribute("alertMessage", "Register using Google account successful. Please sign in again to your account with Google.");
                request.getRequestDispatcher("customer_login.jsp").forward(request, response);
            } else{
                request.setAttribute("alertMessage", "Fail login with google.");
                request.getRequestDispatcher("customer_login.jsp").forward(request, response);
            }
        } else if (action.equals("googleUpdateProfile")) {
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

            String address = request.getParameter("address");
            String city = request.getParameter("city");
            String state = request.getParameter("state");
            String contactNumber = request.getParameter("contNo");
            String icNumber = request.getParameter("icNum");
            String password = request.getParameter("password");
            String Cpassword = request.getParameter("Cpassword");
            
            List<String> errorMessages = validationGoogleAcc(request, address, city, state, contactNumber, icNumber, password, Cpassword);
            
            if (errorMessages.isEmpty()) { 
                PasswordEncryption pe = new PasswordEncryption();
                String hashedPassword = pe.hashPassword(password);
                
                session.setAttribute("address", address);
                session.setAttribute("city", city);
                session.setAttribute("state", state);
                session.setAttribute("contNo", contactNumber);
                session.setAttribute("icNum", icNumber);
                session.setAttribute("hashedpassword", hashedPassword);
                
                boolean isSuccess = userDA.updateGoogleUser(request, action);
                if (isSuccess) {
                    request.setAttribute("alertMessage", "Successfully update your profile.");
                    request.getRequestDispatcher("customer_profile.jsp").forward(request, response);
                }
            } else {
                request.setAttribute("errorMessages", errorMessages);
                request.getRequestDispatcher("customer_googleUpdate.jsp").forward(request, response);
            }
            
        }
    }
    
    public List<String> validationGoogleAcc(HttpServletRequest request, String address, String city, String state, String contactNumber, String icNumber, String pass, String Cpass) {
        List<String> errorMessages = new ArrayList<>();

        if (contactNumber == null || !contactNumber.matches("\\d{10,11}")) {
            errorMessages.add("Invalid contact number format.");
            System.out.println("contactNumber" + contactNumber);
            System.out.println("here1" + errorMessages);
        }

        if (icNumber == null || !icNumber.matches("\\d{12}") || !icNumber.matches("[0-9]+")) {
            errorMessages.add("Invalid IC number format.");
        }
        
        if (pass.length() < 8) {
            errorMessages.add("Password must be at least 8 characters long.\n");
        }

        if (!pass.matches(".*[a-z].*")) {
            errorMessages.add("Password must contain at least 1 lowercase letter.\n");
        }

        if (!pass.matches(".*[A-Z].*")) {
            errorMessages.add("Password must contain at least 1 uppercase letter.\n");
        }

        if (!pass.matches(".*\\d.*")) {
            errorMessages.add("Password must contain at least 1 digit.\n");
        }

        Pattern pattern = Pattern.compile("[^a-zA-Z0-9]");
        Matcher matcher = pattern.matcher(pass);
        if (!matcher.find()) {
            errorMessages.add("Password must contain at least 1 symbol.\n");
        }

        if (!pass.equals(Cpass)) {
            errorMessages.add("Passwords do not match.\n");
        }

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

        if ( userID != null || !userID.isEmpty()) {
            for (UserStaff user : userList) {
                Long userIC = user.getIcNumber(); 
                long icNumberValue = Long.parseLong(icNumber);
                if (userIC  == icNumberValue) {
                    errorMessages.add("IC number already exists.");
                }
            } 
        } else {
            errorMessages.add("User ID not found in the cookie.");
        }

        System.out.println("here" + errorMessages);
        return errorMessages;
    }

    private String extractFileExtension(Part part) {
        String fileName = part.getSubmittedFileName();
        return fileName.substring(fileName.lastIndexOf('.'));
    }
    
    private void saveFile(Part part, String filePath, String fileName) throws IOException {
        try (InputStream inputStream = part.getInputStream()) {
            Files.copy(inputStream, Paths.get(filePath, fileName), StandardCopyOption.REPLACE_EXISTING);
        }
    }
}

