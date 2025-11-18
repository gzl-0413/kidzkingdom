<%-- 
    Document   : category_edit
    Created on : 1 May 2024, 5:03:33 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page errorPage = "category_edit_error.jsp" %>
<%@page import="controller.MaintainProductControl" %>
<%@page import="domain.Category" %>
<%@page import="domain.Product" %>
<%@page import="domain.Pic" %>
<%@page import="java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page import="javax.servlet.RequestDispatcher" %>
<jsp:useBean id="categoryList" scope="page" class="controller.MaintainProductControl"></jsp:useBean>
<jsp:useBean id="ctgRecord" scope="page" class="domain.Category"></jsp:useBean>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Category</title>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_product_nav.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <script src="../js/category_edit.js" type="text/javascript"></script>
        <link href="../css/category_edit.css" rel="stylesheet" type="text/css"/>
        <link href="../css/record_table.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />
        
        <%
            String ctgID = request.getParameter("id");
            ctgRecord = categoryList.getCategoryRecordFromID(ctgID);
            if(ctgRecord == null){
                RequestDispatcher dispatcher = request.getRequestDispatcher("category_edit_error.jsp");
                dispatcher.forward(request, response);
            } else {
        %>
        <section class="main-content">
            <div id="nav">
                <nav>
                    <ul>
                        <li><a href="staff_product.jsp">Product</a></li>
                        <li><a href="staff_category.jsp">Category</a></li>
                    </ul> 
                </nav>
            </div>

            <h1>Category</h1>

            <form class="staff-form" name="ctg-form" id="ctg-form" method="POST" enctype="multipart/form-data">
                <table>
                    <tr>
                        <td colspan="2">
                            <ul class="errMsg" id="ctgErrMsg"></ul>
                        </td>
                    </tr>
                    <tr>
                        <td style="width: 250px;">Category ID: </td>
                        <td>
                            <input type="text" name="diplayCtgID" value="<%= ctgRecord.getCategoryID() %>" disabled="disabled" />
                            <input type="hidden" name="ctgID" value="<%= ctgRecord.getCategoryID() %>" disabled="disabled"/>
                        </td>
                    </tr>
                    <tr>
                        <td>Category Name: <span class="important">*</span></td>
                        <td>
                            <input type="text" name="ctgName" id="ctgName" value="<%= ctgRecord.getCategoryName() %>" disabled="disabled" required />
                        </td>
                    </tr>
                    <tr>
                        <td>Product: </td>
                        <td>
                            <button type="button" name="modifyProd" id='modifyPicBtn' class="extraBtn" onclick="window.location.href = 'staff_product.jsp'">
                                <i class="fa-solid fa-pen-to-square"></i>
                                Modify Product
                            </button>
                            <div class="ctg-prod">
                                <table class="record-table">
                                    <thead>
                                        <tr>
                                            <th>Product ID</th>
                                            <th>Product Picture</th>
                                            <th style="width: 350px;">Product Name</th>
                                        </tr>
                                    </thead>
                                    <tbody class="table-content">
                                        <%
                                            if(!ctgRecord.getProductList().isEmpty()){
                                            String picName = "";
                                            for(Product prod : ctgRecord.getProductList()){
                                                for(Pic pic: prod.getPicList()){
                                                    if(pic.getMainImg()){
                                                        picName = pic.getPicName();
                                                    }
                                                }
                                        %>
                                        <tr>
                                            <td><%= prod.getProductID() %></td>
                                            <td><img src="../image/<%= picName %>" class="prod-img" /></td>
                                            <td><%= prod.getProductName() %></td>
                                        </tr>
                                        <%  } } else {%>
                                        <tr id="notRecord">
                                            <td colspan='3'>Not Product Found</td>
                                        </tr>
                                        <% } %>  
                                    </tbody>
                                </table>
                            </div>
                        </td>
                    </tr>
                </table>

                <div class="btn" id="statusField">
                    <button type="button" name="modify" id="modifyBtn" class="addNew">
                        <i class="fa-solid fa-pen-to-square"></i>
                        Modify Category
                    </button>
                    <button type="button" name="delete" id="delete" class="cancelAdd">
                        <i class="fa-solid fa-trash-can"></i>
                        Delete Product
                    </button>
                    <button type="button" name="exit" id="exit" class="addNew" onclick="window.location.href = 'staff_category.jsp';">
                        <i class="fa-solid fa-right-from-bracket"></i>
                        Exit
                    </button> 
                </div>

                <div class="btn" id="modifyField">
                    <input type="hidden" name="action" value="updateCtg" />
                    <button type="submit" name="modifyProd" id="modifyProd"  class="addNew" >                        
                        Confirm
                    </button>
                    <button type="button" name="cancelModifyProd" id="cancelModifyProd" class="cancelAdd">
                        Cancel
                    </button>
                </div>
            </form>>

        </section>
        <%  } %>
        
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
