<%-- 
    Document   : product_edit
    Created on : 29 Apr 2024, 5:58:07 am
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
<jsp:useBean id="categoryList" scope="page" class="controller.MaintainProductControl"></jsp:useBean>
<jsp:useBean id="prodRecord" scope="page" class="domain.Product"></jsp:useBean>
<jsp:useBean id="ctgRecord" scope="page" class="domain.Category"></jsp:useBean>
<%@page errorPage = "product_edit_error.jsp" %>
<%@page import="javax.servlet.RequestDispatcher" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Product</title>
        <link href="../css/staff_product_nav.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
        <link href="../css/product_edit.css" rel="stylesheet" type="text/css"/>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <script src="../js/product_edit.js" type="text/javascript"></script>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />

        <%
            String prodID = request.getParameter("id");
            prodRecord = categoryList.getProductRecord(prodID);
            ctgRecord = categoryList.getCategoryRecordFromProduct(prodID);
            String mainPic = "";
            if(prodRecord == null){
                RequestDispatcher dispatcher = request.getRequestDispatcher("product_edit_error.jsp");
                dispatcher.forward(request, response);
            } else {
                for (Pic pic : prodRecord.getPicList()) {
                    if (pic.getMainImg()) {
                        mainPic = pic.getPicName();
                    }
                }
        %>
        <script>setTitle('<%= prodRecord.getProductName()%>');</script>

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

            <form class="staff-form" name="prod-form" id="prod-form" method="POST" enctype="multipart/form-data">
                <table>
                    <tr>
                        <td colspan="2">
                            <ul class="errMsg" id="productErrMsg"></ul>
                        </td>
                    </tr>
                    <tr>
                        <td style="width: 250px;">Main Picture: </td>
                        <td id="mainPic">
                            <img src="../image/<%= mainPic %>" /> 
                        </td>
                    </tr>
                    <tr>
                        <td>Description Picture(s): </td>
                        <td>
                            <aside class="img-bar">
                                <%
                                    for(Pic pic: prodRecord.getPicList()){
                                        if(!pic.getPicName().equals(mainPic)){ 
                                %>
                                <img src="../image/<%= pic.getPicName() %>" alt=""/>
                                <%
                                        }
                                    }
                                %>                            
                                <i id="leftArrow" class="arrow fas fa-chevron-left"></i> 
                                <i id="rightArrow" class="arrow fas fa-chevron-right"></i>
                            </aside>
                            <button type="button" name="modifyPicBtn" id='modifyPicBtn' class="extraBtn">
                                <i class="fa-solid fa-pen-to-square"></i>
                                Modify Picture
                            </button>
                        </td>
                    </tr>
                    <tr>
                        <td>Product ID: </td>
                        <td>
                            <input type="text" name="diplayProdID" value="<%= prodRecord.getProductID() %>" disabled="disabled" />
                            <input type="hidden" name="prodID" value="<%= prodRecord.getProductID() %>" disabled="disabled"/>
                        </td>
                    </tr>
                    <tr>
                        <td>Product Name: <span class="important">*</span></td>
                        <td>
                            <input type="text" name="productName" value="<%= prodRecord.getProductName() %>" disabled="disabled" required />
                        </td>
                    </tr>
                    <tr>
                        <td>Product Description: <span class="important">*</span></td>
                        <td>
                            <textarea name="productDescription" rows="20" cols="80" disabled="disabled" required>
                                <%= prodRecord.getDescribe() %>
                            </textarea>
                        </td>
                    </tr>
                    <tr>
                        <td>Category: <span class="important">*</span></td>
                        <td>
                            <div class="output">
                                <input type="text" name="displayCtg" value="<%= ctgRecord.getCategoryName() %>" disabled="disabled" />
                            </div>
                            <div class="selection">
                                <select name="category" id="category" disabled>
                                    <% ArrayList<Category> list = categoryList.getAllRecord();
                                        if (list.isEmpty()) {
                                    %>
                                    <option value="">No Category</option>
                                    <% } else {
                                        for(Category ctg : list){ 
                                            if(ctg.getCategoryID().equals(ctgRecord.getCategoryID())){
                                    %>
                                    <option value="<%= ctg.getCategoryID() %>" selected><%= ctg.getCategoryName() %></option>
                                        <% } else { %>
                                    <option value="<%= ctg.getCategoryID() %>"><%= ctg.getCategoryName() %></option>
                                    <%  } } } %>
                                </select>

                                <button type="button" name="btnAddNew" id='btnAddNew' class="extraBtn">
                                    <i class="fa fa-plus" aria-hidden="true"></i>
                                    Add
                                </button>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>Price (RM) : <span class="important">*</span></td>
                        <td>
                            <input type="number" name="price" min="0" step="0.10" value="<%= prodRecord.getPrice() %>" disabled required/>                            
                        </td>
                    </tr>
                    <tr>
                        <td>Balance in Stock : <span class="important">*</span></td>
                        <td>
                            <input type="number" name="stock" min="0" step="1" value="<%= prodRecord.getStock() %>" disabled required/>
                        </td>
                    </tr>
                    <tr>
                        <td>Age Group: <span class="important">*</span></td>
                        <td>
                            <div class="output">
                                <input type="text" name="displayAgeGroup" value="<%= prodRecord.ageGroupStr(prodRecord.getAgeGroup()) %>" disabled="disabled" />
                            </div>
                            <div class="selection">
                                <select name="ageGroup" disabled>
                                    <%  for(int i = 1; i < 5; i++){ 
                                            if(prodRecord.getAgeGroup() == i){
                                    %>
                                    <option value="<%= i %>" selected><%= prodRecord.ageGroupStr(i) %></option>
                                    <%      } else { %>
                                    <option value="<%= i %>"><%= prodRecord.ageGroupStr(i) %></option>
                                    <% } } %>
                                </select>
                            </div>
                        </td>
                    </tr>
                </table>

                <%-- copy the class='btn' code below and put it in your form after the table --%>
                <div class="btn" id="statusField">
                    <button type="button" name="modify" id="modifyBtn" class="addNew">
                        <i class="fa-solid fa-pen-to-square"></i>
                        Modify Product
                    </button>
                    <button type="button" name="delete" id="delete" class="cancelAdd">
                        <i class="fa-solid fa-trash-can"></i>
                        Delete Product
                    </button>
                    <button type="button" name="exit" id="exit" class="addNew" onclick="window.location.href = 'staff_product.jsp';">
                        <i class="fa-solid fa-right-from-bracket"></i>
                        Exit
                    </button> 
                </div>

                <div class="btn" id="modifyField">
                    <input type="hidden" name="action" value="updateProd" />
                    <input type="hidden" name="oldCtg" value="<%= ctgRecord.getCategoryID() %>" />
                    <button type="submit" name="modifyProd" id="modifyProd"  class="addNew" >                        
                        Confirm
                    </button>
                    <button type="button" name="cancelModifyProd" id="cancelModifyProd" class="cancelAdd">
                        Cancel
                    </button>
                </div>
            </form>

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
            
            <section class="modal" id="modifyPic-modal">
                <form name="modifyPicForm" id="modifyPicForm" enctype="multipart/form-data">
                    <h1>Product Picture</h1>
                    <input type="button" value="&times;" name="closePic" id="closePic" class="closebtn"/>
                    <table>
                        <tr>
                            <td style="width: 250px;">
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
                    </table>

                    <div class="btn">
                        <input type="hidden" name="prodID" value="<%= prodRecord.getProductID() %>" />
                        <input type="hidden" name="action" value="modifyPic" />
                        <input type="submit" value="Confirm" name="modifyPic" id="modifyPic" class="addNew" />
                        <input type="button" value="Cancel" name="cancelModifyPic" id="cancelModifyPic" class="cancelAdd"/>
                    </div>
                </form>
            </section>
        </section>
        <% } %>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
