<%-- 
    Document   : staff_rating
    Created on : 20 Mar 2024, 3:58:17 pm
    Author     : Wen Ling
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="domain.Product" %>
<%@page import="domain.Rating" %>
<%@page import="domain.UserStaff" %>
<%@page errorPage = "rating_error.jsp" %>
<jsp:useBean id="categoryList" scope="page" class="controller.MaintainProductControl"></jsp:useBean>
<jsp:useBean id="rating" scope="page" class="controller.MaintainRatingControl"></jsp:useBean>
<jsp:useBean id="user" scope="page" class="controller.MaintainUserStaffControl"></jsp:useBean>

<%
    int count = 0;
    boolean empty = false;
    Rating[] search = null;

    // If none of the search parameters are provided, retrieve all records
    if (request.getParameter("startDate") == null
            && request.getParameter("endDate") == null
            && "0".equals(request.getParameter("star"))) {
        search = rating.getAllRecord();
        empty = true;
    }
%>


<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Rating</title>
        <link href="../css/record_table.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="../css/staff_faq_rating.css"/>
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    </head>
    <body>
        <jsp:include page="staff_header.jsp"/>
        <section class="main-content">
            <h1>Rating</h1>
            <form method="get" action="">
                <div class="buttons">
                    <span class="text1">Star Rate:</span>
                    <select class="select" name="star">
                        <option value="0" class="star">
                        </option>
                        <% for (int i = 1; i < 6; i++) {%>
                        <option value="<%= i%>" class="star"> 
                            <%for (int j = 0; j < i; j++) { %> 
                            ★ 
                            <% }%>
                        </option>
                        <% } %>
                    </select>
                    <span style="color:grey;margin-left:20px;">|</span>
                    <span class="text1">Date:</span>
                    <input type="date" class="start-date" name="startDate">
                    <span class="text2">-</span>
                    <input type="date" class="end-date" name="endDate">
                    <button type="submit" class="submit1">
                        <i class="fa fa-search" aria-hidden="true"></i>
                    </button>
                </div>
            </form>

            <section class='table' style="height: 485px;">
                <table class="record-table">
                    <thead>
                        <tr>
                            <th>Username</th>
                            <th style="width:450px;">Product</th>
                            <th>Order ID</th>
                            <th>Rate</th>
                            <th>Date and Time</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%if (empty == true) {%>
                    <script>
                        alert("Please input data at the search method !");
                        window.location.href = "staff_rating.jsp"; // Redirect to staff_rating.jsp
                    </script>
                    <%} else if (request.getParameter("star") == null && request.getParameter("startDate") == null && request.getParameter("endDate") == null) {
                        Rating[] allRating = rating.getAllRecord();
                        for (int i = 0; i < allRating.length; i++) {
                            count++;
                            UserStaff mem = user.selectRecord(allRating[i].getUserID().getUserID());
                            Product prod = categoryList.getProductRecord(allRating[i].getProductID().getProductID());
                    %>
                    <a href="staff_rating_reply.jsp?id=<%=allRating[i].getRatingID()%>">
                        <tr class="record">
                            <td><%=mem.getUsername()%></td>
                            <td><%=prod.getProductID()%> - <%=prod.getProductName()%></td>
                            <td><%=allRating[i].getOrder().getOrderID()%></td>
                            <td>
                                <% for (int j = 0; j < allRating[i].getRate(); j++) { %>
                                <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" fill="currentColor" class="starr" viewBox="0 0 16 16">
                                <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                                </svg>
                                <% }%>
                            </td>
                            <td><%=allRating[i].getDateTimeformat()%></td>
                            <td class="action"  style="display:none;"><%=allRating[i].getRatingID()%></td>
                        </tr>
                    </a>
                    <%}
                    } else if (empty == false) {
                        // Search by date range
                        String startDate = request.getParameter("startDate");
                        String endDate = request.getParameter("endDate");
                        String starParam = request.getParameter("star");

                        // Check if startDate, endDate, and starParam are not empty
                        if (!startDate.isEmpty() && !endDate.isEmpty() && !"0".equals(starParam)) {
                            // Search by star rating and date range
                            int star = Integer.parseInt(starParam);
                            search = rating.searchRatingByRange(star, startDate, endDate);
                        } else if (!startDate.isEmpty() && !endDate.isEmpty()) {
                            // Search by date range
                            search = rating.searchDate(startDate, endDate);
                        } else if (!startDate.isEmpty() && !"0".equals(starParam)) {
                            // Search by star rating and start date
                            int star = Integer.parseInt(starParam);
                            search = rating.searchRateStartDate(star, startDate);
                        } else if (!endDate.isEmpty() && !"0".equals(starParam)) {
                            // Search by star rating and end date
                            int star = Integer.parseInt(starParam);
                            search = rating.searchRateEndDate(star, endDate);
                        } else if (!startDate.isEmpty()) {
                            // Search by start date
                            search = rating.searchStartDate(startDate);
                        } else if (!endDate.isEmpty()) {
                            // Search by end date
                            search = rating.searchEndDate(endDate);
                        } else if (!starParam.isEmpty() && !"0".equals(starParam)) {
                            // Search by star rating
                            int star = Integer.parseInt(starParam);
                            search = rating.searchRate(star);
                        }else{
                            search = null;
                        }
                        if(search.length > 0){
                        for (int i = 0; i < search.length; i++) {
                            count++;
                            UserStaff mem = user.selectRecord(search[i].getUserID().getUserID());
                            Product prod = categoryList.getProductRecord(search[i].getProductID().getProductID());
                    %>
                    <tr class="record">
                        <td><%=mem.getUsername()%></td>
                        <td><%=prod.getProductID()%> - <%=prod.getProductName()%></td>
                        <td><%=search[i].getOrder().getOrderID()%></td>
                        <td>
                            <% for (int j = 0; j < search[i].getRate(); j++) { %>
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" fill="currentColor" class="starr" viewBox="0 0 16 16">
                            <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                            </svg>
                            <% }%>
                        </td>
                        <td><%=search[i].getDateTimeformat()%></td>
                        <td class="action"  style="display:none;"><%=search[i].getRatingID()%></td>
                    </tr>
                    <%}}else{%>
                    <script>
                        alert("The record is not found!");
                        window.location.href = "staff_rating.jsp"; // Redirect to staff_rating.jsp
                    </script>
                    <%}}%>
                    </tbody>
                </table>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp"/>
    </body>
</html>

<script>
    $(document).ready(function () {
        $('.record').click(function () {
            var id = $(this).find(".action").text(); // Retrieve the text content of the hidden <td>
            window.location = 'staff_rating_reply.jsp?id=' + id;
        });

        $('.submit').click(function () {
            if ($(".end-date").val() !== "" && $(".start-date").val() !== "") {
                var endDate = $(".end-date").val();
                var startDate = $(".start-date").val();
                console.log(endDate);
                console.log(startDate);
                if (endDate < startDate) {
                    alert("The end date cannot be earlier than or equal to the start date");
                    var newUrl = window.location.href.split("?")[0];
                    history.replaceState(null, null, newUrl);
                    window.location.href = 'staff_rating.jsp';
                    return false; // Prevent the default form submission
                }
            }
        });

    });
</script>
