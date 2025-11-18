<%-- 
    Document   : homepage
    Created on : 18 Mar 2024, 8:52:15 pm
    Author     : Wen Ling
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="domain.Category" %>
<%@page import="domain.Product" %>
<%@page import="domain.Pic" %>
<%@page import="domain.UserStaff"%>
<%@page import="da.UserStaffDA"%>
<%@page import="java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page import="org.apache.commons.lang3.StringUtils" %>
<%@ page language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<jsp:useBean id="categoryList" scope="session" class="controller.MaintainProductControl"></jsp:useBean>
<%@page import="controller.MaintainProductControl" %>
<%@page import="controller.MaintainDiscountControl" %>
<%@page import="domain.Discount" %>
<jsp:useBean id="discRecord" scope="page" class="controller.MaintainDiscountControl"></jsp:useBean>
<jsp:useBean id="top5Prod" scope="page" class="controller.MaintainOrderControl"></jsp:useBean>

    <!DOCTYPE html>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
            <title>Homepage</title>
            <script src="../js/google_afterLogin.js" defer type="module"></script>
            <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
            <style>
                h1{
                    text-align: center;
                }
                .text{
                    color:white;
                    background-color: #76ded1;
                    border: 2px solid white;
                    clear: both;
                    margin: 40px auto 40px auto;
                    padding: 10px;
                    font-size: 20px;
                    text-align: center;
                    width: 1200px;
                    border-radius: 49% 51% 52% 48% / 82% 0% 100% 18%;
                }
                .num{
                    font-size: 40px;
                    text-align: center;
                    clear:both;
                    margin:10px;
                }
                .imageWrapper {
                    display: inline-block;
                    margin-left: 20px;
                    margin-bottom: -30px;
                }
                .prodImg{
                    border-radius: 30px;
                }
                h2{
                    font-size:18px;
                    text-align: justify;
                    display:flex;
                    align-items: center;
                    justify-content: center;
                }
                .sales{
                    margin: 20px 0 20px 30px;
                }
                .topSales{
                    width: 220px;
                    height: 340px;
                    float:left;
                    border: 5px solid black;
                    padding: 0 10px;
                    border-radius: 20px;
                    margin: 0 20px 50px 10px;
                }
                .toysProd{
                    margin-left: 260px;
                }

                .toysProdImg1,.toysProdImg2{
                    border: 5px solid white;
                    border-radius: 20px;
                    width: 80%;
                }

                .promotion {
                    width: 80%;
                    border: 5px solid white;
                    border-radius: 20px;
                    margin: 20px 0 20px 160px;
                }

                .category {
                    width: 70%;
                    margin: 20px 260px;
                    font-size: 20px;
                    text-transform: uppercase;
                    font-weight: bold;
                    font-family: Verdana, sans-serif;
                }

                .categoryForEach{
                    width: 200px;
                    height: 200px;
                    border-radius: 50%;
                    display: flex;
                    align-items: center;
                    float:left;
                    margin: 10px 20px 30px 20px;
                    border-radius: 50%;
                    position: relative;
                }
                
                .categoryForEach a{
                    display: block;
                    width: 200px;
                    height: 200px;
                    border-radius: 50%;
                    align-content: center;
                    justify-content: center;
                }
                
                .category_list{
                    text-align: center;
                    width:100%;
                    color:white;
                }
                .category_list:hover{
                    color:black;
                }
                a.buttons,a.buttonss{
                    margin: 0 10px;
                    padding: 30px;
                    font-family: 'Times New Roman', Times, serif;
                    text-align: center;
                    font-weight: bold;
                    font-size: 30px;
                }
                .buttonHomePage{
                    margin:20px 0 0 450px;
                }
                .buttons{
                    border: 5px solid #4d9de8;
                    background-color: white;
                    color: #4d9de8;
                }
                .buttonss{
                    background-color: #4d9de8;
                    color: white;
                }
                .buttons:hover{
                    background-color: #4d9de8;
                    color: white;
                }
                .buttonss:hover{
                    border: 5px solid #4d9de8;
                    background-color: white;
                    color: #4d9de8;
                }
                p{
                    font-size: 40px;
                }
                .second{
                    font-size:20px;
                    margin-top:-40px;
                }
                a.buttons{
                    border-radius: 49% 51% 52% 48% / 82% 0% 100% 18%;
                }
                a.buttonss{
                    border-radius: 49% 51% 52% 48% / 0% 100% 0% 100% ;
                }
            </style>
            <% String alertMessage = (String) request.getAttribute("alertMessage"); 
                    System.out.println("alertMessage" + alertMessage);
                    if (alertMessage != null && !alertMessage.isEmpty()) { %>
                <script type="text/javascript">
                    var confirmation = confirm('<%= alertMessage %>');
                    if (confirmation) {
                        window.location.href = "customer_updatePassword.jsp";
                    } else {
                        window.location.href = "homepage.jsp";
                    }
                </script>
            <% } 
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
                if (userId != null && !userId.isEmpty()) {
                    UserStaffDA userControl = new UserStaffDA();
                    UserStaff user = userControl.getRecordBasedOnID(userId);
                    if (user.getPassword() == null || user.getPassword().isEmpty()) { %>
                        <script>
                            alert("Please complete your profile before purchasing any product.");
                            window.location.href = "customer_googleUpdate.jsp";
                        </script>
                  <% } 
                } %>
        </head>
        <body>
        <jsp:include page="customer_header.jsp"/>
        <section class="main-content">
            <div class="content">
                <div class="slideshow-container">
                    <div class="photos">
                        <img src="../image/homepage.png" alt="Homepage" class="promotion" width="1175px" height="279px">
                    </div>
                    <%
                        ArrayList<Discount> discList = discRecord.getAllDiscountRecord();
                        if (!discList.isEmpty()) {
                            for(Discount disc: discList){
                    %>
                    <div class="photos">
                        <img class="promotion" src="../image/<%= disc.getPic()%>" alt="Promotion" width="1175px" height="279px"/>
                    </div>
                    <%}
                        }%>
                </div>
            </div>
            <div class="buttonHomePage">
                <a href="#toysProd" class="buttonss">Top Sales</a>
                <a href="#category" class="buttons">Toys Category</a>
            </div>
            <div class="text">
                <p>Toys that build creativity and captivate the imagination<img src="../image/ball.png" alt="ball" weight="30px" height="30px"/></p>
                <p class="second">Make learning fun with the best toys in Malaysia</p>
            </div>
            <%
                Map<String, Integer> salesMap = top5Prod.product();
                if (salesMap != null && !salesMap.isEmpty()) {
            %>
            <div class="toysProd" id="toysProd">
                <img src="../image/topSale.png" alt="" class="toysProdImg1"/>
            </div>
            <div class="sales">
                <%
                    // Call the method to get the top 5 products
                    Map<String, Integer> top5Products = top5Prod.top5(salesMap);
                    int i = 0;
                    // Check if the top5Products map is not null and not empty
                    if (top5Products != null && !top5Products.isEmpty()) {
                        for (Map.Entry<String, Integer> entry : top5Products.entrySet()) {
                            i++;
                            Product prod = categoryList.getProductRecord(entry.getKey());
                            String picName = "";
                            int maxLength = 70;
                            for (Pic pic : prod.getPicList()) {
                                if (pic.getMainImg()) {
                                    picName = pic.getPicName();
                                }
                            }
                %>
                <div class="topSales">
                    <div class="num"><%=i%></div>
                    <div class="imageWrapper">
                        <img src="../image/<%= picName%>" class="prodImg" alt="" width="180px" height="180px">
                    </div>
                    <div style="display: none;" class="action"><%=entry.getKey()%></div>
                    <h2><%= StringUtils.abbreviate(prod.getProductName(), maxLength)%></h2>
                </div>
                <%}

                } else {
                %>
                <h1>No record!!</h1>
                <%
                    }

                %>
            </div>
            <%}%>
            <% ArrayList<Category> list = categoryList.getAllRecord();
                if (list.isEmpty()) {
            %>
            <div class="categoryForEach">
                <h2>No Category</h2>
            </div>
            <% } else {
                int i = 0;%>
            <div class="toysProd">
                <img src="../image/toyProd.png" alt="" class="toysProdImg2" id="category"/>
            </div>
            <div class="category">
                <c:forEach items="<%= list%>" var="list">
                    <% ++i;
                        if (i % 3 == 0) {%>
                    <div class="categoryForEach">
                        <a href="customer_product.jsp?category=${list.categoryID}" class="category_list">${list.categoryName}</a>
                    </div>
                    <%} else {%>
                    <div class="categoryForEach">
                        <a href="customer_product.jsp?category=${list.categoryID}" class="category_list">${list.categoryName}</a>
                    </div>
                    <%}%>
                </c:forEach>
                <% }%>
            </div>
        </section>
        <jsp:include page="customer_footer.jsp"/>
    </body>
