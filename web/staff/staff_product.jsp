<%-- 
    Document   : staff_product
    Created on : 22 Mar 2024, 6:47:58 pm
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
            <link href="../css/staff_product.css" rel="stylesheet" type="text/css" />
            <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
            <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
            <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
            <script src="../js/staff_product.js" type="text/javascript"></script>
            <link href="../css/staff_product_nav.css" rel="stylesheet" type="text/css"/>
        </head>
        <body>
        <jsp:include page="staff_header.jsp" />

        <section class="main-content">
            <div id="nav">
                <nav>
                    <ul>
                        <li><a href="staff_product.jsp">Product</a></li>
                        <li><a href="staff_category.jsp">Category</a></li>
                    </ul> 
                </nav>
            </div>

            <h1>Product</h1>

            <div class="addNew-bar">
                <button type="button" name="btnAddNew" id='btnAddNew' class="btn">
                    <i class="fa fa-plus" aria-hidden="true"></i>
                    Add
                </button>

                <div id="search-ID">
                    <input type="text" name="prodID" id="prodID" placeholder="🔍 Search From Product ID or Product Name"/>
                </div>
            </div>

            <% ArrayList<Category> categoryList = categoryRecord.getAllRecord();
                if (categoryList.isEmpty()) {
            %>
            <br/> <hr style="margin-top: 20px"/> <b id="empty-list">
                Not Product Found. Please add in new product.</b> <br/>
            <% } else {%>
            <div class="search-bar">
                <span class="category-bar" >
                    <span class="label">Category: </span>
                    <select id="category-selection">
                        <option value="*">All</option>
                        <c:forEach items="<%= categoryList%>" var="list">
                            <option value="${list.categoryID}">${list.categoryName}</option>
                        </c:forEach>
                    </select>
                </span>

                <span class="ageGroup-bar">
                    <span class="label">Age Group: </span>
                    <select name="ageGroup" id="ageGroup">
                        <option value="*">All</option>
                        <%  String[] ageGroup = {"0-2 Years", "3-4 Years", "5-7 Years", "8+ Years"};
                            for(int i = 0; i < ageGroup.length; i++){ 
                        %>
                        <option value="<%= i + 1 %>"><%= ageGroup[i] %></option>
                        <% } %>
                    </select>
                </span>

                <span class="price-bar">
                    <span class="label">Price (RM): </span>
                    <select name="price" id="price">
                        <option value="*">All</option>
                        <%  double[] priceGroup = {49.99, 99.99, 149.99, 199.99};
                            double previousVal = 0;
                            for(int i = 0; i <= priceGroup.length; i++){
                                String price;
                                if(i != priceGroup.length){
                                    price = String.format("%.2f", priceGroup[i]);
                                } else {
                                    price = "";
                                }
                                if(i == priceGroup.length){
                        %>
                        <option value="200.00">200+</option>
                        <%
                                } else {
                                    if(i ==  0){
                                        previousVal = 0;
                                    } else {
                                        previousVal = priceGroup[i - 1] + 0.01;
                                    }
                                    String previourStr = String.format("%.0f", previousVal);
                        %>
                        <option value="<%= price %>"><%= previourStr + " to " + price %></option>
                        <%  } }%>
                    </select>
                </span>
            </div>
            <hr />
            <% } %>

            <section class="product-display">
                <article class="prod-content"></article>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
