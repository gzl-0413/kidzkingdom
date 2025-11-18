<%-- 
    Document   : staff_set_password
    Created on : 29 Apr 2024, 3:43:35 am
    Author     : USER
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="domain.UserStaff" %>
<%@ page import="da.UserStaffDA" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>KidzKingdom Set Password</title>
    <link rel="stylesheet" href="../css/cust_login.css"/>
    <script src="../js/set_password.js"></script>
</head>
<body>
    <%@ page import="controller.MaintainUserStaffControl" %>
    <section class="main-content">
    <h1>Set Password</h1>
    <% String errorMessage = (String) request.getAttribute("errorMessage");
        if (errorMessage != null && !errorMessage.isEmpty()) { %>
    <% 
        String[] errorPoints = errorMessage.split("\n");
        for (String errorPoint : errorPoints) { %>
            <span class="error-msg"><%= errorPoint.trim() %></span><br>
        <% } %>
    <% } %>
    <div class="login_outer_container">
        <div class="container" style="height: 500px; width: 600px;">
            <form action="maintainUserStaff" method="post">
                <input type="hidden" name="action" value="STAFFverifyPASS">
                <input type="hidden" name="passVerification" value="true">
                <label for="password">Password</label>
                <input type="password" id="password" name="password" required>
                <label class="toggle-checkbox">
                   <input type="checkbox" onclick="togglePasswordVisibility()">
                    <span class="custom-checkbox"></span> Show Password
                </label><br>
                <label for="Cpassword">Confirm Password</label>
                <input type="password" id="Cpassword" name="Cpassword" required>
                <label class="toggle-checkbox">
                   <input type="checkbox" onclick="toggleCPasswordVisibility()">
                    <span class="custom-checkbox"></span> Show Password
                </label><br>
                <input type="submit" value="Confirm Password"><br>
                <button type="button" id="cancelBtn" onclick="confirmCancel()">Cancel</button><br>
            </form>
        </div>
    </div>
    </section>
</body>
</html>


