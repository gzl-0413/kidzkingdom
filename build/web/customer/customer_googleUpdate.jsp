<%-- 
    Document   : customer_googleUpdate
    Created on : 9 May 2024, 1:23:44 am
    Author     : USER
--%>

<%@page import="domain.UserStaff"%>
<%@page import="da.UserStaffDA"%>
<%@ page import="controller.MaintainUserStaffControl" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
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
    UserStaffDA userControl = new UserStaffDA();
    UserStaff user = userControl.getRecordBasedOnID(userId);
    // Get error messages from request attribute
    List<String> errorMessages = (List<String>) request.getAttribute("errorMessages");
    // Initialize form values from session or request parameters
    String address = "";
    String city = "";
    String state = "";
    String contactNumber = "";
    String icNumber = "";

    // Check if there are any errors
    if (errorMessages != null && !errorMessages.isEmpty()) {
        // If errors exist, store form values from request parameters into session
        address = request.getParameter("address");
        city = request.getParameter("city");
        state = request.getParameter("state");
        contactNumber = request.getParameter("contNo");
        icNumber = request.getParameter("icNum");

        // Store form values into session
        session.setAttribute("address", address);
        session.setAttribute("city", city);
        session.setAttribute("state", state);
        session.setAttribute("contactNumber", contactNumber);
        session.setAttribute("icNumber", icNumber);
    } else {
        // If no errors, retrieve form values from session
        address = (String) session.getAttribute("address");
        city = (String) session.getAttribute("city");
        state = (String) session.getAttribute("state");
        contactNumber = (String) session.getAttribute("contactNumber");
        icNumber = (String) session.getAttribute("icNumber");
        session.invalidate();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>KidzKingdom Update Profile</title>
    <link rel="stylesheet" href="../css/customer_googleUpdate.css"/>
    <link rel="stylesheet" href="../css/cust_staff_registerErrorMsg.css"/>
    <script src="../js/set_password.js"></script>
</head>
<script>
    function closeModal() {
        var modalOverlay = document.querySelector('.modal-overlay');
        modalOverlay.style.display = 'none';
    }
</script>

<body>
    <h1>Google Account - Update Profile</h1>

    <section class="main-content">
        <div class="register_outer_container">
            <div class="container">
                <form action="googleLogin" method="post" enctype="multipart/form-data">
                    <input type="hidden" name="action" value="googleUpdateProfile">
                        <% if (!userId.isEmpty()) { %>
                    <label for="username">Username</label>
                    <input type="text" id="username" name="username" value="<%= user.getUsername() %>" disabled="disabled"><br>
                    <label for="address">Address</label>
                    <input type="text" id="address" name="address" value="<%= (address != null) ? address : "" %>" required><br>
                    <label for="city">City</label>
                    <input type="text" id="city" name="city" value="<%= (city != null) ? city : "" %>" required><br>
                    <label for="state">State</label>
                    <input type="text" id="state" name="state" value="<%= (state != null) ? state : "" %>" required><br>
                    <label for="email">Email</label>
                    <input type="email" id="email" name="email" value="<%= user.getEmail() %>" disabled="disabled"><br>
                    <label for="contNo">Contact Number</label>
                    <input type="number" id="contNo" name="contNo" value="<%= (contactNumber != null) ? contactNumber : "" %>" required><br>
                    <label for="picture">Profile Picture</label>
                    <input type="file" id="picture" name="picture" accept="image/*"><br>
                    <label for="icNum">IC Number</label>
                    <input type="number" id="icNum" name="icNum" value="<%= (icNumber != null) ? icNumber : "" %>" required><br>
                    <label for="pass">Password</label>
                    <input type="password" id="password" name="password" value="" required>
                    <label class="toggle-checkbox">
                       <input type="checkbox" onclick="togglePasswordVisibility()">
                        <span class="custom-checkbox"></span> Show Password
                    </label><br>
                    <label for="Cpass">Confirm Password</label>
                    <input type="password" id="Cpassword" name="Cpassword" value="" required>
                    <label class="toggle-checkbox">
                       <input type="checkbox" onclick="togglePasswordVisibility()">
                        <span class="custom-checkbox"></span> Show Password
                    </label><br>
                    <input type="submit" value="Proceed">
                </form>
            </div>
        </div>
    </section>
    <% } else { 
        response.sendRedirect("customer_login.jsp");
    } %>
    <% if (errorMessages != null && !errorMessages.isEmpty()) { %>
        <div class="modal-overlay">
            <div class="modal">
                <div class="modal-header">
                    
                    <button class="close-button" onclick="closeModal()">x</button>
                    <h3>Update Profile Error</h3>
                </div>
                <div class="error-container">
                    <% for (String errorMsg : errorMessages) { %>
                        <p><%= errorMsg %></p>
                    <% } %>
                </div>
            </div>
        </div>
    <% } %>
</body>
</html>
