<%-- 
    Document   : customer_login
    Created on : 19 Mar 2024, 11:30:01 pm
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
%>
<% String alertMessage = (String) request.getAttribute("alertMessage"); 
 System.out.println("alertMessage" + alertMessage);
 if (alertMessage != null && !alertMessage.isEmpty()) { %>
    <script type="text/javascript">

        alert('<%= alertMessage %>');
    </script>
<% } 
    alertMessage = null;
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>KidzKingdom Login</title>
    <link rel="stylesheet" href="../css/cust_login.css"/>
    <script src="../js/set_password.js"></script>
    <script src="../js/google_login.js" defer type="module"></script>
</head>
<body>
    <%@ page import="controller.MaintainUserStaffControl" %>
    <%@ include file="customer_header.jsp" %>
    <section class="main-content">
    <div id="loginHeader">
        <img src="../image/loginHeader.png">
    </div>
    <div class="login_outer_container">
        <div class="container" style="height: 650px;">
            <div>
                <form action="maintainUserStaff" method="post">
                    <input name="action" type="hidden" value="userLogin">
                    <label for="username">Username or Email</label>
                    <input type="text" id="username" name="username" required><br>
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password" required>
                    <label class="toggle-checkbox">
                       <input type="checkbox" onclick="togglePasswordVisibility()">
                        <span class="custom-checkbox"></span> Show Password
                    </label><br>
                    <input type="submit" value="Login" <% Integer wrongCount = (Integer)session.getAttribute("wrongCount"); if (wrongCount != null && wrongCount >= 2) out.print("disabled"); %>><br>
                    <button type="button" onclick="location.href='register.jsp'">Register</button><br>
                    <button type="button" onclick="location.href='customer_forget_password.jsp'" style="margin-bottom: 0px;">Forget Password</button>
                    <hr>
                </form>

                <form id="google-login-form" action="googleLogin" method="post">
                    <input type="hidden" id="userName" name="userName" value="">
                    <input type="hidden" id="userEmail" name="userEmail" value="">
                    <input type="hidden" id="userProfilePicture" name="userProfilePicture" value="">
                    <input type="hidden" id="action" name="action" value="googleLogin">
                    <button class="google-login-button" type="button" id="google-login-btn">
                        <img src="../image/google.jpg" alt="Google Logo" class="google-logo" id="google-login-btn">
                        <span class="button-text">Sign in with Google</span>
                    </button>
                </form>
            </div>
        </div>
    </div>
    </section>
    <%@ include file="customer_footer.jsp" %>
</body>
</html>

