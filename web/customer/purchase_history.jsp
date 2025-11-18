<%-- 
    Document   : purchase_history
    Created on : Apr 26, 2024, 3:21:54 AM
    Author     : Chloe
--%>

<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="domain.Order" %>
<%@ page import="domain.Product" %>
<%@ page import="domain.UserStaff" %>
<%@ page import="da.ProductDA" %>
<%@ page import="da.UserStaffDA" %>
<%@ page import="da.OrderDA" %>
<%@ page import="controller.MaintainOrderControl" %>
<%@ page import="java.util.*" %>
<%@ page import="javax.servlet.http.*" %>
<%@ page import="javax.servlet.ServletException" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="java.io.IOException" %>
<%@ page import="java.time.*" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="orderControl" scope="page" class="controller.MaintainOrderControl" />
<jsp:useBean id="rating" scope="page" class="controller.MaintainRatingControl" />
<!DOCTYPE html>
<html>
    <head>
        <title>My Purchase</title>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css"">
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.0/jquery.min.js"></script>
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/js/bootstrap.min.js"></script>
        <link href="../css/purchase_history.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="customer_header.jsp" />
        <style>
            .cust_header{
                height: 95px !important;
                width: 1455px !important;
                margin: 0px !important;
            }

            .navMenu{
                position: relative;
                bottom: 2px;
                right: 1.5px;
            }

            .btn{
                position: relative;
                bottom: 7px;
                right: -3.5px !important;
                padding-right: 1px;
            }

            #userPic{
                width: 69.5px !important;
                height: 69.5px !important;
                position: relative;
                top: -21.5px !important;
                right: 0.5px;
            }

            #cartCount{
                position: relative;
                top: -7.5px;
            }

            .dropdown-content{
                margin-top: -14px !important;
            }

            .logo img {
                vertical-align: unset;
            }
        </style>
        <section class="main-content">
            <%
                Cookie[] cookieUser = request.getCookies();
                String userID = null;

                if (cookieUser != null) {
                    for (Cookie cookie : cookieUser) {
                        if ("UserID".equals(cookie.getName())) {
                            userID = cookie.getValue();
                            break;
                        }
                    }
                }

                if (userID != null) {
                    try {
                        // Call the getAllStatusOrder method from MaintainOrderControl
                        orderControl.getAllStatusOrder(request, response, userID);
                    } catch (ServletException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            %> 
            <input type="hidden" name="userCookie" id="userCookie" value="<%= userID%>" />
            <section class="shopping-history dark">
                <h1>Purchase History</h1>
                <div class="container-fluid">      
                    <div class="col-md-12">
                        <label id="startLabel" for="startDate">Start Date:</label>
                        <input type="date" id="startDate" name="startDate">
                        <label id="startLabel" for="endDate">End Date:</label>
                        <input type="date" id="endDate" name="endDate">
                        <button type="button" id="searchByDate" style="z-index: 0">Search</button>
                    </div>
                    <div class="row">
                        <div class="history" id="history-modal">
                            <table class="table table-shopping-history table-header" style="margin-bottom: 0; table-layout: fixed;">
                                <tr class="text-uppercase">
                                    <th scope="col" id="allOrder">All</th>
                                    <th scope="col" id="Shipping">To Ship</th>
                                    <th scope="col" id="Delivery">To Receive</th>
                                    <th scope="col" id="Completed">Completed</th> 
                                </tr>
                            </table>
                        </div>
                    </div>
                    <div class="product-row">
                        <div class="product" id="product-modal">
                            <table class="table table-shopping-history table-product">   
                                <tbody>
                                    <c:choose>
                                        <c:when test="${empty sessionScope.orderProductSession}">
                                            <tr>
                                                <td colspan="7" style="text-align: center;">NO ITEMS IN THE PURCHASE HISTORY</td>
                                            </tr>
                                        </c:when>
                                        <c:otherwise> 
                                            <c:forEach var="orderDetail" items="${sessionScope.orderProductSession}">
                                                <tr style="border-top: 4px solid rgba(0,0,0,.125); border-bottom: 4px solid rgba(0,0,0,.125)">
                                                    <th scope="col" colspan="2" style="text-align: left;">Payment ID : ${orderDetail[1].paymentID}</th>
                                                        <c:set var="orderDate" value="${orderDetail[1].payDT}" /> 
                                                        <%
                                                            LocalDateTime orderDateTime = (LocalDateTime) pageContext.getAttribute("orderDate");
                                                            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
                                                            String formattedDate = formatter.format(orderDateTime);
                                                        %>
                                                    <th scope="col" colspan="2" style="width: 250px;">Date: <%= formattedDate%></th>
                                                    <th scope="col" style="width: 200px;">Status : ${orderDetail[0].orderStatus}</th>
                                                </tr>
                                                <tr style="border-top: 4px solid rgba(0,0,0,.125)">
                                                    <th colspan="2">Product Info</th>
                                                    <th>Price</th>
                                                    <th>Quantity</th>
                                                </tr>
                                                <c:forEach var="productDetail" items="${orderDetail[2]}">
                                                    <tr>
                                                        <td><img src="../image/${productDetail.picName}" alt="Image of ${productDetail.productName}" class="img-sm" height="250" weight="250"/></td>
                                                        <td style="text-align:left;">${productDetail.productName}</td>
                                                        <td>RM ${String.format("%.2f", productDetail.price)}</td>
                                                        <td>${productDetail.quantity}</td>
                                                        <td style="width: 50px; text-align: center;">
                                                            <c:if test="${orderDetail[0].orderStatus eq 'Completed' and not rating.validRating(orderDetail[0].orderID, productDetail.productID)}">
                                                                <div style="margin: auto; display: flex; justify-content: center; align-items: center;">   
                                                                    <button data-product-id="${productDetail.productID}" data-order-id="${orderDetail[0].orderID}" 
                                                                            type="button" name="ratingBtn" id="ratingBtn" 
                                                                            class="btn-outline-dark-2 btn-block mb-3" 
                                                                            style="width: 130px; height: 30px; border-radius: 10px; border: #c96 1px solid;
                                                                            background-color: transparent; color: #c96; cursor: pointer;" 
                                                                            onmouseover="this.style.backgroundColor = '#c96'; this.style.color = 'white';" 
                                                                            onmouseout="this.style.backgroundColor = 'transparent'; this.style.color = '#c96';">
                                                                        Rate
                                                                    </button>
                                                                </div>
                                                            </c:if>
                                                        </td>
                                                    </tr>
                                                </c:forEach>
                                                <tr style="border-bottom: 3px solid rgba(0,0,0,.125); border-top: 3px solid rgba(0,0,0,.125);">
                                                    <td>
                                                        <div style="margin: 5px 25px 0 0; display: flex; justify-content: right; align-items: center;">   
                                                            <button data-pay-date="<%=formattedDate%>" type="button" name="cancelBtn" id="cancelBtn" class="btn-outline-dark-2 btn-block mb-3" style="width: 130px; height: 30px; border-radius: 10px; border: #c96 1px solid; background-color: transparent; color: #c96; cursor: pointer;" onmouseover="this.style.backgroundColor = '#c96'; this.style.color = 'white';" onmouseout="this.style.backgroundColor = 'transparent'; this.style.color = '#c96';">
                                                                Cancel Order
                                                            </button>
                                                        </div>
                                                    </td>
                                                    <th style="text-align: right;">Total Price</th>
                                                    <td>RM ${String.format("%.2f", orderDetail[1].payTotal)}</td>
                                                    <td colspan="2">
                                                        <div style="margin: 5px 25px 0 0; display: flex; justify-content: right; align-items: center;">   
                                                            <button data-order-id="${orderDetail[0].orderID}" type="button" name="receiptBtn" id="receiptBtn" class="btn-outline-dark-2 btn-block mb-3" style="width: 130px; height: 30px; border-radius: 10px; border: #c96 1px solid; background-color: transparent; color: #c96; cursor: pointer;" onmouseover="this.style.backgroundColor = '#c96'; this.style.color = 'white';" onmouseout="this.style.backgroundColor = 'transparent'; this.style.color = '#c96';">
                                                                View Receipt
                                                            </button>
                                                        </div>
                                                    </td>
                                                </tr>
                                                <tr style="height: 20px; border: white solid 3px;"></tr>
                                            </c:forEach>
                                        </c:otherwise>
                                    </c:choose>
                                </tbody>
                            </table>
                        </div>
                    </div>
                </div>
            </section>
            <section class="modal" id="checkout-modal" style="display: none;">
                <form name="submit-user" id="submit-user" enctype="multipart/form-data">
                    <div>                               
                        <h3 style="text-align: center; margin: 25px 30px 30px auto;">Cancellation Form <input style="float: right;" type="button" value="&times;" name="closebtn" id="closebtn"/></h3>            
                    </div>
                    <table>
                        <tr style="vertical-align: top;">
                            <td>Reason: <span class="important" style="color: red;">*</span></td>
                            <td>
                                <textarea name="reason" id="reason" required autofocus></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td>Account Number for Refund: <span class="important" style="color: red;">*</span></td>
                            <td>
                                <input style="width: 245px;" type="text" name="accNum" value="" id="accNum" required/>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="2" class="errMsg" id="categoryErrMsg"></td>
                        </tr>
                    </table>
                    <div class="confirmOutBtn">
                        <input type="submit" value="Submit" name="submitUser" value="verifyUser" id="submitUser" class="addNew" />
                    </div>
                </form>
            </section> 
        </section>
        <jsp:include page="customer_footer.jsp" />
        <script>
            $('#allOrder').addClass('active-tab');

            $(document).on('click', '#ratingBtn', function () {
                var productID = $(this).data('product-id');
                var orderID = $(this).data('order-id');
                redirectToRating(productID, orderID);
            });

            $(document).on('click', '#receiptBtn', function () {
                var orderID = $(this).data('order-id');
                redirectToReceipt(orderID);
            });

            function redirectToRating(productID, orderID) {
                // Redirect to rating.jsp with orderID and productID as URL parameters
                window.location.href = 'customer_rating_add.jsp?pid=' + productID + '&oid=' + orderID;
            }

            function redirectToReceipt(orderID) {
                // Redirect to rating.jsp with orderID and paymentID as URL parameters
                window.location.href = 'receipt_history.jsp?oid=' + orderID;
            }

            function extractDateComponents(dateString) {
                var dateParts = dateString.split(' ')[0].split('-');
                console.log("date part " + dateParts);
                var day = parseInt(dateParts[0]);
                console.log("day " + day);
                var month = parseInt(dateParts[1]) - 1; // Month in JavaScript Date object is 0-based
                console.log("month " + month);
                var year = parseInt(dateParts[2]);
                console.log("year " + year);
                return new Date(year, month, day); // Create a new Date object with extracted components
            }

            //check if more than 2 days from the current date
            function checkCancellationDate(payDateStr) {
                var payDate = extractDateComponents(payDateStr);
                console.log("PAY DATE " + payDate);
                var currentDate = new Date();
                console.log("CURRENT " + currentDate);
                var twoDaysLater = new Date(payDate.getFullYear(), payDate.getMonth(), payDate.getDate() + 2);

                payDate.setHours(0, 0, 0, 0);
                currentDate.setHours(0, 0, 0, 0);
                twoDaysLater.setHours(0, 0, 0, 0);

                console.log("2 days " + twoDaysLater);
                if (currentDate.getTime() === payDate.getTime() || currentDate.getTime() === twoDaysLater.getTime() || currentDate.getTime() < twoDaysLater.getTime()) {
                    return true; // Within 2 days
                } else {
                    return false; // More than 2 days
                }
            }

            $(document).ready(function () {
                $('#checkout-modal').hide();

                $(document).on('click', '#cancelBtn', function () {
                    var payDateStr = $(this).data('pay-date');
                    console.log("pay date str " + payDateStr);
                    var result = checkCancellationDate(payDateStr);
                    console.log("check result " + result);

                    if (!checkCancellationDate(payDateStr)) {
                        alert('You cannot cancel the order as the cancellation period has expired.');
                    } else {
                        // Proceed with cancellation logic for the specific product
                        $('#checkout-modal').css("display", "block");
                        $("#reason").text("");
                        $("#accNum").val("");
                        $('#accErr').text('');
                        document.getElementById("reason").focus();
                    }
                });

                $('#closebtn').click(function () {
                    $('.modal').css("display", "none");
                    $("#reason").val("");
                    $('#categoryErrMsg').text("");
                });

                $('#submitUser').click(function (e) {
                    e.preventDefault();
                    var accNumValue = $('#accNum').val();

                    if ($.isNumeric(accNumValue) && accNumValue.length === 10) {
                        $('#accErr').text('');
                        if (confirm('Are you sure to cancel the order?\n')) {
                            $('#checkout-modal').css("display", "none");
                            $("#reason").val("");
                            $("#accNum").val("");
                            $('#categoryErrMsg').text("");
                            alert('Your cancellation request will be processed soon.');
                        }
                    } else {
                        alert('Account Number must be numeric and have exactly 10 digits.');
                    }
                });

                var userCookieValue = $('#userCookie').val();
                console.log("USER COOKIE VALUE " + userCookieValue);
                if (userCookieValue === "null") {
                    alert('Please login first to view purchase history.');
                    window.location.href = 'customer_login.jsp';
                } else {
                    var formData = {
                        userCookie: userCookieValue,
                        action: 'getAllOrder'
                    };
                    $.ajax({
                        url: 'maintainOrderControl',
                        type: 'POST',
                        data: formData,
                        success: function (response) {
                            if (response.error) {
                                alert('Error displaying item');
                            } else {
                                console.log(response);
                            }
                        },
                        error: function (xhr, status, error) {
                            alert('Error retrieving order data');
                        }
                    });
                }

                //Click to trigger function to handle headers
                $('#allOrder').click(function () {
                    handleAllClick();
                    $(this).addClass('active-tab');
                    $('#Shipping, #Delivery, #Completed').removeClass('active-tab');
                    $('#startDate').val("");
                    $('#endDate').val("");
                });
                $('#Shipping').click(function () {
                    handleHeaderClick('Shipping');
                    $(this).addClass('active-tab');
                    $('#allOrder, #Delivery, #Completed').removeClass('active-tab');
                    $('#startDate').val("");
                    $('#endDate').val("");
                });
                $('#Delivery').click(function () {
                    handleHeaderClick('Delivery');
                    $(this).addClass('active-tab');
                    $('#allOrder, #Shipping, #Completed').removeClass('active-tab');
                    $('#startDate').val("");
                    $('#endDate').val("");
                });
                $('#Completed').click(function () {
                    handleHeaderClick('Completed');
                    $(this).addClass('active-tab');
                    $('#allOrder, #Shipping, #Delivery').removeClass('active-tab');
                    $('#startDate').val("");
                    $('#endDate').val("");
                });

                function handleAllClick() {
                    var userID = $('#userCookie').val();
                    var formData = {
                        userCookie: userID,
                        action: 'getAll'
                    };
                    $.ajax({
                        url: 'maintainOrderControl',
                        type: 'POST',
                        data: formData,
                        success: function (response) {
                            if (response.error) {
                                alert('Error displaying items');
                            } else {
                                $('#product-modal table tbody').html(response);
                            }
                        },
                        error: function (xhr, status, error) {
                            alert('Error retrieving order data');
                        }
                    });
                }

                function handleHeaderClick(status) {
                    var userID = $('#userCookie').val();
                    var formData = {
                        userCookie: userID,
                        status: status,
                        action: 'getOrderStatus'
                    };
                    console.log(formData);
                    $.ajax({
                        url: 'maintainOrderControl',
                        type: 'POST',
                        data: formData,
                        success: function (response) {
                            if (response.error) {
                                alert('Error displaying items');
                            } else {
                                $('#product-modal table tbody').html(response);
                            }
                        },
                        error: function (xhr, status, error) {
                            alert('Error retrieving order data');
                        }
                    });
                }
                $('#searchByDate').click(function () {
                    var startDate = $('#startDate').val();
                    var endDate = $('#endDate').val();
                    var currentTab = $('.active-tab').attr('id');
                    var action = 'getAllOrder'; // Default action

                    // Check if start date or end date is selected
                    if (startDate !== '' && endDate !== '') {
                        if (new Date(endDate) > new Date(startDate)) {

                            action = 'filterOrdersByDateAndStatus'; // Both dates are selected

                            // Create formData object based on action
                            var formData = {
                                userCookie: $('#userCookie').val(),
                                startDate: startDate,
                                endDate: endDate,
                                status: currentTab,
                                action: action
                            };

                            $.ajax({
                                url: 'maintainOrderControl',
                                type: 'POST',
                                data: formData,
                                success: function (response) {
                                    if (response.error) {
                                        alert('Error filtering orders');
                                    } else {
                                        $('#product-modal table tbody').html(response);
                                    }
                                },
                                error: function (xhr, status, error) {
                                    alert('Error filtering orders');
                                }
                            });
                        } else {
                            alert('End date must be greater than start date.');
                            $('#startDate').val('');
                            $('#endDate').val('');
                        }
                    } else {
                        alert('Please select both start date and end date');
                    }
                });
            });
        </script>
         </body>
</html>