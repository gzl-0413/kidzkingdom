<%--
    Document : add_discount
    Created on : 21 Apr 2024, 9:31:49 am
    Author : Yuki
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
        <title>Add New Discount</title>
        <link rel="stylesheet"
            href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
        <script
            src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <link href="../css/add_discount.css" rel="stylesheet" type="text/css" />
        <script src="../js/add_discount.js" type="text/javascript"></script>
        <link href="../css/record_table.css" rel="stylesheet" type="text/css" />
        <link href="../css/select_disc_prod.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
        <script src="../js/select_disc_prod.js" type="text/javascript"></script>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />

        <section class="main-content">
            <section id="add-new-discount">
                <h1>Add New Discount</h1>

                <form class="staff-form" name="add-discount" id="add-discount" method="POST" enctype="multipart/form-data">
                    <table>
                        <tr>
                            <td colspan="2">
                                <ul class="errMsg" id="errMsg"></ul>
                            </td>
                        </tr>
                        <tr>
                            <td>Delivery Fee: <span class="important">*</span></td>
                            <td>
                                <input type="radio" name="deliveryFee" id="free" value="true" />
                                <label for="free">Free</label>
                                <input type="radio" name="deliveryFee" id="charge" value="false" />
                                <label for="charge">Chargeable</label>
                            </td>
                        </tr>
                        <tr>
                            <td style="width: 350px;">Discount Percentage (%): <span
                                    class="important">*</span></td>
                            <td>
                                <input type="number" name="discPercentage"
                                    min="0" step="1" required />
                            </td>
                        </tr>
                        <tr>
                            <td>Minimum Spend (RM): <span
                                    class="important">*</span></td>
                            <td>
                                <input type="number" name="minSpend" min="0"
                                    step="0.10" required />
                            </td>
                        </tr>
                        <tr>
                            <td>Discount Start Date: <span
                                    class="important">*</span></td>
                            <td>
                                <input type="date" name="startDate" required />
                            </td>
                        </tr>
                        <tr>
                            <td>Discount End Date: <span
                                    class="important">*</span></td>
                            <td>
                                <input type="date" name="endDate" required />
                            </td>
                        </tr>
                        <tr>
                            <td>Promotion Picture: <span
                                    class="important">*</span></td>
                            <td>
                                <input type="file" id="discImg" name="discImg" accept="image/jpeg, image/png, image/jpg" required />
                                <div class="img-display"></div>
                            </td>
                        </tr>
                        <tr>
                            <td>Discount Product: <span class="important">*</span></td>
                            <td>
                                <button type="button" class="select-prod-btn">Select Discount Product</button>
                                <span class="label"></span>
                                <br />
                                <div class="disc-prod"></div>
                            </td>
                        </tr>
                    </table>

                    <div class="btn">
                        <input type="hidden" name="action" value="addDiscount" />
                        <input type="submit" value="Add" name="addDiscount" id="addDiscount" class="addNew" />
                        <input type="button" value="Cancel" name="cancelAdd" id="cancelAddDiscount" class="cancelAdd" />
                    </div>
                </form>
            </section>

            <section id="select-disc-prod">
                <h1>Select Discount Product</h1>

                <% ArrayList<Category> categoryList = categoryRecord.getAllRecord();
                    if (categoryList.isEmpty()) {
                %>
                <br/> <hr style="margin-top: 20px"/> <b id="empty-list">
                    Not Product Found. Please go to Product Management to add new product.</b> <br />
                    <button type="button" onclick="window.location = 'staff_product.jsp'" id="changeLocation" class="btn">
                        Go to Product Management
                    </button>
                <% } else { %>
                <div class="addNew-bar">
                    <div id="search-ID">
                        <form name="searchProdID" id="searchProdID">
                            <input type="text" name="prodID" id="prodID" placeholder="Search From Product ID"/>
                            <button type="submit" name="searchID" id="searchID" class="searchBtn">
                                <i class="fa fa-search" aria-hidden="true"></i>
                            </button>
                        </form>
                    </div>
                </div>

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

                <form name="select-prod" id="select-prod" enctype="multipart/form-data" method="POST">
                    <section class="table">
                        <table class="record-table">
                            <thead>
                                <th>
                                    <input type="checkbox" name="checkAll" id="checkAll" value="*" />
                                    <label for="checkAll">All</label>
                                </th>
                                <th>Product ID</th>
                                <th style="width: 400px">Product Name</th>
                                <th>Product Picture</th>
                                <th>Product Price (RM)</th>
                                <th>Age Group</th>
                            </thead>
                            <tbody class="table-content"></tbody>
                        </table>
                    </section>

                    <div class="btn">
                        <input type="hidden" name="action" value="selectProd" />
                        <input type="hidden" name="discID" id="discID" value=""/>
                        <input type="submit" value="Confirm" name="confirm" id="confirm" class="addNew" />
                        <input type="button" value="Cancel" name="cancelAdd" id="cancelAddProd" class="cancelAdd" />
                    </div>
                </form>
                <% } %>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
