<%-- 
    Document   : staff_category
    Created on : 1 May 2024, 7:10:28 am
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
        <title>Category</title>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <link href="../css/staff_product_nav.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_category.css" rel="stylesheet" type="text/css"/>
        <link href="../css/record_table.css" rel="stylesheet" type="text/css"/>
        <script src="../js/staff_category.js" type="text/javascript"></script>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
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

            <h1>Category</h1>

            <div class="addNew-bar">
                <button type="button" name="btnAddNew" id='btnAddNew' class="searchBtn">
                    <i class="fa fa-plus" aria-hidden="true"></i>
                    Add
                </button>

                <div id="search-ID">
                    <input type="text" name="ctgID" id="ctgID" placeholder="🔍 Search From Category ID or Category Name"/>
                </div>
            </div>

            <% ArrayList<Category> categoryList = categoryRecord.getAllRecord();
                if (categoryList.isEmpty()) {
            %>
            <br/> <hr style="margin-top: 20px"/> <b id="empty-list">
            Not Category Found. Please add in new category.</b> <br/>
            <% } else { %>

            <section class="table">
                <table class="record-table">
                    <thead>
                        <tr>
                            <th>Category ID</th>
                            <th>Category Name</th>
                            <th>Number of Product Contain</th>
                        </tr>
                    </thead>
                    <tbody class="table-content"></tbody>
                </table>
            </section>

            <%  } %>

            <section class="modal" id="category-modal">
                <form name="add-category" id="add-category" enctype="multipart/form-data">
                    <h1>Add Category</h1>
                    <input type="button" value="&times;" name="closeCtg" id="closeCtg" class="closebtn"/>
                    <table>
                        <tr>
                            <td class="errMsg" id="categoryErrMsg"  colspan="2"></td>
                        </tr>
                        <tr>
                            <td>Category Name: <span class="important">*</span></td>
                            <td><input type="text" name="newCategory" value="" id="newCategory" required/></td>
                        </tr>
                    </table>

                    <div class="btn">    
                        <input type="hidden" name="action" value="addCategory" />                                        
                        <input type="submit" value="Add" name="addCategory" id="addCategory" class="addNew" />
                        <input type="button" value="Cancel" name="cancelAddCategory" id="cancelAddCategory" class="cancelAdd"/>
                    </div>

                </form>
            </section>
        </section>

        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
