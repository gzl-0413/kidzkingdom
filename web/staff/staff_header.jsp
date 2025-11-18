<%-- 
    Document   : staff_header
    Created on : 18 Mar 2024, 2:19:23 pm
    Author     : Wen Ling
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="domain.UserStaff" %>
<%@page import="da.UserStaffDA" %>
<%@page errorPage = "staff_header_error.jsp" %>
<%
    String staffId = "";
    Cookie[] cookiesid = request.getCookies();
    if (cookiesid != null) {
        for (Cookie cookie : cookiesid) {
            if (cookie.getName().equals("UserID")) {
                staffId = cookie.getValue();
                break;
            }
        }
    }
    UserStaffDA userControl = new UserStaffDA();
    UserStaff user = userControl.getRecordBasedOnID(staffId);
%>
<script>
    function confirmLogout() {
        var logout = confirm("Are you sure you want to logout?");
        if (logout) {
            window.location.href = "logout.jsp";
        } else {
            window.location.href = "staff_profile.jsp";
        }
    }
</script>
<style>
    main {
        margin-top: 120px;
    }
</style>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">      
        <link rel="stylesheet" href="../css/staff_header.css"/>
    </head>
    <body>
        <header class="staff_header">
            <aside class="sidebar">
                <div id="leftside-navigation" class="nano">
                    <ul>
                        <li>
                            <a href="dashboard.jsp"><img src="../image/logo.png" alt="ball" weight="100px" height="100px" class="logo"/></a>
                        </li>
                    </ul>
                    <ul class="nano-content">
                        <li>
                            <a href="staff_product.jsp"><span>Product Management</span></a>
                        </li>
                        <li>
                            <a href="staff_customer.jsp"><span>Customer Management</span></a>
                        </li>
                        <li>
                            <a href="staff_order.jsp"><span>Order Management</span></a>
                        </li>
                        <li>
                            <a href="staff_payment.jsp"><span>Transaction Management</span></a>
                        </li>
                        <li>
                            <a href="staff_rating.jsp"><span>Rating Management</span></a>
                        </li>
                        <li>
                            <a href="staff_faq.jsp"><span>FAQ Management</span></a>
                        </li>
                        <li>
                            <a href="staff_discount.jsp"><span>Discount Management</span></a>
                        </li>
                        <% if (user.getPosition().equals("Manager")) { %>
                            <li>
                                <a href="manager_staff.jsp"><span>Staff Management</span></a>
                            </li>
                            <li>
                                <a href="staff_report.jsp"><span>Report</span></a>
                            </li>
                            <style>
                                main {
                                    margin-top: 0px;
                                }
                            </style>
                        <% } %>
                    </ul>
                </div>
                <main class="bottomBtn">
                    <div class="button profile">
                        <a href="staff_profile.jsp">
                            <% if (!staffId.isEmpty()) { %>
                                <img id="original-picture" src="../image/<%= user.getPictureName() != null ? user.getPictureName() : "defaultProfile.png" %>" alt="Profile Picture" style="width: 23px; height: 23px; margin: 0px;">
                            <% } else { %>
                                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-person" viewBox="0 0 16 16">
                                <path d="M8 8a3 3 0 1 0 0-6 3 3 0 0 0 0 6m2-3a2 2 0 1 1-4 0 2 2 0 0 1 4 0m4 8c0 1-1 1-1 1H3s-1 0-1-1 1-4 6-4 6 3 6 4m-1-.004c-.001-.246-.154-.986-.832-1.664C11.516 10.68 10.289 10 8 10s-3.516.68-4.168 1.332c-.678.678-.83 1.418-.832 1.664z"/>
                                </svg>
                            <% } %>
                            <span>Profile</span>
                        </a>
                    </div>
                    <div class="button logout">
                        <a href="#" onclick="confirmLogout()">
                            <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-box-arrow-right" viewBox="0 0 16 16">
                            <path fill-rule="evenodd" d="M10 12.5a.5.5 0 0 1-.5.5h-8a.5.5 0 0 1-.5-.5v-9a.5.5 0 0 1 .5-.5h8a.5.5 0 0 1 .5.5v2a.5.5 0 0 0 1 0v-2A1.5 1.5 0 0 0 9.5 2h-8A1.5 1.5 0 0 0 0 3.5v9A1.5 1.5 0 0 0 1.5 14h8a1.5 1.5 0 0 0 1.5-1.5v-2a.5.5 0 0 0-1 0z"/>
                            <path fill-rule="evenodd" d="M15.854 8.354a.5.5 0 0 0 0-.708l-3-3a.5.5 0 0 0-.708.708L14.293 7.5H5.5a.5.5 0 0 0 0 1h8.793l-2.147 2.146a.5.5 0 0 0 .708.708z"/>
                            </svg>
                            <span>Logout</span>
                        </a>
                    </div>
                </main>
            </aside>
        </header>
    </body>
</html>
