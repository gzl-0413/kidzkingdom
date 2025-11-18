<%-- 
    Document   : staff_receript
    Created on : May 9, 2024, 3:52:36 AM
    Author     : Chloe
--%>

<%@page import="java.time.LocalDate"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.time.format.DateTimeFormatter"%>
<%@page import="java.time.LocalDateTime"%>
<%@page import="java.util.Map"%>
<%@page import="domain.Product"%>
<%@page import="domain.Order" %>
<%@page import="domain.Payment" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page import="javax.servlet.RequestDispatcher" %>
<jsp:useBean id="userDet" scope="page" class="domain.UserStaff" />
<jsp:useBean id="prodDet" scope="page" class="domain.Product" />
<jsp:useBean id="discDet" scope="page" class="domain.Discount" />
<jsp:useBean id="orderDetails" scope="page" class="domain.Order" />
<jsp:useBean id="orderPay" scope="page" class="domain.Order" />
<%@page errorPage="staff_receipt_error.jsp" %>
<jsp:useBean id="userControl" scope="page" class="controller.MaintainUserStaffControl" />
<jsp:useBean id="prodControl" scope="page" class="controller.MaintainProductControl" />
<jsp:useBean id="ordControl" scope="page" class="controller.MaintainOrderControl" />
<jsp:useBean id="discControl" scope="page" class="controller.MaintainDiscountControl" />
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Transaction Receipt</title>
        <link href="../css/receipt.css" rel="stylesheet" type="text/css"/>
        <link href="https://stackpath.bootstrapcdn.com/bootstrap/4.4.1/css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <style>
            @media print {
                .hide-on-print {
                    display: none;
                }
                .main-content{
                    left: 0 !important;
                    margin-left: 25px;
                }
            }
        </style>
        <div class="hide-on-print">
            <jsp:include page="staff_header.jsp"/>
        </div>
        <section class="main-content">
            <%
                String orderID = request.getParameter("oid");
                orderPay = ordControl.getPaymentRecord(orderID);
                if (orderPay == null) {
            %>
            <script>window.location.href = 'staff_receipt_error.jsp'; </script>
            <%  } else {
                    orderDetails = ordControl.getOrderEditRecord(orderID);
                    String userID = orderPay.getUserOrder();
                    userDet = userDet = userControl.selectRecord(userID);
                    String username = userDet.getUsername();

                    ArrayList<Product> orderProducts = new ArrayList<Product>();
                    if (orderDetails != null) {
                        orderProducts = ordControl.getOrderProductRecord(orderID);
                    }
            %>
            <div class="container mt-5 mb-5">
                <div class="d-flex justify-content-center row">
                    <div class="col-md-10" style="border: 2px lightgray solid; border-radius: 15px;">
                        <h1>Receipt</h1>
                        <div class="receipt bg-white p-3 rounded"><img src="../image/logo.png" width="120">
                            <h4 class="mt-2 mb-3">Your order is confirmed!</h4>
                            <h6 class="name">Hello <%= username%>,</h6>
                            <span class="fs-12 text-black-50">Your order has been confirmed.</span>
                            <hr>
                            <span style="text-align: left">#</span>
                            <span><%= orderDetails.getPayment().getPaymentID()%></span>
                            <div class="d-flex flex-row justify-content-between align-items-center order-details">
                                <div>
                                    <span class="d-block fs-12">Created date</span>
                                    <span class="font-weight-bold"><%= orderDetails.getPayment().getFormattedPayDT()%></span>
                                </div>
                                <div>
                                    <span class="d-block fs-12">Order Number</span>
                                    <span class="font-weight-bold"><%= orderDetails.getOrderID()%></span>
                                </div>
                                <div>
                                    <span class="d-block fs-12">Payment Method</span>
                                    <span class="font-weight-bold"><%= orderDetails.getPayment().getPayMethod()%></span>
                                </div>
                                <div>
                                    <span class="d-block fs-12">Shipping Address</span>
                                    <span class="font-weight-bold"><%= orderDetails.getShipAddress()%>, <%= orderDetails.getCity()%>, <%= orderDetails.getState()%></span>
                                </div>
                            </div>
                            <hr>
                            <%
                                for (Product product : orderProducts) {
                                    String prodID = product.getProductID();
                                    int qty = product.getQuantity();
                                    double price = product.getPrice();
                            %>
                            <br/>
                            <div class="d-flex justify-content-between">
                                <div class="d-flex flex-row product-name-image">
                                    <img class="rounded" src="../image/<%= product.getPicName()%>" width="80">
                                    <div class="d-flex flex-column justify-content-between ml-2">
                                        <div>
                                            <span class="d-block font-weight-bold p-name"><%= product.getProductName()%></span>
                                            <span class="fs-12">Quantity: <%= qty%></span>
                                        </div>                                                             
                                    </div>
                                </div>
                                <div class="product-price">
                                    <h6 style="text-align: right;">RM <%= String.format("%.2f", price * qty)%></h6>
                                    <%
                                        ArrayList<String> discIDList = discControl.getDiscountList(prodID);
                                        LocalDate orderDateLocal = orderDetails.getOrderDT().toLocalDate();
                                        int discPercentage = 0;
                                        Double discPercent = 0.0;
                                        for (String discID : discIDList) {
                                            discDet = discControl.getDiscountRecordDet(discID);

                                            if (discDet != null && orderDateLocal.compareTo(discDet.getStartDate()) >= 0 && orderDateLocal.compareTo(discDet.getEndDate()) <= 0) {
                                                //order date in the range
                                                discPercentage = discDet.getDiscPercentage();
                                                discPercent = discPercentage / 100.0;
                                    %>
                                    <h5 style="text-align: right;">(- RM <%= (price * discPercent) * qty%>)</h5>
                                    <%
                                        break;
                                    } else {
                                        discPercentage = 0;
                                        discPercent = discPercentage / 100.0;
                                    %>
                                    <h5 style="display: none;">RM 0.00</h5>
                                    <%
                                            }
                                        }
                                    %>
                                </div>
                            </div>
                            <%
                                }
                            %>
                            <div class="mt-5 amount row">
                                <div class="col-md-12">
                                    <div class="billing">
                                        <div class="d-flex justify-content-between">
                                            <span>Subtotal</span>
                                            <span style="text-align: right;">RM <%= String.format("%.2f", orderDetails.getOrderTotal())%></span>
                                        </div>
                                        <div class="d-flex justify-content-between mt-2">
                                            <span>Shipping fee (<%= orderDetails.getShipType()%> Shipping)</span>
                                            <%
                                                Double grandTotal = orderDetails.getPayment().getPayTotal();
                                                Double subTotal = orderDetails.getOrderTotal();
                                                Double diff = grandTotal - subTotal;
                                                Double shippingFee = 0.0;
                                                if (diff != 0) {
                                                    if (orderDetails.getShipType().equals("Standard")) {
                                                        shippingFee = 20.0;
                                            %>
                                            <span style="text-align: right;">RM <%= String.format("%.2f", shippingFee)%></span>
                                            <%
                                            } else {
                                                shippingFee = 25.0;
                                            %>
                                            <span style="text-align: right;">RM <%= String.format("%.2f", shippingFee)%></span>
                                            <%
                                                }
                                            } else {
                                                shippingFee = 0.0;
                                            %>
                                            <span style="text-align: right;">Free Shipping</span>
                                            <%
                                                }
                                            %>
                                        </div>
                                        <div class="d-flex justify-content-between mt-2">
                                            <span>Discount</span>
                                            <%
                                                Double discount = 0.0;
                                                discount = grandTotal - subTotal - shippingFee;
                                            %>
                                            <span style="text-align: right;">RM <%= String.format("%.2f", discount)%></span>
                                        </div>
                                        <hr>
                                        <div class="d-flex justify-content-between mt-1">
                                            <span class="font-weight-bold">Total</span>
                                            <span class="font-weight-bold" style="text-align: right;">RM <%= String.format("%.2f", orderDetails.getPayment().getPayTotal())%></span>
                                        </div>
                                    </div>
                                </div>
                            </div>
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
                    <div class="row-cols-1" style="margin: 20px 0 0 480px;">
                        <input type="button" value="Print" id="printButton" class="submitBtn" style="width: 150px;"/>
                        <a href="staff_payment.jsp">
                            <input type="button" value="Back"  id="continueBtn" class="submitBtn" style="width: 150px; margin-right: 20px;"/>
                        </a>
                    </div>
                </div>
            </div>
            <%
                }
            %>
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
    </script>
</html>
