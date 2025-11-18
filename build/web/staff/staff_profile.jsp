<%-- 
    Document   : staff_profile
    Created on : 10 Apr 2024, 10:53:44 pm
    Author     : USER
--%>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="domain.UserStaff" %>
<%@ page import="da.UserStaffDA" %>
<%@ page import="java.util.Formatter" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Iterator" %>
<%
    String userId = "";
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie cookie : cookies) {
            if (cookie.getName().equals("UserID")) {
                userId = cookie.getValue();
                break;
            }
        }
    }
    // Get error messages from request attribute
    List<String> errorMessages = (List<String>) request.getAttribute("errorMessages");
    // Initialize form values from session or request parameters
    String username = "";
    String address = "";
    String city = "";
    String state = "";
    String email = "";
    String contactNumber = "";
    String icNumber = "";

    // Check if there are any errors
    if (errorMessages != null && !errorMessages.isEmpty()) {
        // If errors exist, store form values from request parameters into session
        username = request.getParameter("username");
        address = request.getParameter("address");
        city = request.getParameter("city");
        state = request.getParameter("state");
        email = request.getParameter("email");
        contactNumber = request.getParameter("contNo");
        icNumber = request.getParameter("icNum");

        // Store form values into session
        session.setAttribute("username", username);
        session.setAttribute("address", address);
        session.setAttribute("city", city);
        session.setAttribute("state", state);
        session.setAttribute("email", email);
        session.setAttribute("contactNumber", contactNumber);
        session.setAttribute("icNumber", icNumber);
    } else {
        // If no errors, retrieve form values from session
        username = (String) session.getAttribute("username");
        address = (String) session.getAttribute("address");
        city = (String) session.getAttribute("city");
        state = (String) session.getAttribute("state");
        email = (String) session.getAttribute("email");
        contactNumber = (String) session.getAttribute("contactNumber");
        icNumber = (String) session.getAttribute("icNumber");
        session.invalidate();
    }
%>
<% String alertMessage = (String) request.getAttribute("alertMessage"); 
 if (alertMessage != null && !alertMessage.isEmpty()) { %>
    <script type="text/javascript">
        alert('<%= alertMessage %>');
    </script>
<% } %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Staff Profile</title>
    <link rel="stylesheet" type="text/css" href="../css/customer_profile.css"> 
    <script src="../js/customer_profile.js"></script>
    <link rel="stylesheet" href="../css/cust_staff_registerErrorMsg.css"/>
</head>
<body>
    <%@ include file="staff_header.jsp" %>
    <section class="main-content">
        <div class="centered-wrapper">
        <div class="profile_outer_container"> 
            <div class="profile_inner_container">
                <% if (!userId.isEmpty()) { %>
                    <%                         
                        Long userICNumber = user.getIcNumber();
                        String icString = String.valueOf(userICNumber);
                        if (icString.length() < 12) {
                            StringBuilder paddedIC = new StringBuilder();
                            Formatter formatter = new Formatter(paddedIC);
                            formatter.format("%012d", userICNumber);
                            icString = paddedIC.toString();
                        }
                    %>
                    
                    <% if (user != null) { %>
                    <img id="original-Propicture" src="<%= user.getPictureName() != null ? "../image/" + user.getPictureName() : "../image/defaultProfile.png" %>" alt="Profile Picture" style="border-radius: 50%;">
                        <form action="maintainUserStaff" method="post" enctype="multipart/form-data">
                            <input type="hidden" name="action" value="STAFFverifyPROFILE">
                            <input type="hidden" name="userId" id="userIdInput" value="<%= user.getUserID() %>">
                            <input type="hidden" name="userEmail" id="userEmailInput" value="<%= user.getEmail() %>">
                            <input type="hidden" name="userPic" id="userPicInput" value="<%= user.getPictureName() %>">
                            
                            <label for="profileImageInput" class="profile-picture" style="display: none;">
                                <img src="<%= user.getPictureName() != null ? "../image/" + user.getPictureName() : "../image/defaultProfile.png" %>" alt="Profile Picture" style="border-radius: 50%;">
                                <input type="file" id="profileImageInput" name="profileImage" accept="image/*" style="display: none;" onchange="displaySelectedImage(event)">
                            </label>
                            <p>
                                <strong>Username: </strong>
                                <% if (!user.getPosition().equals("Manager")) { %>
                                    <span class="userInfo"><%= user.getUsername() %></span>
                                    <input type="text" name="username" value="<%= user.getUsername() %>" style="display: none;">                   
                                <% } else { %>
                                    <span><%= user.getUsername() %></span>
                                    <input type="hidden" name="username" value="<%= user.getUsername() %>">
                                <% } %>
                            </p>
                            <p>
                                <strong>Address: </strong> <br>
                                <span class="userInfo"><%= user.getAddress() %>,</span>
                                <span class="userInfo"><%= user.getCity() %>,</span>
                                <span class="userInfo"><%= user.getState() %></span>
                                <input type="text" name="address" value="<%= user.getAddress() %>" style="display: none;">
                                <input type="text" name="city" value="<%= user.getCity() %>" style="display: none;">
                                <input type="text" name="state" value="<%= user.getState() %>" style="display: none;">
                            </p>
                            <p>
                                <strong>Contact Number: </strong><br>
                                <span class="userInfo">0<%= user.getContactNumber() %></span>
                                <input type="text" name="contNo" value="0<%= user.getContactNumber() %>" style="display: none;">
                            </p>
                            <p>
                                <strong>Email:</strong><br>
                                <span class="userInfo"><%= user.getEmail() %></span>
                                <input type="email" name="email" value="<%= user.getEmail() %>" style="display: none;">
                            </p>
                            <p>
                                <strong>IC Number:</strong><br>
                                <span class="userInfo"><%= icString %></span>
                                <input type="text" name="icNum" value="<%= icString %>" style="display: none;">
                            </p>
                            <button class="formBtn" type="button" id="modifyBtn" onclick="toggleEdit()" style="display: block; margin-bottom: 20px;">Modify</button>
                            <button class="formBtn" type="button" id="changePassBtn" onclick="window.location.href = 'staff_verify_password.jsp';" style="display: block;">Change Password</button>
                            <button class="formBtn" type="submit" id="saveChangesBtn" style="display: none;" onclick="confirmModification()">Save Changes</button>
                            <button class="formBtn" type="button" id="cancelBtn" style="display: none; margin-top: 30px;" onclick="confirmCancel()">Cancel</button>
                        </form>
                    <% } else { %>
                        <p>User not found or unable to retrieve user information.</p>
                    <% } %>
                <% } else { 
                    response.sendRedirect("staff_login.jsp");
                    } %>
            </div>
        </div>
        </div>
    </section>
    <% if (errorMessages != null && !errorMessages.isEmpty()) { %>
        <div class="modal-overlay">
            <div class="modal">
                <div class="modal-header">
                    
                    <button class="close-button" onclick="closeModal()">x</button>
                    <h3>Registration Error</h3>
                </div>
                <div class="error-container">
                    <% for (String errorMsg : errorMessages) { %>
                        <p><%= errorMsg %></p>
                    <% } %>
                </div>
            </div>
        </div>
    <% } %>
    <%@ include file="staff_footer.jsp" %>
</body>
</html>
