<%-- 
    Document   : customer_product
    Created on : 7 Apr 2024, 6:06:20 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="controller.MaintainProductControl" %>
<%@page import="domain.Category" %>
<%@page import="domain.Product" %>
<%@page import="domain.Pic" %>
<%@page import="java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="categoryRecord" scope="page" class="controller.MaintainProductControl"></jsp:useBean>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Product</title>
        <link href="../css/customer_product.css" rel="stylesheet" type="text/css"/>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
        <script src="../js/customer_product.js" type="text/javascript"></script>
    </head>
    <body>
        <jsp:include page="customer_header.jsp" /> 

        <section class="main-content">
            <div class="heading">
                <a href="customer_product.jsp">
                    <img src="../image/product_heading.png" alt="product"/>
                </a>
            </div>

            <%
                ArrayList<Category> categoryList = categoryRecord.getAllRecord();
                if (categoryList.isEmpty()) {
            %>
            <div id="empty-list">
                <b >Sorry, Not Product Found </b> <br/>
                <span id="linkHome"><a href="homepage.jsp">Back To Home?</a></span>
            </div>
            
            <%  } else { %>
            <section class="search">
                <input type="text" id="search" name="search" placeholder="🔍 Enter Product ID or Product Name want to search" />
            </section>

            <aside class="search-bar">
                <div class="main-bar">
                    <button class="main-list" onclick="showList('ctg');">
                        Category <span class="drop-bar" id="ctgList-bar"><i class="fa-solid fa-angle-down"></i></span>
                    </button>
                    <div id="category-bar" class="drop-down-list">
                        <p>
                            <input type="checkbox" class="chkBox" name="ctgType" id="allCtg" value="*" checked/>
                            <label for="allCtg">All</label>
                        </p>
                        <c:forEach items="<%= categoryList %>" var="list">
                            <p>                                    
                                <input type="checkbox" class="chkBox" name="ctgType" id="${list.categoryID}" value="${list.categoryID}" />                                    
                                <label for="${list.categoryID}">${list.categoryName}</label>
                            </p>
                        </c:forEach>
                    </div>

                    <button class="main-list" onclick="showList('age');">
                        Age Group <span class="drop-bar" id="ctgList-bar"><i class="fa-solid fa-angle-down"></i></span>
                    </button>
                    <div id="age-bar" class="drop-down-list">
                        <p>
                            <input type="checkbox" class="chkBox" name="ageGroup" id="allAge" value="*" checked/>
                            <label for="allAge">All</label>
                        </p>
                        <%  String[] ageGroup = {"0-2 Years", "3-4 Years", "5-7 Years", "8+ Years"};
                                for(int i = 0; i < ageGroup.length; i++){ %>
                        <p>
                            <input type="checkbox" class="chkBox" name="ageGroup" id="<%= ageGroup[i] %>" value="<%= i + 1 %>" />
                            <label for="<%= ageGroup[i] %>"><%= ageGroup[i] %></label>
                        </p>
                        <%  } %>
                    </div>

                    <button class="main-list" onclick="showList('price');">
                        Price <span class="drop-bar" id="ctgList-bar"><i class="fa-solid fa-angle-down"></i></span>
                    </button>
                    <div id="price-bar" class="drop-down-list">
                        <p>
                            <input type="checkbox" class="chkBox" name="priceGroup" id="allPrice" value="*" checked/>
                            <label for="allPrice">All</label>
                        </p>
                        <%  double[] priceGroup = {49.99, 99.99, 149.99, 199.99};
                            for(int i = 0; i <= priceGroup.length; i++){       
                                String price;
                                if(i != priceGroup.length){
                                    price = String.format("%.2f", priceGroup[i]);
                                } else {
                                    price = "";
                                }
                                if(i == 0){
                        %>
                        <p>
                            <input type="checkbox" class="chkBox" name="priceGroup" id="<%= price %>" value="<%= price %>" />
                            <label for="<%= price %>">RM 0 to <%= price %></label>
                        </p>  
                        <%  } else if (i == priceGroup.length) { %>
                        <p>
                            <input type="checkbox" class="chkBox" name="priceGroup" id="200.00" value="200.00" />
                            <label for="200.00">RM 200+</label>
                        </p>
                        <%  } else {
                                double previousVal = priceGroup[i - 1] + 0.01;
                                String previourStr = String.format("%.0f", previousVal);
                        %>
                        <p>
                            <input type="checkbox" class="chkBox" name="priceGroup" id="<%= price %>" value="<%= price %>" />
                            <label for="<%= price %>">RM <%= previourStr + " to " + price %></label>
                        </p>
                        <%  } }%>
                    </div>
                </div>
            </aside>

            <section class="product-display"></section>
            <% } %>
        </section>

        <jsp:include page="customer_footer.jsp" />
    </body>
</html>
