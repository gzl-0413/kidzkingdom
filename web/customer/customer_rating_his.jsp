<%-- 
    Document   : customer_rating
    Created on : 22 Mar 2024, 8:32:18 pm
    Author     : Wen Ling
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="domain.Product" %>
<%@page import="domain.Rating" %>
<%@page import="domain.Pic" %>
<%@ page import="org.apache.commons.lang3.StringUtils" %>
<%@ page language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<jsp:useBean id="categoryList" scope="page" class="controller.MaintainProductControl"></jsp:useBean>
<jsp:useBean id="rating" scope="page" class="controller.MaintainRatingControl"></jsp:useBean>
<%@ page import="javax.servlet.http.Cookie" %>
<%@ page errorPage = "his_not_found.jsp" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>My Review</title>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
        <style>
            .main-content{
                font-size: 16px;
                font-family: "Times New Roman";
            }
            .review-history{
                margin: 20px 40px; /* Horizontal centering */
                display: flex;
                justify-content: center; /* Vertical centering */
            }
            .exit{
                margin:10px;
                clear:both;
            }
            .exitbtn{
                color: red;
            }
            .eachOfHistory{
                margin:0 15px 30px 15px;
                float:left;
                width: 380px;
                height: 200px;
                border: 3px solid black;
                padding: 10px;
                border-radius: 20px;
            }

            .everyHistory{
                margin: 50px 10px 10px 50px;
                float:left;
            }
            .detail{
                font-size: 14px;
            }
            .hisBtn{
                font-family: Verdana, sans-serif;
                clear:both;
                border: 20px;
                margin: 20px 0 5px 40px;
                font-size: 14px;
                padding-bottom: 20px;
            }
            .mod,.del,.vdetail{
                margin: 0 10px;
                color:white;
                padding: 10px;
                border-radius: 60px;
                font-family: 'Times New Roman', Times, serif;
                text-align: center;
                border-radius: 5px;
                font-weight: bold;
                font-size: 18px;
            }
            .starRating{
                padding: 10px 0;
            }
            .star{
                color:yellow;
            }
            .prodImg{
                width: 30%;
                border-radius: 20%;
                float:left;
                margin-right: 30px;
                margin-bottom: 20px;
            }
            h1 {
                text-align: center;
                font-family: Verdana, sans-serif;
                font-size: 60px;
                font-variant: small-caps;
                margin: 40px 0 -20px 0;
                padding: 0;
            }

            .prod{
                text-align: justify;
            }
        </style>
    </head>
    <body>
        <jsp:include page="customer_header.jsp"/>
        <section class="main-content">
            <%
                String userId = null;
                Cookie[] cookies = request.getCookies();
                if (cookies != null) {
                    for (Cookie cookie : cookies) {
                        if (cookie.getName().equals("UserID")) { // Replace "userID" with the name of your cookie
                            userId = cookie.getValue();
                            break;
                        }
                    }
                }
                Rating[] all = null;
                if (userId != null) {
                    all = rating.getRecordBasedUserID(userId);
            %>
            <h1>My Review</h1>
            <div class="review-history">
                <div class="everyHistory">
                    <%
                        if (all.length > 0) {
                            for (int i = 0; i < all.length; i++) {
                                Product prod = categoryList.getProductRecord(all[i].getProductID().getProductID());
                                String picName = "";
                                int maxLength = 70;
                                for (Pic pic : prod.getPicList()) {
                                    if (pic.getMainImg()) {
                                        picName = pic.getPicName();
                                    }
                                }
                    %>
                    <div class="eachOfHistory">
                        <div class="prodImgDiv">
                            <img src="../image/<%= picName%>" class="prodImg" alt="" width="100px" height="140px">
                        </div>
                        <div class="prod">
                            <%= StringUtils.abbreviate(prod.getProductName(), maxLength)%>
                        </div>
                        <div class="starRating">
                            <%
                                int emptyStar = 5 - all[i].getRate();
                                for (int j = 0; j < all[i].getRate(); j++) { %>
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" fill="currentColor" class="star" viewBox="0 0 16 16">
                            <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                            </svg>
                            <%}
                                for (int j = 0; j < emptyStar; j++) { %>
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" fill="currentColor" class="star" viewBox="0 0 16 16">
                            <path d="M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z"/>
                            </svg>
                            <%}%>
                        </div>
                        <div class="detail"><%= all[i].getDateTimeformat()%></div>
                        <div class="hisBtn">
                            <div class="part1" style="float:left">
                                <a href="customer_rating_detail.jsp?id=<%=all[i].getRatingID()%>&pid=<%=all[i].getProductID().getProductID()%>" class="vdetail">View Detail</a>
                            </div>
                            <div class="part2" style="float:left">
                                <%
                                    boolean check = rating.checkDateTime(all[i].getDateTime());
                                    if (!check) {
                                %>
                                <a href="customer_rating_mod.jsp?id=<%=all[i].getRatingID()%>&pid=<%=all[i].getProductID().getProductID()%>" class="mod">Modify</a>
                                <a href="customer_rating_his.jsp?id=<%=all[i].getRatingID()%>" class="del">Delete</a>
                                <% }%>
                            </div>
                        </div>
                    </div>
                    <%
                        }
                    } else {
                    %>
                    <section class="main-content">
                        <section class="modal">
                            <div class="modal-content">
                                <h1 style="font-size:38px;margin-bottom: 20px;">No record of review !</h1>
                                <p>Go to My Order (completed status order) to write your review</p>
                                <%--jx pls put the My Order jsp--%>
                                <button type="button" name="close" class="close-btn" onclick="window.location.href = '#'">
                                    Close
                                </button>
                            </div>
                        </section>
                    </section>
                    <% }
                    } else {%>
                    <section class="main-content">
                        <section class="modal">
                            <div class="modal-content">
                                <h1>Error</h1>
                                <p>Please login your account !!</p>
                                <button type="button" name="close" class="close-btn" onclick="window.location.href = 'customer_login.jsp'">
                                    Close
                                </button>
                            </div>
                        </section>
                    </section>
                    <%}%>
                </div>
            </div>
        </section>
        <jsp:include page="customer_footer.jsp"/>
    </body>
