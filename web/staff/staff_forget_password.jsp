<%-- 
    Document   : staff_forget_password
    Created on : 30 Apr 2024, 12:14:31 am
    Author     : USER
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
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
                window.location.href = "staff_login.jsp";
            } else {
                return false;
            }
        }
    </script>
</head>
<body>
    <section class="main-content">
    <h1>Forget Password</h1>
    <div class="login_outer_container">
        <div class="container" style="height: 300px; padding-top: 10px;">
            <form action="maintainUserStaff" method="post">
                <input type="hidden" name="action" value="STAFFforgetPASS">
                <label for="email">Registered Email</label>
                <input type="text" id="email" name="email" required><br>
                <input type="submit" value="Proceed"><br>
                <button type="button" id="cancelBtn" onclick="confirmCancel()">Cancel</button><br>
            </form>
        </div>
    </div>
    </section>
    <script>
        <% if (errorMessage != null && !errorMessage.isEmpty()) { %>
            <% errorMessage = errorMessage.replace("'", "\\'"); %>
            alert('<%= errorMessage %>');
        <% } %>
    </script>
    <jsp:include page="staff_footer.jsp" />
</body>
</html>

