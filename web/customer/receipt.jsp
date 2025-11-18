<%-- 
    Document   : receipt
    Created on : May 7, 2024, 6:16:09 PM
    Author     : Chloe
--%>

<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="java.time.LocalDateTime"%>
<%@page import="java.util.Map"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<jsp:useBean id="userDet" scope="application" class="domain.UserStaff" />
<%@page errorPage = "receipt_error.jsp" %>
<jsp:useBean id="userControl" scope="application" class="controller.MaintainUserStaffControl" />
<jsp:useBean id="prodControl" scope="application" class="controller.MaintainProductControl" />
<jsp:useBean id="prodDet" scope="application" class="domain.Product" />
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Receipt</title>
        <link href="../css/receipt.css" rel="stylesheet" type="text/css"/>
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/html2canvas/0.4.1/html2canvas.min.js"></script>
    </head>
    <body>
        <style>
            @media print {
                .hide-on-print {
                    display: none;
                }
            }
        </style>
        <section class="main-content">
            <%
                HttpSession userSession = request.getSession();
                Map<String, Object> paymentInfo = (Map<String, Object>) session.getAttribute("paymentSession");
                String userID = (String) userSession.getAttribute("userID");
                String username = null;

                if (userID != null) {
                    userDet = userControl.selectRecord(userID);
                    username = userDet.getUsername();
                }
            %>
            <c:set var="paymentInfo" value="${sessionScope.paymentSession}" />
            <c:set var="billOrderDT" value="${paymentInfo.billOrderDT}" />
            <%
                String billDT = (String) pageContext.getAttribute("billOrderDT");
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                LocalDateTime billDateT = LocalDateTime.parse(billDT, formatter);
                LocalDateTime expectedDeliveryDate = billDateT.plusDays(2);
                formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
                String formattedExpectedDeliveryDate = expectedDeliveryDate.format(formatter);
            %>
            <div class="container mt-5 mb-5">
                <div class="d-flex justify-content-center row">
                    <div class="col-md-10" style="border: 2px lightgray solid; border-radius: 15px;">
                        <h1>Payment Successful!</h1>
                        <div class="receipt bg-white p-3 rounded"><img src="../image/logo.png" width="120">
                            <h4 class="mt-2 mb-3">Your order is confirmed!</h4>
                            <h6 class="name">Hello ${paymentInfo.billName},</h6>
                            <span class="fs-12 text-black-50">Your order has been confirmed and will be shipped in two days.</span>
                            <hr>
                            <span style="text-align: left">#</span>
                            <span>${paymentInfo.billPayID}</span>
                            <input type="hidden" value="${paymentInfo.billPayID}" id="paymentID">
                            <div class="d-flex flex-row justify-content-between align-items-center order-details">
                                <div>
                                    <span class="d-block fs-12">Created Date</span>
                                    <span class="font-weight-bold">${paymentInfo.billOrderDT}</span>
                                </div>
                                <div>
                                    <span class="d-block fs-12">Order Number</span>
                                    <span class="font-weight-bold">${paymentInfo.billOrderID}</span>
                                </div>
                                <div>
                                    <span class="d-block fs-12">Payment Method</span>
                                    <span class="font-weight-bold">${paymentInfo.billMethod}</span>
                                </div>
                                <div>
                                    <span class="d-block fs-12">Shipping Address</span>
                                    <span class="font-weight-bold">${paymentInfo.billAddress}, ${paymentInfo.billCity}, ${paymentInfo.billState}</span>
                                </div>
                            </div>
                            <hr>
                            <c:forEach var="productId" items="${paymentInfo.billProduct}" varStatus="loop">
                                <c:set var="discItem" value="${paymentInfo.billProdDisc[loop.index]}" />
                                <c:set var="qty" value="${paymentInfo.qty[loop.index]}" />
                                <%
                                    String productId = (String) pageContext.getAttribute("productId");
                                    String qty = (String) pageContext.getAttribute("qty");
                                    String productName = prodControl.getProductRecord(productId).getProductName();
                                    Double productPrice = prodControl.getProductRecord(productId).getPrice();
                                    int prodQty = Integer.parseInt(qty);
                                %>
                                <br/>
                                <div class="d-flex justify-content-between">
                                    <div class="d-flex flex-row product-name-image">
                                        <img class="rounded" src="../image/${paymentInfo.productPic[loop.index]}" width="80">
                                        <div class="d-flex flex-column justify-content-between ml-2">
                                            <div>
                                                <span class="d-block font-weight-bold p-name"><%= productName%></span>
                                                <span class="fs-12">Quantity: ${qty}</span>
                                            </div>                                                             
                                        </div>
                                    </div>
                                    <div class="product-price">
                                        <h5 style="text-align: right;">RM <%= String.format("%.2f", productPrice * prodQty)%></h5>
                                        <c:choose>
                                            <c:when test="${!discItem.equals('0.00')}">
                                                <h5 style="text-align: right;">(- RM ${discItem})</h5>
                                            </c:when>
                                            <c:otherwise>
                                                <h5 style="display: none;">RM ${discItem}</h5>
                                            </c:otherwise>
                                        </c:choose>
                                    </div>
                                </div>
                            </c:forEach>
                            <div class="mt-5 amount row">
                                <div class="col-md-12">
                                    <div class="billing">
                                        <div class="d-flex justify-content-between">
                                            <span>Subtotal</span>
                                            <span>RM ${paymentInfo.billSubtotal}</span>
                                        </div>
                                        <div class="d-flex justify-content-between mt-2">
                                            <span>Shipping Fee (${paymentInfo.billShipType} Shipping)</span>
                                            <c:choose>
                                                <c:when test="${!paymentInfo.billShip.equals('0.00')}">
                                                    <span>RM ${paymentInfo.billShip}</span>
                                                </c:when>
                                                <c:otherwise>
                                                    <span>Free Shipping</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </div>
                                        <div class="d-flex justify-content-between mt-2">
                                            <span>Discount</span>
                                            <span>${paymentInfo.billDiscount}</span>
                                        </div>
                                        <hr>
                                        <div class="d-flex justify-content-between mt-1">
                                            <span class="font-weight-bold">Total</span>
                                            <span class="font-weight-bold">RM ${paymentInfo.billGrandtotal}</span>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <span class="d-block">Expected Delivery Date</span>
                            <span class="font-weight-bold text-success"><%= formattedExpectedDeliveryDate%></span>
                            <hr>
                            <div class="d-flex justify-content-between align-items-center footer">
                                <div class="thanks">
                                    <span class="d-block font-weight-bold">Thanks for shopping with us!</span>
                                    <span>KidzKingdom Team</span>
                                </div>
                                <div class="d-flex flex-column justify-content-end align-items-end">
                                    <span class="d-block font-weight-bold">Need Help?</span>
                                    <span>Call +6012-4567890</span>
                                </div>
                            </div>
                        </div>
                    </div>
                    <div class="row-cols-1" style="margin: 20px 0 0 440px;">
                        <input type="button" value="Print" id="printButton" class="submitBtn" style="width: 150px;"/>
                        <a href="customer_product.jsp">
                            <input type="button" value="Continue Shopping"  id="continueBtn" class="submitBtn" style="width: 180px; margin-right: 20px;"/>
                        </a>                      
                    </div>
                </div>
            </div>
        </section>
    </body>
    <script>
        const printButton = document.getElementById('printButton');
        const continueBtn = document.getElementById('continueBtn');
        printButton.addEventListener('click', () => {
            printButton.classList.add('hide-on-print');
            continueBtn.classList.add('hide-on-print');
            window.print();
        });

        continueBtn.addEventListener('click', () => {
            alert("Thanks for purchasing, feel free to continue shopping.");
            window.location.href = "customer_product.jsp";
        });

        if (window.performance) {
            if (performance.navigation.type === 1) { //page is reloaded
                alert("Thanks for purchasing, feel free to continue shopping.");
                window.location.href = "customer_product.jsp";
            }
        }
        
        // Ensure html2canvas is loaded and then call the savePageAsImage function
        document.addEventListener('DOMContentLoaded', function () {
            savePageAsImage();
        });

        function savePageAsImage() {
            var paymentID = document.getElementById("paymentID").value;
            console.log("paymentID", paymentID);
            if (typeof html2canvas === 'undefined') {
                console.error('html2canvas library is not loaded.');
                return;
            }

            html2canvas(document.body, {
                onrendered: function (canvas) {
                    var imageData = canvas.toDataURL();
                    console.log("imageData" + imageData);
                    var link = document.createElement('a');
                    link.href = imageData;
                    link.download = paymentID + '.png';
                    console.log("link" + link);
                    document.body.appendChild(link);
                    link.click();

                    document.body.removeChild(link);
                }
            });
        }
    </script>
</html>

<%
    session.removeAttribute("cartSession");
%>