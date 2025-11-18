<%-- 
    Document   : staff_managerAddCustomerOTP
    Created on : 3 May 2024, 2:47:04 am
    Author     : USER
--%>
<%@ page import="controller.MaintainUserStaffControl" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%
    HttpSession httpSession  = request.getSession();
    String email = (String) session.getAttribute("email");
    
    // Check the URL parameters for error information
    String error = request.getParameter("error");
    if (error != null) {
        if (error.equals("1")) {
            %> <script>alert('Timer expired. OTP Not Match');</script>
        <% } else if (error.equals("2")) { %>
            <script>alert('OTP Not Match');</script>
        <%}
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>KidzKingdom OTP</title>
    <link rel="stylesheet" href="../css/oneTimePassword.css"/>
    <script src="../js/oneTimePassword.js"></script>
</head>
<body>
    <section class="main-content">
    <h1>OTP Verification</h1>
    <div class="OTP_outer_container">
        <div class="container" style="height: 280px; width: 550px;">
            <form action="maintainUserStaff" method="post">
                <div class="otpText-container">
                    <p>One Time Password (OTP) has been sent to</p>
                    <p style="color: blue;"><%= email %></p>
                    <p style="padding-top: 10px; ">OTP expired in <span class="countdown-display" style="color: blue;"></span></p>
                </div>
                <div class="otp-container">
                    <input type="hidden" name="action" value="ManagerverifyOTP">
                    <input type="hidden" name="otpVerification" value="true">
                    <input type="text" class="otp-input" maxlength="1" name="otp1">
                    <input type="text" class="otp-input" maxlength="1" name="otp2">
                    <input type="text" class="otp-input" maxlength="1" name="otp3">
                    <input type="text" class="otp-input" maxlength="1" name="otp4">
                    <input type="text" class="otp-input" maxlength="1" name="otp5">
                    <input type="text" class="otp-input" maxlength="1" name="otp6">
                </div>
                <input type="submit" value="Verify OTP">
                <div class="otpEndText-container">
                    <p class="resend-link-text" style="display: none;">Haven't received the OTP code?</p>
                    <a class="resend-link" href="maintainUserStaff?action=resendOTP" id="resend-link" style="display: none; color: blue; text-decoration: underline;">Resend</a>
                </div>
            </form>
        </div>
    </div>
    </section>
</body>
</html>
