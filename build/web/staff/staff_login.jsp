<%-- 
    Document   : staff_login
    Created on : 29 Mar 2024, 11:46:49 pm
    Author     : USER
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="controller.MaintainUserStaffControl" %>
<%
    String userId = "";
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie cookie : cookies) {
            if (cookie.getName().equals("UserID")) {
                response.sendRedirect("staff_profile.jsp");
                break;
            }
        }
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>KidzKingdom Staff Login</title>
    <link rel="stylesheet" href="../css/cust_login.css"/>
    <script src="../js/set_password.js"></script>
</head>
<body>
    <section class="main-content">
        <h1 style="margin-bottom: 10px; margin-top: 10px">Login</h1>
    <div class="login_outer_container">
        <div class="container" style="height: 500px;">
            <form action="" method="post">
                <label for="username">Staff ID</label>
                <input type="text" id="staffID" name="staffID" required><br>
                <label for="password">Password</label>
                <input type="password" id="password" name="password" required>
                <label class="toggle-checkbox">
                   <input type="checkbox" onclick="togglePasswordVisibility()">
                    <span class="custom-checkbox"></span> Show Password
                </label><br>
                <input type="submit" value="Login" <% Integer wrongCount = (Integer)session.getAttribute("wrongCount"); if (wrongCount != null && wrongCount >= 2) out.print("disabled"); %>><br>
                <button type="button" onclick="location.href='../staff/staff_forget_password.jsp'">Forget Password</button>
                <%
                    if (request.getMethod().equals("POST")) {
                        String staffID = request.getParameter("staffID");
                        String password = request.getParameter("password");
                        
                        MaintainUserStaffControl maintainUserControl = new MaintainUserStaffControl();
                        maintainUserControl.verifyUserLogin(staffID, password, request, response);
                    }
                %>
            </form>
        </div>
    </div>
    </section>
    <%@ include file="staff_footer.jsp" %>
</body>
</html>