</html>

<script>
    window.onload = function () {
        var elements = document.getElementsByClassName("eachOfHistory");
        var detbtn = document.getElementsByClassName("vdetail");
        var colors = ["#48b681", "#f07e56", "#4d9de8"];

        for (var i = 0; i < elements.length; i++) {
            (function (i) {
                var color = colors[i % colors.length];
                elements[i].style.borderColor = color;

                detbtn[i].style.backgroundColor = color;
                detbtn[i].addEventListener('mouseenter', function () {
                    this.style.backgroundColor = "#e8b651";
                });
                detbtn[i].addEventListener('mouseleave', function () {
                    this.style.backgroundColor = color;
                    this.style.color = 'white';
                    this.style.borderColor = color;
                });

                if (elements[i].querySelector('.mod')) {
                    var modbtn = elements[i].querySelector('.mod');
                    modbtn.style.backgroundColor = color;
                    modbtn.addEventListener('mouseenter', function () {
                        this.style.backgroundColor = "#e8b651";
                    });
                    modbtn.addEventListener('mouseleave', function () {
                        this.style.backgroundColor = color;
                        this.style.color = 'white';
                        this.style.borderColor = color;
                    });
                }

                if (elements[i].querySelector('.del')) {
                    var delbtn = elements[i].querySelector('.del');
                    delbtn.style.backgroundColor = color;
                    delbtn.addEventListener('mouseenter', function () {
                        this.style.backgroundColor = "#e8b651";
                    });
                    delbtn.addEventListener('mouseleave', function () {
                        this.style.backgroundColor = color;
                        this.style.color = 'white';
                        this.style.borderColor = color;
                    });
                }
            })(i);
        }
    };
    $(document).ready(function () {
        // Handle click event on delete button
        $(document).on('click', '.del', function (event) {
            event.preventDefault(); // Prevent default action of the link
            var rid = $(this).attr('href').split('=')[1]; // Extract review ID from href attribute
            var confirmDelete = confirm("Are you sure you want to delete this review?");
            // Check user's response
            if (confirmDelete) {
                $.ajax({
                    url: 'MaintainRatingControl', // URL to the server-side script that handles deletion
                    type: 'GET',
                    data: {id: rid},
                    success: function (response) {
                        // Handle success response
                        alert('Review deleted successfully!');
                        // Redirect to the same page
                        window.location.href = 'customer_rating_his.jsp';
                    },
                    error: function (xhr, status, error) {
                        // Handle error response
                        alert('An error occurred while deleting review: ' + error);
                    }
                });
            } else {
                return false;
            }
        });
    });

</script>
