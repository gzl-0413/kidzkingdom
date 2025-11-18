<!--
Document   : cart_checkout
Created on : Mar 22, 2024, 10:02:38 PM
Author     : Chloe
-->
<%@ page import="domain.Cart" %>
<%@ page import="domain.Discount" %>
<%@ page import="domain.Product" %>
<%@ page import="controller.MaintainCartControl" %>
<%@ page import="controller.MaintainProductControl" %>
<%@ page import="controller.MaintainUserStaffControl" %>
<%@ page import="java.util.*" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.Map" %>
<%@ page import="javax.servlet.http.*" %>
<%@ page import="java.time.*" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="userDet" scope="page" class="domain.UserStaff" />
<!DOCTYPE html>
<html>
    <head>
        <title>Shopping Cart</title>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css">
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/js/bootstrap.min.js"></script>
        <link href="../css/cart.css" rel="stylesheet" type="text/css"/>
        <script src="../js/cart.js" type="text/javascript"></script>
        <script src="../js/set_password.js" type="text/javascript"></script>
    </head>
    <body>
        <jsp:include page="customer_header.jsp" />
        <style>
            .cust_header {
                margin: 0 !important;
                width: 98.945% !important;
                overflow: unset !important;
            }
            .logo img {
                vertical-align: unset;
            }
            .btn {
                padding: 0 !important;
                border: none !important;
            }
            body {
                box-sizing: unset !important;
                margin: 0 !important;
            }
        </style>
        <section class="main-content">
            <div class="heading">
                <a href="cart.jsp">
                    <img src="../image/cart_header.jpeg" alt="Cart"/>
                </a>
            </div>
            <%
                MaintainUserStaffControl mainUserControl = new MaintainUserStaffControl();
                Cookie[] cookieUser = request.getCookies();
                String userID = null;
                String username = null;

                if (cookieUser != null) {
                    for (Cookie cookie : cookieUser) {
                        if ("UserID".equals(cookie.getName())) {
                            userID = cookie.getValue();
                            break;
                        }
                    }
                }

                if (userID != null) {
                    userDet = mainUserControl.selectRecord(userID);
                    username = userDet.getUsername();

                    System.out.println("USER ID IN COOKIES IS " + userID);
                    System.out.println("USERNAME IN COOKIES IS " + username);
                }
            %> 
            <input type="hidden" name="userCookie" id="userCookie" value="<%= username%>" />
            <section class="shopping-cart dark">
                <div class="container-fluid">
                    <div class="row">
                        <div class="col-lg-9">
                            <div class="cart" id="cart-modal">
                                <form name="update-Cart" id="update-Cart" enctype="multipart/form-data" method="POST">
                                    <table class="table table-shopping-cart">
                                        <thead class="text-muted">
                                            <tr class="small text-uppercase">
                                                <th scope="col">Products</th>
                                                <th scope="col" style="width: 120px;">Price</th>
                                                <th scope="col" style="width: 120px;">Quantity</th>
                                                <th scope="col" style="width: 120px;">Total</th>                                    
                                                <th scope="col" style="width: 120px;"></th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:choose>
                                                <c:when test="${empty sessionScope.cartSession}">
                                                <td colspan="5" style="text-align: center;">NO ITEMS IN THE CART</td>
                                                <script>
                                                    $(document).ready(function () {
                                                        alert('There is no items in the cart. Please shop to add items into the cart.');
                                                        window.location.href = 'customer_product.jsp'; // Redirect to continue shopping page
                                                    });
                                                </script>
                                            </c:when>
                                            <c:otherwise>
                                                <c:forEach items="${sessionScope.cartSession}" var="cartItem"> 
                                                    <c:set var="discountPercent" value="${cartItem.discountPercentage}" />
                                                    <c:set var="minSpend" value="${cartItem.minSpend}" />
                                                    <c:set var="itemID" value="${cartItem.id}" />
                                                    <%
                                                        MaintainProductControl mainProductControl = new MaintainProductControl();
                                                        String productId = (String) pageContext.getAttribute("itemID");
                                                        String productName = mainProductControl.getProductRecord(productId).getProductName();
                                                    %>
                                                    <tr>
                                                        <td>
                                                            <input type="hidden" id="indexCart_${cartItem.id}" name="indexCart" value="${cartItem.id}">
                                                            <figure class="itemside align-items-center">
                                                                <div class="aside">
                                                                    <img class="img-sm" src="../image/${cartItem.picName}" alt="ProductImage" height="250" weight="250"/>
                                                                </div>
                                                                <figcaption class="info"> 
                                                                    <a href="#" class="title text-dark" data-abc="true"><%= productName%></a>
                                                                </figcaption>
                                                            </figure>
                                                        </td>
                                                        <td style="text-align: center;">
                                                            <input type="hidden" id="deliverBoolean" name="deliverBoolean" value="${cartItem.freeDeliver}">
                                                            <input type="hidden" id="minValue" name="minValue" value="${minSpend}">
                                                            <c:choose>
                                                                <c:when test="${discountPercent == 0}">
                                                                    <span class="cart-price" id="cart-price">RM ${String.format("%.2f", cartItem.price)}</span>
                                                                    <span class="price" id="discount" style="display: none;">RM ${String.format("%.2f", cartItem.price * (1 - discountPercent))}</span>
                                                                </c:when>
                                                                <c:otherwise>
                                                                    <span class="cart-price" id="cart-price" style="text-decoration: line-through; -webkit-text-decoration-color: red; text-decoration-color: red;">RM ${String.format("%.2f", cartItem.price)}</span>
                                                                    <br/>
                                                                    <span class="price" id="discount">RM ${String.format("%.2f", cartItem.price * (1 - discountPercent))}</span>
                                                                </c:otherwise>
                                                            </c:choose>
                                                        </td>
                                                        <td id="cart-qty" style="text-align: center;">
                                                            <input type="number" min="1" class="form-control text-center" id="quantityCart" name="quantityCart" value="${cartItem.quantity}">
                                                        </td>
                                                        <td id="totalItemPrice" style="text-align: center;">
                                                            <c:choose>
                                                                <c:when test="${discountPercent == 0}">
                                                                    <span class="totalItemPrice">RM ${String.format("%.2f", cartItem.price * cartItem.quantity)}</span>
                                                                </c:when>
                                                                <c:otherwise>
                                                                    <span class="totalItemPrice">RM ${String.format("%.2f", (cartItem.price * (1 - discountPercent)) * cartItem.quantity)}</span>
                                                                </c:otherwise>
                                                            </c:choose>
                                                        </td>
                                                        <td id="cart-btn" style="text-align: center; cursor: pointer;"> 
                                                            <button id="deleteBtn" name="deleteBtn" class="deleteBtn btn-light">Remove</button>
                                                        </td>
                                                    </tr>
                                                </c:forEach>
                                            </c:otherwise>      
                                        </c:choose>
                                        </tbody>
                                    </table>
                                    <div class="button-container">
                                        <button type="submit" class="btn-outline-dark-2" name="updateBtn" id="updateBtn" style="margin: 20px; width: 200px;">
                                            UPDATE CART
                                            <i class="fa">&#xf021;</i>
                                            <input type="hidden" name="action" id="action" value="addProduct" />
                                        </button>  
                                    </div>
                                </form>

                                <div class="summary summary-cart">
                                    <table class="table table-summary">
                                        <tbody>
                                            <tr class="summary-total">
                                                <td>Subtotal (incl. discount): </td>
                                                <td style="text-align: right;">
                                                    <span class="price" id="subTotal" style="font-weight: normal;">RM 0.00</span>
                                                </td>
                                            </tr>
                                            <tr class="summary-total">
                                                <td>Discount: </td>
                                                <td>
                                                    <span class="price" id="discountPrice" style="font-weight: normal;">- RM 0.00</span>
                                                </td>
                                            </tr>
                                            <tr class="summary-total">
                                                <td>Shipping Fee Estimation
                                                    <select id="state" name="state">
                                                        <option selected>Select Shipping Types :</option>
                                                        <option value="Standard">Standard Shipping</option>
                                                        <option value="Express">Express Shipping</option>
                                                    </select>
                                                </td>
                                                <td>
                                                    <input type="hidden" id="minVal" value="" />
                                                    <span class="price" id="shipPrice" style="font-weight: normal;">RM 0.00</span>
                                                </td>
                                            </tr>
                                        </tbody>
                                    </table>
                                    <button type="button" name="chkOutBtn" id="chkOutBtn" class="btn-outline-dark-2 btn-block mb-3" style="border: #c96 1px solid; background-color: transparent; color: #c96; cursor: pointer;" onmouseover="this.style.backgroundColor = '#c96'; this.style.color = 'white';" onmouseout="this.style.backgroundColor = 'transparent'; this.style.color = '#c96';">
                                        PROCEED TO CHECK OUT
                                    </button>
                                    <a href="/assignment/customer/customer_product.jsp" class="btn-outline-dark-2 btn-block mb-3" style="border: #c96 1px solid; background-color: transparent; color: #c96; cursor: pointer;" onmouseover="this.style.backgroundColor = '#c96'; this.style.color = 'white';" onmouseout="this.style.backgroundColor = 'transparent'; this.style.color = '#c96';">
                                        <span>CONTINUE SHOPPING</span>
                                        <i class="fa">&#xf178;</i>
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </section>
            <section class="modal" id="checkout-modal" style="display: none;">
                <form name="submit-user" id="submit-user" enctype="multipart/form-data">
                    <table>
                        <tr>                            
                            <td colspan="2" style="text-align: right;">                                 
                                <input type="button" value="&times;" name="closebtn" id="closebtn"/>
                            </td>
                        </tr>
                        <tr>
                            <td>Username: <span class="important">*</span></td>
                            <td><input type="text" name="newUser" value="" id="newUser" required autofocus/></td>
                        </tr>
                        <tr>
                            <td>Password: <span class="important">*</span></td>
                            <td><input type="password" name="password" value="" id="password" required/></td>
                        </tr>
                        <tr>
                            <td class="errMsg" id="categoryErrMsg"  colspan="2">
                            </td>
                        </tr>
                    </table>

                    <div class="confirmOutBtn">
                        <label class="toggle-checkbox">
                            <input type="checkbox" onclick="togglePasswordVisibility()">
                            <span class="custom-checkbox"></span> Show Password
                        </label>
                        <br/>
                        <input type="hidden" name="action" value="verifyUser" />
                        <input type="submit" value="Submit" name="submitUser" value="verifyUser" id="submitUser" class="addNew" />
                        <input type="reset" value="Cancel" name="cancelSubmitUser" id="cancelSubmitUser" class="cancelAdd"/>
                    </div>
                </form>
            </section> 
        </section>
        <jsp:include page="customer_footer.jsp" />
        <script>
            $('.deleteBtn').click(function (event) {
                event.preventDefault();
                var indexCart = $(this).closest('tr').find('[name="indexCart"]').val();
                var formData = {
                    indexCart: indexCart,
                    action: 'deleteProduct'
                };
                console.log('DELETED > ' + formData.indexCart);
                //confirm to delete
                if (confirm("Are you sure you want to remove this product from cart?")) {
                    $.ajax({
                        url: 'maintainCartControl',
                        type: 'POST',
                        data: formData,
                        success: function (response) {
                            if (response.error) {
                                alert('Error deleting item');
                            } else {
                                updateTotal();
                                alert("Item deleted successfully!");
                            }
                            console.log(response);
                            window.location.reload();
                        },
                        error: function (xhr, status, error) {
                            alert('There is an error in deleting item');
                            console.error('Error', error);
                        }
                    });
                } else {
                    console.log('Remove cancelled by user.');
                }
            });

            $('#update-Cart').submit(function (event) {
                event.preventDefault();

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
                            alert('Error updating cart');
                        } else {
                            updateTotal();
                            alert("Cart updated successfully!");
                            console.log(quantityCart);
                        }
                        console.log(response);
                        window.location.reload();
                    },
                    error: function (xhr, status, error) {
                        alert('There is an error in updating cart');
                    }
                });
            });
        </script>
    </body>
</html>
