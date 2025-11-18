<%-- 
    Document   : customer_rating_add
    Created on : 9 Apr 2024, 6:29:55 pm
    Author     : User
--%>

<%@page import="domain.Order"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:useBean id="categoryList" scope="page" class="controller.MaintainProductControl"></jsp:useBean>
<jsp:useBean id="order" scope="page" class="controller.MaintainOrderControl"></jsp:useBean>
<%@page import="domain.Product" %>
<%@page import="domain.Pic" %>
<%@page errorPage = "add_rating_error.jsp" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Add Rating</title>
        <link href="../css/customer_rating.css" rel="stylesheet" type="text/css"/>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <script src="../js/customer_rating_add.js" type="text/javascript"></script>
        <link rel="stylesheet" href="//cdnjs.cloudflare.com/ajax/libs/font-awesome/5.13.0/css/all.min.css">
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="customer_header.jsp"/>
        
        <section class="main-content">
        <%
            String prodID = request.getParameter("pid");
            String orderID = request.getParameter("oid");
            Product prod = categoryList.getProductRecord(prodID);
            Order or = order.getOrderEditRecord(orderID);

            if (!prod.getProductID().equals("") && or != null) {
                String picName = "";
                for (Pic pic : prod.getPicList()) {
                    if (pic.getMainImg()) {
                        picName = pic.getPicName();
                    }
                }
        %>
            <h1 style="margin-top:20px">Rating</h1>

            <table class="rating">
                <form action="" method="post" class="add_rating">
                    <tr>
                        <td rowspan="10"><img src="../image/<%= picName%>" class="prodImg" alt=""></td>
                        <td colspan="3"><b style="font-size: 20px;"><%= prod.getProductName()%></b></td>
                    </tr>
                    <tr>
                        <%--jx here--%>
                        <td>Star Rate</td>
                        <td>:</td>
                        <td>
                            <div class="starRating">
                                <input type="radio" name="rating" id="star5" value="5" />
                                <label for="star5"><span class="fa fa-star"></span></label>
                                <input type="radio" name="rating" id="star4" value="4" />
                                <label for="star4"><span class="fa fa-star"></span></label>
                                <input type="radio" name="rating" id="star3" value="3" />
                                <label for="star3"><span class="fa fa-star"></span></label>
                                <input type="radio" name="rating" id="star2" value="2" />
                                <label for="star2"><span class="fa fa-star"></span></label>
                                <input type="radio" name="rating" id="star1" value="1" />
                                <label for="star1"><span class="fa fa-star"></span></label>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>Comment</td>
                        <td>:</td>
                        <td><textarea id="comment" class="comment" name="comment" rows="4" cols="50"></textarea></textarea></td>
                    </tr>
                    <tr>
                        <td>
                            Add Picture(s):<br/>
                            <small>**Allow maximum 3 pictures</small>
                        </td>
                        <td>:</td>
                        <td>
                            <input type="file" id="images" name="images" multiple accept="image/jpeg, image/png, image/jpg" />
                            <div class="image-display"></div>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="3">
                            <div style="float:right">
                                <input type="hidden" name="actions" value="add"/>
                                <input type="hidden" name="prodID" value="<%=prodID%>"/>
                                <input type="hidden" name="oid" value="<%=orderID%>"/>
                                <input type="submit" value="Add" class="submit"/>
                                <input type="button" value="Cancel" class="go_back">
                            </div>
                        </td>
                    </tr>
                </form>
            </table>
        <%} else {%>
        <h1  style="margin-top:20px">Rating</h1>
        <section class="modal">
            <div class="modal-content">
                <h1>Error</h1>
                <p>Unable to add the review</p>
                <%--jx pls put the page got review button--%>
                <button type="button" name="close" class="close-btn" onclick="window.location.href = 'purchase_history.jsp'">
                    Close
                </button>
            </div>
        </section>
        <%}%>
        
        </section>
        <jsp:include page="customer_footer.jsp"/>
    </body>
</html>