</html>


<script>
    let slideNumber = 0;
    showSlides();

    function showSlides() {
        let i;
        let slides = document.getElementsByClassName("photos");
        for (i = 0; i < slides.length; i++) {
            slides[i].style.display = "none";
        }
        slideNumber++;
        if (slideNumber > slides.length) {
            slideNumber = 1;
        }
        slides[slideNumber - 1].style.display = "block";
        setTimeout(showSlides, 2000);
    }

    window.onload = function () {
        var borders = document.getElementsByClassName("topSales");
        var h1s = document.querySelectorAll(".num");
        var h2s = document.querySelectorAll(".topSales h2");
        var elements = document.getElementsByClassName("categoryForEach");
        var colors = ["#76ded1", "#48b681", "#f07e56", "#4d9de8"];

        for (var i = 0; i < borders.length; i++) {
            (function (i) {
                var color = colors[i % colors.length];
                borders[i].style.borderColor = color;
                h1s[i].style.color = color;
                h2s[i].style.color = color;
                h2s[i].style.textShadow = "1px 1px #b6b6b8";

                borders[i].addEventListener('click', function () {
                    this.style.backgroundColor = color;
                    this.style.borderColor = 'white';
                    h1s[i].style.color = 'white';
                    h2s[i].style.color = 'white';
                    var id = this.querySelector(".action").textContent;
                    window.location = 'product_detail.jsp?id=' + id;
                });
                borders[i].addEventListener('mouseenter', function () {
                    this.style.backgroundColor = color;
                    this.style.borderColor = 'white';
                    h1s[i].style.color = 'white';
                    h2s[i].style.color = 'white';
                });
                borders[i].addEventListener('mouseleave', function () {
                    this.style.backgroundColor = 'white';
                    this.style.borderColor = color;
                    h1s[i].style.color = color;
                    h2s[i].style.color = color;
                });

            })(i);
        }
        ;

        for (var i = 0; i < elements.length; i++) {
            var color = colors[i % colors.length];
            elements[i].style.backgroundColor = color;
            elements[i].style.boxShadow = "0 0 10px " + color; // Add a shadow to create a bubble-like effect
        }
    };
</script>
