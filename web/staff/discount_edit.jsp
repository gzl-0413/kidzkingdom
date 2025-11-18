<%-- 
    Document   : discount_edit
    Created on : 2 May 2024, 6:32:12 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page errorPage="discount_edit_error.jsp" %>
<%--<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>--%>
<%@page import="javax.servlet.RequestDispatcher" %>
<%@page import="java.util.*" %>
<%@page import="java.time.*" %>
<%@page import="java.io.*" %>
<%@page import="controller.MaintainProductControl" %>
<%@page import="controller.MaintainDiscountControl" %>
<%@page import="domain.Discount" %>
<%@page import="domain.Category" %>
<%@page import="domain.Product" %>
<%@page import="domain.Pic" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="discRecord" scope="page" class="controller.MaintainDiscountControl"></jsp:useBean>
<jsp:useBean id="categoryRecord" scope="page" class="controller.MaintainProductControl"></jsp:useBean>
<jsp:useBean id="disc" scope="page" class="domain.Discount"></jsp:useBean>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Discount</title>
        <link href="../css/record_table.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
        <link href="../css/discount_edit.css" rel="stylesheet" type="text/css"/>
        <link href="../css/select_disc_prod.css" rel="stylesheet" type="text/css"/>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <script src="../js/select_disc_prod.js" type="text/javascript"></script>
        <script src="../js/discount_edit.js" type="text/javascript"></script>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />

        <%
            String discID = request.getParameter("id");
            disc = discRecord.getDiscRecord(discID);

            if(disc == null){
        %>
        <script>window.location.href = 'discount_edit_error.jsp';</script>
        <%  } else { %>
        
        <section class="main-content">
            <section class="modify-disc">
                <h1>Discount</h1>

                <form class="staff-form" name="modifyDisc" id="modifyDisc" method="POST" enctype="multipart/form-data">
                    <table>
                        <tr>
                            <td colspan="2">
                                <ul class="errMsg" id="errMsg"></ul>
                            </td>
                        </tr>
                        <tr>
                            <td>Promotion Picture</td>
                            <td>
                                <span class="discImg">
                                    <img src="../image/<%= disc.getPic() %>" />
                                </span>
                                <%  LocalDate today = LocalDate.now();
                                    if(!disc.getStartDate().isBefore(today)) {
                                %>
                                <button type="button" name="modifyPicBtn" id='modifyPicBtn' class="extraBtn">
                                    <i class="fa-solid fa-pen-to-square"></i>
                                    Modify Picture
                                </button>
                                <%  } %>
                            </td>
                        </tr>
                        <tr>
                            <td>Discount ID: </td>
                            <td>
                                <input type="text" name="diplayDiscID" value="<%= disc.getDiscID() %>" disabled="disabled" />
                                <input type="hidden" name="discID" value="<%= disc.getDiscID() %>" disabled="disabled"/>
                            </td>
                        </tr>
                        <tr>
                            <td>Delivery Fee: <span class="important">*</span></td>
                            <td>
                                <input type="radio" name="deliveryFee" id="free" value="true" <% if(disc.getFreeDelivery()) {%> checked <% } %> disabled />
                                <label for="free">Free</label>
                                <input type="radio" name="deliveryFee" id="charge" value="false" <% if(!disc.getFreeDelivery()) {%> checked <% } %> disabled/>
                                <label for="charge">Chargeable</label>
                            </td>
                        </tr>
                        <tr>
                            <td style="width: 350px;">Discount Percentage (%): <span
                                    class="important">*</span></td>
                            <td>
                                <input type="number" name="discPercentage" min="0" step="1" value="<%= disc.getDiscPercentage() %>" disabled />
                            </td>
                        </tr>
                        <tr>
                            <td>Minimum Spend (RM): <span
                                    class="important">*</span></td>
                            <td>
                                <input type="number" name="minSpend" min="0" step="0.10" value="<%= disc.getMinSpend() %>" disabled />
                            </td>
                        </tr>
                        <tr>
                            <td>Discount Start Date: <span
                                    class="important">*</span></td>
                            <td>
                                <input type="date" name="startDate" value="<%= disc.getStartDate() %>" disabled />
                            </td>
                        </tr>
                        <tr>
                            <td>Discount End Date: <span
                                    class="important">*</span></td>
                            <td>
                                <input type="date" name="endDate" value="<%= disc.getEndDate() %>" disabled />
                            </td>
                        </tr>
                        <tr>
                            <td>Discount Product: <span class="important">*</span></td>
                            <td>
                                <button type="button" class="extraBtn" id="select-prod-btn" <%  if(disc.getStartDate().isBefore(today)) { %> disabled <%  } %> >
                                    <i class="fa-solid fa-pen-to-square"></i>
                                    Modify Discount Product
                                </button>
                                <span class="label"><%= disc.getDiscProdList().size() %> Product(s) Selected</span>
                                <br />
                                <div class="disc-prod">
                                    <table class="record-table" id="display-prod">
                                        <thead>
                                            <tr>
                                                <th>Product ID </th>
                                                <th>Product Picture</th>
                                                <th>Product Name</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <%  String mainPic = "";
                                                for(Product prod: disc.getDiscProdList()){
                                                    for (Pic pic : prod.getPicList()) {
                                                        if (pic.getMainImg()) {
                                                            mainPic = pic.getPicName();
                                                        }
                                                    }
                                            %>
                                            <tr>
                                                <td><%= prod.getProductID() %></td>
                                                <td><img class="prod-img" src="../image/<%= mainPic %>" /></img>
                                                <td><%= prod.getProductName() %></td>
                                            </tr>
                                            <%  } %>
                                        </tbody>
                                    </table>
                                </div>
                            </td>
                        </tr>
                    </table>

                    <div class="btn" id="statusField">
                    <%  if(!disc.getStartDate().isBefore(today)) { %>
                        <button type="button" name="modify" id="modifyBtn" class="addNew">
                            <i class="fa-solid fa-pen-to-square"></i>
                            Modify Discount
                        </button>
                        <button type="button" name="delete" id="delete" class="cancelAdd">
                            <i class="fa-solid fa-trash-can"></i>
                            Delete Discount
                        </button>
                    <%  } %>
                        <button type="button" name="exit" id="exit" class="addNew" onclick="window.location.href = 'staff_discount.jsp';">
                            <i class="fa-solid fa-right-from-bracket"></i>
                            Exit
                        </button> 
                    </div>

                    <div class="btn" id="modifyField">
                        <input type="hidden" name="action" value="updateDisc" />
                        <button type="submit" name="modifyDisc" id="modifyDisc"  class="addNew" >                        
                            Confirm
                        </button>
                        <button type="button" name="cancelModifyDisc" id="cancelModifyDisc" class="cancelAdd">
                            Cancel
                        </button>
                    </div>
                </form>
            </section>

            <section class="modal" id="modifyPic-modal">
                <form name="modifyPicForm" id="modifyPicForm" enctype="multipart/form-data">
                    <h1>Discount Picture</h1>
                    <input type="button" value="&times;" name="closePic" id="closePic" class="closebtn"/>
                    <table>
                        <tr>
                            <td style="width: 150px;">Promotion Picture: <span class="important">*</span><br/>                            
                            </td>
                            <td>
                                <input type="file" id="discImg" name="discImg" accept="image/jpeg, image/png, image/jpg" required />
                                <div class="img-display"></div>
                            </td>
                        </tr>
                    </table>

                    <div class="btn">
                        <input type="hidden" name="discID" value="<%= disc.getDiscID() %>" />
                        <input type="hidden" name="action" value="modifyPic" />
                        <input type="submit" value="Confirm" name="modifyPic" id="modifyPic" class="addNew" />
                        <input type="button" value="Cancel" name="cancelModifyPic" id="cancelModifyPic" class="cancelAdd"/>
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
                        <input type="hidden" name="action" value="updateDiscProd" />
                        <input type="hidden" name="discID" id="discID" value="<%= disc.getDiscID() %>"/>
                        <input type="submit" value="Confirm" name="confirm" id="confirm" class="addNew" />
                        <input type="button" value="Cancel" name="cancelAdd" id="cancelAddProd" class="cancelAdd" />
                    </div>
                </form>
                <% } %>
            </section>

        </section>

        <% } %>

        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
