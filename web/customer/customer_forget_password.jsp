<%-- 
    Document   : forget_password
    Created on : 27 Mar 2024, 2:12:24 am
    Author     : USER
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%
    String userId = "";
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie cookie : cookies) {
            if (cookie.getName().equals("UserID")) {
                response.sendRedirect("customer_profile.jsp");
                break;
            }
        }
    }
    String errorMessage = (String) request.getAttribute("errorMessage");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>KidzKingdom Forget Password</title>
    <link rel="stylesheet" href="../css/cust_login.css"/>
    <script>
        function confirmCancel() {
            if (confirm("Are you sure to go back?")) {
                window.location.href = "customer_login.jsp";
            } else {
                return false;
            }
        }
    </script>
</head>
<body>
    <%@ include file="customer_header.jsp" %>
    <section class="main-content">
    <h1>Forget Password</h1>
    <div class="login_outer_container">
        <div class="container" style="height: 300px; padding-top: 10px;">
            <form action="maintainUserStaff" method="post">
                <input type="hidden" name="action" value="forgetPASS">
                <label for="email">Registered Email</label>
                <input type="text" id="email" name="email" required><br>
                <input type="submit" value="Proceed"><br>
                <button type="button" id="cancelBtn" onclick="confirmCancel()">Cancel</button><br>
            </form>
        </div>
    </div>
    </section>
    <%@ include file="customer_footer.jsp" %>
    <script>
        <% if (errorMessage != null && !errorMessage.isEmpty()) { %>
            <% errorMessage = errorMessage.replace("'", "\\'"); %>
            alert('<%= errorMessage %>');
        <% } %>
    </script>
</body>
</html>

