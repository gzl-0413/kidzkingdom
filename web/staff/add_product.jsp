<%-- 
    Document   : add_product
    Created on : 4 Apr 2024, 9:36:08 pm
    Author     : Yuki
--%>

<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="controller.MaintainProductControl" %>
<%@page import="domain.Category" %>
<%@page import="java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="categoryList" scope="session" class="controller.MaintainProductControl"></jsp:useBean>

    <!DOCTYPE html>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1">
            <title>Add New Product</title>
            <link href="../css/add_prooduct.css" rel="stylesheet" type="text/css"/>
            <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
            <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
            <script src="../js/add_product.js" type="text/javascript"></script>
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

            <h1>New Product</h1>

            <form name="add-product" id="add-product" method="POST" enctype="multipart/form-data">
                <table>
                    <tr>
                        <td colspan="2">
                            <ul class="errMsg" id="productErrMsg"></ul>
                        </td>
                    </tr>
                    <tr>
                        <td style="width: 250px;">Product Name: <span class="important">*</span></td>
                        <td><input type="text" name="productName" value="" required /></td>
                    </tr>
                    <tr>
                        <td>Product Description: <span class="important">*</span></td>
                        <td><textarea name="productDescription" rows="20" cols="80" required></textarea></td>
                    </tr>
                    <tr>
                        <td>
                            Product Main Picture: <span class="important">*</span><br/>                            
                        </td>
                        <td>
                            <input type="file" id="mainImg" name="mainImg" accept="image/jpeg, image/png, image/jpg" required />
                            <div class="main-image-display"></div>
                        </td>
                    </tr>
                    <tr>
                        <td>
                            Product Description Picture(s): <span class="important">*</span><br/>
                            <small>**Allow multiple product pictures</small>
                        </td>
                        <td>
                            <input type="file" id="images" name="images" multiple accept="image/jpeg, image/png, image/jpg" />
                            <div class="image-display"></div>
                        </td>
                    </tr>
                    <tr>
                        <td>Category: <span class="important">*</span></td>
                        <td>
                            <select name="category" id="category">
                                <% ArrayList<Category> list = categoryList.getAllRecord();
                                    if (list.isEmpty()) {
                                %>
                                <option value="">No Category</option>
                                <% } else {%>
                                <c:forEach items="<%= list%>" var="list">
                                    <option value="${list.categoryID}">${list.categoryName}</option>
                                </c:forEach>
                                <% }%>
                            </select>

                            <button type="button" name="btnAddNew" id='btnAddNew'>
                                <i class="fa fa-plus" aria-hidden="true"></i>
                                Add
                            </button>
                        </td>
                    </tr>
                    <tr>
                        <td>Price (RM) : <span class="important">*</span></td>
                        <td><input type="number" name="price" min="0" step="0.10" required/></td>
                    </tr>
                    <tr>
                        <td>Balance in Stock: <span class="important">*</span></td>
                        <td><input type="number" name="stock" min="0" step="1" required/></td>
                    </tr>
                    <tr>
                        <td>Age Group: <span class="important">*</span></td>
                        <td>
                            <select name="ageGroup">
                                <option value="1">0-2 Years</option>
                                <option value="2">3-4 Years</option>
                                <option value="3">5-7 Years</option>
                                <option value="4">8+ Years</option>
                            </select>
                        </td>
                    </tr>
                </table>

                <div class="btn">
                    <input type="hidden" name="action" value="addProduct" />
                    <input type="submit" value="Add" name="addProduct" id="addProduct" class="addNew"/>
                    <input type="button" value="Cancel" name="cancelAddProduct" id="cancelAddProduct" class="cancelAdd"/>
                </div>

            </form>

            <section class="modal" id="category-modal">
                <form name="add-category" id="add-category" enctype="multipart/form-data">
                    <h1>Add Category</h1>
                    <input type="button" value="&times;" name="closebtn" id="closebtn"/>
                    <table>
                        <tr>
                            <td class="errMsg" id="categoryErrMsg"  colspan="2"></td>
                        </tr>
                        <tr>
                            <td style="width: 200px">Category Name: <span class="important">*</span></td>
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
