<%-- 
    Document   : staff_verify_password
    Created on : 29 Apr 2024, 3:34:52 am
    Author     : USER
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="domain.UserStaff" %>
<%@ page import="da.UserStaffDA" %>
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
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Change Password</title>
    <link rel="stylesheet" href="../css/cust_login.css"/>
    <script src="../js/set_password.js"></script>
</head>
<% if (!userId.isEmpty()) { %>
<body>
    <%@ page import="controller.MaintainUserStaffControl" %>
    <%@ include file="staff_header.jsp" %>
    <section class="main-content">
    <h1>Change Password</h1>
    <div class="login_outer_container">
        <div class="container" style="height: 350px; padding-top: 10px;">
            <form action="" method="post">
                <label for="cPass">Current Password: </label>
                <input type="password" id="Cpassword" name="cPass" required>
                <label class="toggle-checkbox">
                   <input type="checkbox" onclick="toggleCPasswordVisibility()">
                    <span class="custom-checkbox"></span> Show Password
                </label><br>
                <input type="submit" value="Verify"><br>
                <button type="button" id="cancelBtn" onclick="confirmCancel()">Cancel</button><br>
                <%
                    if (request.getMethod().equals("POST")) {
                        String cPass = request.getParameter("cPass");
                        
                        session.setAttribute("action", "staffChangePass");
                        session.setAttribute("cPass", cPass);
                        
                        MaintainUserStaffControl maintainUserControl = new MaintainUserStaffControl();
                        maintainUserControl.validateCurrentPassword(cPass, request, response);
                    }
                %>
            </form>
        </div>
    </div>
    </section>
    <jsp:include page="staff_footer.jsp" />
</body>
<% } else {
            response.sendRedirect("staff_login.jsp");
        } %>
</html>
