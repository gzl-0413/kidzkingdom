<%-- 
    Document   : product_detail
    Created on : 7 Apr 2024, 6:06:34 pm
    Author     : Yuki
--%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="controller.MaintainProductControl" %>
<%@page import="controller.MaintainDiscountControl" %>
<%@ page import="controller.MaintainCartControl" %>
<%@page import="domain.Category" %>
<%@page import="domain.Product" %>
<%@page import="domain.Pic" %>
<%@page import="domain.Discount" %>
<%@page import="domain.PicRating" %>
<%@page import="domain.Rating" %>
<%@page import="domain.UserStaff" %>
<%@page import="java.util.*" %>
<%@ page import="javax.servlet.RequestDispatcher" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="categoryList" scope="page" class="controller.MaintainProductControl"></jsp:useBean>
<jsp:useBean id="prodRecord" scope="page" class="domain.Product"></jsp:useBean>
<jsp:useBean id="ctgRecord" scope="page" class="domain.Category"></jsp:useBean>
<jsp:useBean id="discRecord" scope="page" class="controller.MaintainDiscountControl"></jsp:useBean>
<jsp:useBean id="ratingRecord" scope="page" class="controller.MaintainRatingControl"></jsp:useBean>
<jsp:useBean id="user" scope="page" class="controller.MaintainUserStaffControl"></jsp:useBean>
<%@page errorPage = "product_detail_error.jsp" %>

    <!DOCTYPE html>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
            <title>Product Detail</title>
            <link href="../css/product_detail.css" rel="stylesheet" type="text/css"/>
            <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
            <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
            <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
            <script src="../js/product_detail.js" type="text/javascript"></script>
        </head>
        <body>
        <jsp:include page="customer_header.jsp" /> 

        <%
            String prodID = request.getParameter("id");
            prodRecord = categoryList.getProductRecord(prodID);
            ctgRecord = categoryList.getCategoryRecordFromProduct(prodID);
            Rating[] all = ratingRecord.getRatingBasedOnProductID(prodID);
            if (prodRecord == null) {
                RequestDispatcher dispatcher = request.getRequestDispatcher("product_edit_error.jsp");
                dispatcher.forward(request, response);
            } else {
        %>
        <script>setTitle('<%= prodRecord.getProductName()%>');</script>

        <section class="main-content">
            <div class="directory-bar">
                <a href="homepage.jsp"><i class="fa-solid fa-house" aria-hidden="true"></i></a> 
                <i class="fa-solid fa-chevron-right"></i>
                <a href="customer_product.jsp">Product</a>
                <i class="fa-solid fa-chevron-right"></i>
                <a href="customer_product.jsp?category=<%= ctgRecord.getCategoryID()%>"><%= ctgRecord.getCategoryName()%></a>
                <i class="fa-solid fa-chevron-right"></i>
                <a href="product_detail.jsp?id=<%= prodRecord.getProductID()%>"><%= prodRecord.getProductName()%></a>
            </div>

            <div class="display-img">
                <span id="main-img">
                    <%
                        if (prodRecord.getStock() == 0) {
                    %>
                    <span class="outOfStock">
                        <h2>OUT OF STOCK</h2>
                    </span>
                    <%  }
                        for (Pic pic : prodRecord.getPicList()) {
                            if (pic.getMainImg()) {

                    %>
                    <img src="../image/<%= pic.getPicName()%>" alt=""/>
                    <%
                                String mainPicName = pic.getPicName();
                                request.setAttribute("mainPicName", mainPicName);
                            }
                        }
                    %>
                </span>
                <aside class="img-bar">
                    <c:forEach items="<%= prodRecord.getPicList()%>" var="pic">
                        <img src="../image/${pic.picName}" alt=""/>
                    </c:forEach>
                    <i id="leftArrow" class="arrow fas fa-chevron-left"></i> 
                    <i id="rightArrow" class="arrow fas fa-chevron-right"></i>                     
                </aside>
            </div>

            <%
                double discPrice = 0;
                int discPercetage = 0;
                ArrayList<Discount> discList = discRecord.getNowDiscount();
                if (!discList.isEmpty()) {
                    for (Discount disc : discList) {
                        for (Product discProd : disc.getDiscProdList()) {
                            if (discProd.getProductID().equals(prodRecord.getProductID())) {
                                discPercetage = disc.getDiscPercentage();
                                discPrice = prodRecord.getPrice() * (double) disc.getDiscPercentage() / 100.0;
                            }
                        }
                    }
                }
            %>

            <article class="desc">
                <h2><%= prodRecord.getProductName()%></h2>
                <p id="prodID">
                    Product ID: <%= prodRecord.getProductID()%> - 
                    <a href="#detail">See Details</a>
                </p> <br/>
                <div class="rating">
                    <p id="starRate" class="rateDetail">
                        <%
                            String starRate = String.format("%.2f", ratingRecord.getAverageRating(prodID));
                            int star = (int) ratingRecord.getAverageRating(prodID);
                            double halfStar = ratingRecord.getAverageRating(prodID) - (double) star;
                            int emptyStar = 5 - star;
                            for (int j = 0; j < star; j++) { %>
                        <svg xmlns="http://www.w3.org/2000/svg" width="30" height="30" fill="currentColor" class="star" viewBox="0 0 16 16">
                        <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                        </svg>
                        <%}
                            if (halfStar != 0) {%>
                        <svg xmlns="http://www.w3.org/2000/svg" width="30" height="30" fill="currentColor" class="star" viewBox="0 0 16 16">
                        <path d="M5.354 5.119 7.538.792A.52.52 0 0 1 8 .5c.183 0 .366.097.465.292l2.184 4.327 4.898.696A.54.54 0 0 1 16 6.32a.55.55 0 0 1-.17.445l-3.523 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256a.5.5 0 0 1-.146.05c-.342.06-.668-.254-.6-.642l.83-4.73L.173 6.765a.55.55 0 0 1-.172-.403.6.6 0 0 1 .085-.302.51.51 0 0 1 .37-.245zM8 12.027a.5.5 0 0 1 .232.056l3.686 1.894-.694-3.957a.56.56 0 0 1 .162-.505l2.907-2.77-4.052-.576a.53.53 0 0 1-.393-.288L8.001 2.223 8 2.226z"/>
                        </svg>
                        <%  emptyStar--;
                            }
                            if (emptyStar != 0) {
                                for (int j = 0; j < emptyStar; j++) { %>
                        <svg xmlns="http://www.w3.org/2000/svg" width="30" height="30" fill="currentColor" class="star" viewBox="0 0 16 16">
                        <path d="M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z"/>
                        </svg>
                            <%}
                            }%><span class="avg"><%=starRate%> / 5.00 - 
                            <a href="#review">See Details</a></span></p>
                </div> 
                <br/>
                <hr style="margin-top: 30px;"/>

                <%  if (discPrice != 0) {%>
                <span class="orgPrice">RM <%= String.format("%.2f", prodRecord.getPrice())%></span>
                <h2 class="price" id="discount">RM <%= String.format("%.2f", prodRecord.getPrice() - discPrice)%></h2>
                <span class="percentage">(<%= discPercetage%> % OFF)</span>
                <%  } else {%>
                <h2 class="price">RM <%= String.format("%.2f", prodRecord.getPrice())%></h2>
                <%  } %>    


                <div class="qty-addCart">
                    <span class="qty">
                        Qty
                        <button class="qtyBtn add" onclick="add();"><i class="fa fa-plus" aria-hidden="true"></i></button>
                        <input type="text" name="quantity" id='quantity' value="1" disabled="disabled"/>
                        <button class="qtyBtn minus" onclick="minus();"><i class="fa fa-minus" aria-hidden="true"></i></button>
                    </span>
                    <%
                        if (prodRecord.getStock() == 0) {
                    %>
                    <p id="notStock">Sorry, the product now is out of stock</p>
                    <%
                    } else {
                    %>
                    <form name="add-Cart" id="add-Cart" enctype="multipart/form-data" method="POST"> 
                        <button type="submit" class="addCartBtn">Add to Cart</button>
                        <input type="hidden" id="action" name="action" value="addCart">
                        <input type="hidden" name="productID" id= "productID" value="<%= prodRecord.getProductID()%>"/>
                        <input type="hidden" name="productPrice" id="productPrice" value="<%= prodRecord.getPrice()%>"/>
                        <input type="hidden" name="picName" id="picName" value="<%= request.getAttribute("mainPicName")%>" />
                        <input type="hidden" name="productQuantity" id="productQuantity" value="1"/>
                    </form>
                    <%
                        }
                    %>
                </div>
                <div id="detail">
                    <p><%= prodRecord.getDescribe()%></p>
                </div>
            </article>
            <hr/>
            <section class="review" id="review">
                <h2 class="title">Review<span style="font-size:18px;color:grey;margin-left:10px;vertical-align: 2px;">(<%=all.length%> Review)</span></h2>
                <%if (all.length > 0) {
                    for (int i = 0; i < all.length; i++) {
                        UserStaff users = user.selectRecord(all[i].getUserID().getUserID());
                        PicRating[] pic = null;
                        pic = ratingRecord.getPicRating(all[i].getRatingID());
                %>
                <div class="eachOfReview">
                    <div class="userImg">
                        <img class="imgUser" src="../image/<%= (users.getPictureName() != null) ? users.getPictureName() : "defaultProfile.png"%>" alt="User Image" width="100px" height="100px" />
                    </div>
                    <div class="ratingDetail">
                        <div class="name">
                            <b><%=users.getUsername()%></b>
                        </div>
                        <div class="starUser">
                            <%
                                int empty = 5 - all[i].getRate();
                                for (int j = 0; j < all[i].getRate(); j++) { %>
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" fill="currentColor" class="star" viewBox="0 0 16 16">
                            <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                            </svg>
                            <%}
                                for (int j = 0; j < empty; j++) { %>
                            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" fill="currentColor" class="star" viewBox="0 0 16 16">
                            <path d="M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z"/>
                            </svg>
                            <%}%>
                        </div>
                        <% if (!all[i].getContent().isEmpty()) {%>
                        <div class="content">
                            <%= all[i].getContent()%>
                        </div>
                        <% } %>
                        <%if (pic.length > 0) { %>
                        <span class="img">Images:</span>
                        <%
                            for (int j = 0; j < pic.length; j++) {%>
                        <div class="ratingImg">
                            <img src="../image/<%=pic[j].getPicName()%>" width="10%">
                        </div>
                        <%}
                            }%>
                        <div class="dateTime">
                            <%=all[i].getDateTimeformat()%>
                        </div>
                        <%if (all[i].getReply() != null) {%>
                        <div>
                            <%=all[i].getReply()%>
                        </div>
                        <%}%>
                    </div>
                </div>
                <%} } else {%>
                <div style='margin-left:60px;'>
                    <p style='font-size: 20px;color:grey;'>
                        No rating yet. Let's start ordering products and leave your review to share the ordering experience with other customers.
                    </p>
                </div>
                <%}%>
            </section>
        </section>
        <% }%>
        <script>
            $('#add-Cart').submit(function (event) {
                event.preventDefault();
                console.log("Add to cart is called");

                var formData = new FormData();
                $(this).serializeArray().forEach(function (item) {
                    formData.append(item.name, item.value);
                    console.log(item.value);
                });
                console.log(formData);

                $.ajax({
                    url: 'maintainCartControl',
                    type: 'POST',
                    data: formData,
                    processData: false,
                    contentType: false,
                    success: function (response) {
                        if (response.error) {
                            alert('Error add to cart');
                        } else {
                            alert("Added to cart successfully!");
                            updateCartCount();
                        }
                        console.log(response);
                    },
                    error: function (xhr, status, error) {
                        alert('There is an error in add to cart');
                        console.error('Error', error);
                    }
                });
            });

            function updateCartCount() {
                fetch("maintainCartControl")
                        .then(response => {
                            if (!response.ok) {
                                throw new Error("Network response was not ok");
                            }
                            return response.text();
                        })
                        .then(cartCount => {
                            var cartCountElement = document.getElementById("cartCount");
                            if (cartCountElement) {
                                cartCountElement.textContent = cartCount.trim(); // Update cart count
                            }
                        })
                        .catch(error => {
                            console.error("Fetch error:", error);
                        });
            }
        </script>
        <jsp:include page="customer_footer.jsp" />
    </body>
</html>
