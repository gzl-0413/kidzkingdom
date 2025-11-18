<%-- 
    Document   : customer_header
    Created on : 18 Mar 2024, 2:19:05 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="javax.servlet.http.Cookie" %>
<jsp:useBean id="maintainUserStaffControl" scope="page" class="controller.MaintainUserStaffControl" />
<jsp:useBean id="userDetail" scope="page" class="domain.UserStaff" />
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="../css/cust_header.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/font-awesome/4.4.0/css/font-awesome.min.css">
        <script>
            function confirmLogout() {
                var logout = confirm("Are you sure you want to logout?");
                if (logout) {
                    window.location.href = "logout.jsp";
                } else {
                    window.location.href = "customer_profile.jsp";
                }
            }
        </script>
    </head>
    <body class="ch">
        <header class="cust_header" style="box-sizing: unset;">
            <nav class="navMenu">
                <a class="logo" href="homepage.jsp">
                    <img src="../image/onlylogo.png" alt="Logo" width="100px" height="100px"/>
                    <img src="../image/shop_name.png" alt="shop_name" width="300px" height="60px"/>
                    <img src="../image/ball.png" alt="ball" />
                    <img src="../image/ball.png" alt="ball" />
                    <img src="../image/ball.png" alt="ball" />
                    <img src="../image/ball.png" alt="ball" />
                    <img src="../image/ball.png" alt="ball" />
                </a>
                <div class="btn">
                    <a class="button" href="customer_product.jsp">Product<span class="dot"></span></a>
                    <a class="button" href="about_us.jsp">About us<span class="dot"></span></a>
                    <a class="button" href="customer_faq.jsp">FAQ<span class="dot" id="faq"></span></a>
                    <a class="button" href="cart.jsp" style="padding-top:48px;"><i class="fa fa-shopping-cart" style="font-size:36px"></i><span class="dot" id="icon"></span>
                        <sup id="cartCount" style="padding: 5px;" onchange="updateCartCount()">0</sup>
                    </a>
                    <%
                        String UserID = maintainUserStaffControl.checkLogin(request, response);
                        userDetail = maintainUserStaffControl.selectRecord(UserID);
                        if (userDetail != null) {%>
                    <a href="customer_profile.jsp" class="button" style="padding-right: 10px; padding-bottom: 0px;">
                        <img id="userPic" src="../image/<%= (userDetail.getPictureName() != null) ? userDetail.getPictureName() : "defaultProfile.png"%>" alt="User Image" />
                    </a>
                    <div class="dropdown-content" id="loginDropdown">
                        <a href="customer_profile.jsp">
                            <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-person-lines-fill" viewBox="0 0 16 16">
                            <path d="M6 8a3 3 0 1 0 0-6 3 3 0 0 0 0 6m-5 6s-1 0-1-1 1-4 6-4 6 3 6 4-1 1-1 1zM11 3.5a.5.5 0 0 1 .5-.5h4a.5.5 0 0 1 0 1h-4a.5.5 0 0 1-.5-.5m.5 2.5a.5.5 0 0 0 0 1h4a.5.5 0 0 0 0-1zm2 3a.5.5 0 0 0 0 1h2a.5.5 0 0 0 0-1zm0 3a.5.5 0 0 0 0 1h2a.5.5 0 0 0 0-1z"/>
                            </svg>
                            My Profile</a>
                        <a href="purchase_history.jsp">
                            <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-bag-fill" viewBox="0 0 16 16">
                            <path d="M8 1a2.5 2.5 0 0 1 2.5 2.5V4h-5v-.5A2.5 2.5 0 0 1 8 1m3.5 3v-.5a3.5 3.5 0 1 0-7 0V4H1v10a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V4z"/>
                            </svg>
                            My Purchase</a>
                        <a href="customer_rating_his.jsp">
                            <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-chat-square-text-fill" viewBox="0 0 16 16">
                            <path d="M0 2a2 2 0 0 1 2-2h12a2 2 0 0 1 2 2v8a2 2 0 0 1-2 2h-2.5a1 1 0 0 0-.8.4l-1.9 2.533a1 1 0 0 1-1.6 0L5.3 12.4a1 1 0 0 0-.8-.4H2a2 2 0 0 1-2-2zm3.5 1a.5.5 0 0 0 0 1h9a.5.5 0 0 0 0-1zm0 2.5a.5.5 0 0 0 0 1h9a.5.5 0 0 0 0-1zm0 2.5a.5.5 0 0 0 0 1h5a.5.5 0 0 0 0-1z"/>
                            </svg>
                            My Comment</a>
                        <a href="customer_verify_password.jsp">
                            <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-shield-lock-fill" viewBox="0 0 16 16">
                            <path fill-rule="evenodd" d="M8 0c-.69 0-1.843.265-2.928.56-1.11.3-2.229.655-2.887.87a1.54 1.54 0 0 0-1.044 1.262c-.596 4.477.787 7.795 2.465 9.99a11.8 11.8 0 0 0 2.517 2.453c.386.273.744.482 1.048.625.28.132.581.24.829.24s.548-.108.829-.24a7 7 0 0 0 1.048-.625 11.8 11.8 0 0 0 2.517-2.453c1.678-2.195 3.061-5.513 2.465-9.99a1.54 1.54 0 0 0-1.044-1.263 63 63 0 0 0-2.887-.87C9.843.266 8.69 0 8 0m0 5a1.5 1.5 0 0 1 .5 2.915l.385 1.99a.5.5 0 0 1-.491.595h-.788a.5.5 0 0 1-.49-.595l.384-1.99A1.5 1.5 0 0 1 8 5"/>
                            </svg>
                            Change Password</a>
                        <a href="#" onclick="confirmLogout()">
                            <i class="fa fa-sign-out" aria-hidden="true"></i>
                            Logout</a>
                    </div>
                    <% } else { %>
                    <a class="button" href="customer_login.jsp" id="lsu" >Login / Sign Up<span class="dot" id="login"></span></a>
                    <% }%>

                </div>
            </nav>
        </header>
    </body>
    <script>
        function updateCartCount() {
            fetch("maintainCartControl")
                    .then(response => {
                        if (!response.ok) {
                            throw new Error("Network response was not ok");
                        }
                        return response.text();
                    })
                    .then(cartCount => {
                        var cartCountElement = document.getElementById("cartCount");
                        if (cartCountElement) {
                            cartCountElement.textContent = cartCount.trim(); // Update cart count
                        }
                    })
                    .catch(error => {
                        console.error("Fetch error:", error);
                    });
        }

        updateCartCount();
    </script>
</html>
