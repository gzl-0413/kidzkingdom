<%--
    Document   : checkout_Payment
    Created on : Apr 24, 2024, 9:42:47 PM
    Author     : Chloe
--%>
<%@ page import="domain.Cart" %>
<%@ page import="domain.Product" %>
<%@ page import="domain.UserStaff" %>
<%@ page import="da.ProductDA" %>
<%@ page import="da.UserStaffDA" %>
<%@ page import="controller.MaintainCartControl" %>
<%@ page import="java.util.*" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.Map" %>
<%@ page import="javax.servlet.http.*" %>
<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="userDet" scope="page" class="domain.UserStaff" />
<jsp:useBean id="userControl" scope="page" class="controller.MaintainUserStaffControl" />
<jsp:useBean id="prodControl" scope="page" class="controller.MaintainProductControl" />
<!DOCTYPE html>
<html>
    <head>
        <title>Checkout</title>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <link href="../css/checkout_Payment.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/MaterialDesign-Webfont/5.3.45/css/materialdesignicons.css" integrity="sha256-NAxhqDvtY0l4xn+YVa6WjAcmd94NNfttjNsDmNatFVc=" crossorigin="anonymous" />
        <link href="https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css" rel="stylesheet">
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.2.0/dist/js/bootstrap.bundle.min.js"></script>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" rel="stylesheet" integrity="sha384-rbsA2VBKQhggwzxH7pPCaAqO46MgnOM80zW1RWuH61DGLwZJEdK2Kadq2F9CUG65" crossorigin="anonymous">
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery-validate/1.19.3/jquery.validate.min.js"></script>
        <script src="../js/checkout_Payment.js" type="text/javascript"></script>
    </head>
    <body>
        <jsp:include page="customer_header.jsp" />
        <style>
            .cust_header{
                height: 98px !important;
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
                String username = null;
                String address = null;
                String state = null;
                String city = null;
                String email = null;
                String number = null;

                if (cookieUser != null) {
                    for (Cookie cookie : cookieUser) {
                        if ("UserID".equals(cookie.getName())) {
                            userID = cookie.getValue();
                            break;
                        }
                    }
                }

                if (userID != null) {
                    userDet = userControl.selectRecord(userID);
                    username = userDet.getUsername();
                    address = userDet.getAddress();
                    state = userDet.getState();
                    city = userDet.getCity();
                    email = userDet.getEmail();
                    long phone = userDet.getContactNumber();
                    number = String.valueOf(phone);
                }
            %>
            <h1 style="margin-bottom: 30px;">Payment</h1>
            <div class="container" style="width: 1250px;">
                <div class="row">
                    <div class="col-xl-8">
                        <div class="card">
                            <div class="card-body">
                                <ol class="activity-checkout mb-0 px-4 mt-3">
                                    <li class="checkout-item">
                                        <div class="avatar checkout-icon p-1">
                                            <div class="avatar-title rounded-circle bg-primary">
                                                <i class="bx bxs-receipt text-white font-size-14"></i>
                                            </div>
                                        </div>
                                        <div class="feed-item-list">
                                            <div>
                                                <h5 class="font-size-16 mb-1">Billing Info</h5>
                                                <div class="mb-3">
                                                    <form id="billing-info-form" onsubmit="saveBillingInfo(event)">
                                                        <div>
                                                            <div class="row">
                                                                <div class="col">
                                                                    <div class="mb-3">
                                                                        <label class="form-label" for="billing-name">Name<span class="required">*</span></label>
                                                                        <input type="hidden" id="billing-userID" value="<%= userID%>" />
                                                                        <input type="text" class="form-control" id="billing-name" placeholder="Enter Name" value="<%= username%>" disabled>
                                                                    </div>
                                                                </div>
                                                                <div class="col">
                                                                    <div class="mb-3">
                                                                        <label class="form-label" for="billing-phone">Phone<span class="required">*</span></label>
                                                                        <input type="text" class="form-control" id="billing-phone" placeholder="xxx-xxx xxxx" value="<%= number%>" disabled>
                                                                    </div>
                                                                </div>
                                                            </div>
                                                            <div class="col-lg-4" style="width: auto;">
                                                                <div class="mb-3">
                                                                    <label class="form-label" for="billing-email-address">Email Address</label>
                                                                    <input type="email" class="form-control" id="billing-email" placeholder="xxxxxx@xxxxx.xxx" value="<%= email%>" disabled>
                                                                </div>
                                                            </div>
                                                            <div class="mb-3">
                                                                <label class="form-label" for="billing-address">Address<span class="required">*</span></label>
                                                                <textarea class="form-control" name="billing-form" id="billing-address" rows="3" placeholder="Enter Address" autofocus><%= address%></textarea>
                                                            </div>
                                                            <span id="address-error" style="color: red;"></span>
                                                            <div class="row">
                                                                <div class="col">
                                                                    <div class="mb-4 mb-lg-0">
                                                                        <label class="form-label" for="billing-city">City<span class="required">*</span></label>
                                                                        <input type="text" class="form-control" name="billing-form" id="billing-city" placeholder="Enter City" value="<%= city%>">
                                                                    </div>
                                                                    <span id="city-error" style="color: red;"></span>
                                                                </div>
                                                                <div class="col">
                                                                    <div class="mb-4 mb-lg-0">
                                                                        <label class="form-label" for="billing-state">State<span class="required">*</span></label>
                                                                        <input type="text" class="form-control" name="billing-form" id="billing-state" placeholder="Enter State" value="<%= state%>" >
                                                                    </div>
                                                                    <span id="state-error" style="color: red;"></span>
                                                                </div>
                                                            </div>
                                                        </div>
                                                        <div class="btnDiv">
                                                            <input type="submit" class="saveBtn" value="Save"/>
                                                        </div>
                                                    </form>
                                                </div>
                                            </div>
                                        </div>
                                    </li>
                                    <li class="checkout-item">
                                        <div class="avatar checkout-icon p-1">
                                            <div class="avatar-title rounded-circle bg-primary">
                                                <i class="bx bxs-truck text-white font-size-14"></i>
                                            </div>
                                        </div>
                                        <div class="feed-item-list">
                                            <div>
                                                <h5 class="font-size-16 mb-1">Summary of Shipping Info</h5>
                                                <div class="mb-3">
                                                    <div class="row">
                                                        <div class="col-sm-12">
                                                            <div data-bs-toggle="collapse">
                                                                <label class="card-radio-label mb-0">
                                                                    <input type="radio" name="address" id="info-address1" class="card-radio-input" checked>
                                                                    <div class="card-radio text-truncate p-3">
                                                                        <span class="fs-14 mb-4 d-block">Address 1</span>
                                                                        <span class="fs-14 mb-2 d-block" id="sum-name"><%= username%></span>
                                                                        <span class="text-muted fw-normal text-wrap mb-1 d-block" id="sum-fullAddress">Address: <%= address%>, <%= city%>, <%= state%></span>
                                                                        <span class="text-muted fw-normal d-block" id="sum-number">Phone: <%= number%></span>
                                                                    </div>
                                                                </label>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                                <div class="row">
                                                    <div class="col-sm-5">
                                                        <select id="state" name="state">
                                                            <option selected>Select Shipping Types :</option>
                                                            <option value="Standard">Standard Shipping</option>
                                                            <option value="Express">Express Shipping</option>
                                                        </select>
                                                    </div>
                                                    <div class="col-sm-3">
                                                        <input type="text" class="form-control" id="shipFee" value="RM 0.00" readonly>
                                                    </div>
                                                </div>
                                                <div class="row">
                                                    <span id="status-error" class="error-message" style="color: red;"></span>
                                                </div>
                                            </div>
                                        </div>
                                    </li>
                                    <li class="checkout-item">
                                        <div class="avatar checkout-icon p-1">
                                            <div class="avatar-title rounded-circle bg-primary">
                                                <i class="bx bxs-wallet-alt text-white font-size-14"></i>
                                            </div>
                                        </div>
                                        <div class="feed-item-list">
                                            <div>
                                                <h5 class="font-size-16 mb-1">Payment Info</h5>
                                            </div>
                                            <div>
                                                <p class="font-size-14 mb-3">Payment method :</p>
                                                <div class="row">
                                                    <div class="col-lg-3 col-sm-6">
                                                        <div name="payOption" id="cardOption" onclick="showPaymentInfo('creditCardInfo', this)">
                                                            <label class="card-radio-label">
                                                                <input type="radio" name="pay-method" id="pay-card" class="card-radio-input">
                                                                <span class="card-radio py-3 text-center text-truncate" id="paymentMethod">
                                                                    <i class="bx bx-credit-card d-block h2 mb-3"></i>
                                                                    Card
                                                                    <input type="hidden" name="paymentType" value="Card"/>
                                                                </span>
                                                            </label>
                                                        </div>
                                                    </div>
                                                    <div class="col-lg-3 col-sm-6">
                                                        <div name="payOption" id="walletOption" onclick="showPaymentInfo('ewalletInfo', this)">
                                                            <label class="card-radio-label">
                                                                <input type="radio" name="pay-method" id="pay-wallet" class="card-radio-input">
                                                                <span class="card-radio py-3 text-center text-truncate" id="paymentMethod">
                                                                    <i class="bx bxl-paypal d-block h2 mb-3"></i>
                                                                    E-wallet
                                                                    <input type="hidden" name="paymentType" value="Ewallet"/>
                                                                </span>
                                                            </label>
                                                        </div>
                                                    </div>
                                                    <div class="col-lg-3 col-sm-6">
                                                        <div name="payOption" id="bankOption" onclick="showPaymentInfo('bankInfo', this)">
                                                            <label class="card-radio-label">
                                                                <input type="radio" name="pay-method" id="pay-bank" class="card-radio-input">
                                                                <span class="card-radio py-3 text-center text-truncate" id="paymentMethod">
                                                                    <i class="bx bx-money d-block h2 mb-3"></i>
                                                                    <span>Banking</span>
                                                                    <input type="hidden" name="paymentType" value="Bank"/>
                                                                </span>
                                                            </label>
                                                        </div>
                                                    </div>
                                                    <!-- Payment info sections based on selection -->
                                                    <div class="col-lg-12 mb-3">
                                                        <div class="card-radio" id="creditCardInfo" style="margin-top: 20px;">
                                                            <p class="font-size-16 mb-1" style="margin-left: 20px; margin-top: 10px;">Select Types of Card</p>
                                                            <!-- Credit Card input fields here -->
                                                            <input type="radio" id="visa" style="margin-left: 20px;" onclick="showCardInfo('visa-card')">
                                                            <label for="visa" style="margin: 0 10px 0 10px;">Visa</label>
                                                            <input type="radio" id="master" onclick="showCardInfo('master-card')">
                                                            <label for="master" style="margin: 0 10px 0 10px;">MasterCard</label>

                                                            <div class="card-radio py-3" id="visa-card" style="margin: 20px 10px 10px 10px;">
                                                                <div class="col-lg-12">
                                                                    <h5 class="font-size-20" style="margin: 20px 10px 10px 20px;">Visa Details</h5>
                                                                    <form id="visa-card-form">
                                                                        <div class="row" style="margin: 0 10px 0 10px;">
                                                                            <div class="col-sm-6">
                                                                                <label>Card Holder Name<span class="required">*</span></label>
                                                                                <input type="text" name="card_holder_name" class="form-control" placeholder="e.g. Jane Appleseed" autofocus>
                                                                            </div>
                                                                            <div class="col-sm-6">
                                                                                <label>Card Number<span class="required">*</span></label>
                                                                                <input type="text" name="card_number" class="form-control" placeholder="e.g. 1234567891230000">
                                                                            </div>
                                                                        </div>
                                                                        <div class="col-sm-12" style="margin: 10px 10px 0 22px;">
                                                                            <div>Exp. Date (MM / YY)<span class="required">*</span></div>
                                                                        </div>
                                                                        <div class="row" style="margin: 0 10px 0 10px;">
                                                                            <div class="col-sm-4">
                                                                                <label>MM<span class="required">*</span></label>
                                                                                <input type="text" name="mm" class="form-control" placeholder="e.g. 01">
                                                                            </div>
                                                                            <div class="col-sm-4">
                                                                                <label>YY<span class="required">*</span></label>
                                                                                <input type="text" name="yy" class="form-control" placeholder="e.g. 24">
                                                                            </div>
                                                                            <div class="col-sm-4">
                                                                                <label>CVV<span class="required">*</span></label>
                                                                                <input type="text" name="cvc" class="form-control" placeholder="e.g. 123">
                                                                            </div>
                                                                        </div>
                                                                        <div class="btnDiv">
                                                                            <input type="reset" class="resetBtn" value="Clear"/>
                                                                        </div>
                                                                    </form>
                                                                </div>
                                                            </div>

                                                            <div class="card-radio py-3" id="master-card" style="margin: 20px 10px 10px 10px;">
                                                                <div class="col-lg-12">
                                                                    <h5 class="font-size-20" style="margin: 20px 10px 10px 20px;">MasterCard Details</h5>
                                                                    <form id="master-card-form">
                                                                        <div class="row" style="margin: 0 10px 0 10px;">
                                                                            <div class="col-sm-6">
                                                                                <label>Card Holder Name<span class="required">*</span></label>
                                                                                <input type="text" name="card_holder_name" class="form-control" placeholder="e.g. Jane Appleseed" autofocus>
                                                                            </div>
                                                                            <div class="col-sm-6">
                                                                                <label>Card Number<span class="required">*</span></label>
                                                                                <input type="text" name="card_number" class="form-control" placeholder="e.g. 1234567891230000">
                                                                            </div>
                                                                        </div>
                                                                        <div class="col-sm-12" style="margin: 10px 10px 0 22px;">
                                                                            <div>Exp. Date (MM / YY)<span class="required">*</span></div>
                                                                        </div>
                                                                        <div class="row" style="margin: 0 10px 0 10px;">
                                                                            <div class="col-sm-4">
                                                                                <label>MM<span class="required">*</span></label>
                                                                                <input type="text" name="mm" class="form-control" placeholder="e.g. 01">
                                                                            </div>
                                                                            <div class="col-sm-4">
                                                                                <label>YY<span class="required">*</span></label>
                                                                                <input type="text" name="yy" class="form-control" placeholder="e.g. 24">
                                                                            </div>
                                                                            <div class="col-sm-4">
                                                                                <label>CVV<span class="required">*</span></label>
                                                                                <input type="text" name="cvc" class="form-control" placeholder="e.g. 123">
                                                                            </div>
                                                                        </div>
                                                                        <div class="btnDiv">
                                                                            <input type="reset" class="resetBtn" value="Clear"/>
                                                                        </div>
                                                                    </form>
                                                                </div>
                                                            </div>
                                                        </div>
                                                        <div class="card-radio" id="ewalletInfo" style="margin-top: 20px;">
                                                            <h5 class="font-size-20" style="margin: 20px 10px 10px 20px;">E-wallet Details</h5>
                                                            <form id="ewallet-form">
                                                                <div class="row" style="margin: 0 10px 0 10px;">
                                                                    <div class="col-sm-6">
                                                                        <label>Phone Number<span class="required">*</span></label>
                                                                        <input type="text" name="ewallet_phone" class="form-control" placeholder="e.g. 0123456789" autofocus>
                                                                    </div>
                                                                    <div class="col-sm-6">
                                                                        <label>Pin Code<span class="required">*</span></label>
                                                                        <input type="text" name="ewallet_pin" class="form-control" placeholder="e.g. 123456">
                                                                    </div>
                                                                </div>
                                                                <div class="btnDiv">
                                                                    <input type="reset" class="resetBtn" value="Clear"/>
                                                                </div>
                                                            </form>
                                                        </div>
                                                        <div class="card-radio" id="bankInfo" style="margin-top: 20px;">
                                                            <h5 class="font-size-20" style="margin: 20px 10px 10px 20px;">Banking Details</h5>
                                                            <form id="bank-form">
                                                                <div class="row" style="margin: 0 10px 0 10px;">
                                                                    <div class="col-sm-6">
                                                                        <label>Account Number<span class="required">*</span></label>
                                                                        <input type="text" name="accNum" class="form-control" placeholder="e.g. 0123456789" autofocus>
                                                                    </div>
                                                                    <div class="col-sm-6">
                                                                        <label>Password<span class="required">*</span></label>
                                                                        <input type="password" id="password" name="accPass" class="form-control" placeholder="e.g. Enter password">
                                                                        <br/>
                                                                        <label class="toggle-checkbox">
                                                                            <input type="checkbox" id="showPasswordCheckbox" onclick="togglePasswordVisibility()">
                                                                            <span class="custom-checkbox"></span> Show Password
                                                                        </label>
                                                                    </div>
                                                                </div>
                                                                <div class="btnDiv">
                                                                    <input type="reset" class="resetBtn" value="Clear"/>
                                                                </div>
                                                            </form>
                                                        </div>
                                                    </div>
                                                </div>
                                                <span id="payment-error" style="color: red;"></span>
                                            </div>
                                        </div>
                                    </li>
                                </ol>
                            </div>
                        </div>
                        <div class="row btnDiv">
                            <div class="col-auto">
                                <div class="row">
                                    <a href="customer_product.jsp">
                                        <button type="submit" class="submitBtn" style="width: 150px;"><i class="mdi mdi-arrow-left me-1"></i>Cancel</button>
                                    </a>
                                </div>
                            </div>
                            <div class="col-auto">
                                <div class="row">
                                    <a href="#">
                                        <button type="submit" class="submitBtn" style="width: 150px;" onclick="submitPayment()"><i class="mdi mdi-cart-outline me-1"></i>Submit</button>
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>

                    <div class="col-xl-4">
                        <!-- Order Summary -->
                        <div class="card checkout-order-summary" style="width: 500px;">
                            <div class="card-body">
                                <div class="p-3 bg-light mb-3">
                                    <h5 class="font-size-16 mb-0">Order Summary</h5>
                                </div>
                                <div class="table-responsive">
                                    <table class="table table-centered mb-0 table-nowrap" id="summary-table">
                                        <thead style="text-align: center;">
                                            <tr>
                                                <th class="border-top-0" scope="col" style="width: 125px;">Product</th>
                                                <th class="border-top-0" scope="col" style="width: 150px;">Product Name</th>
                                                <th class="border-top-0" scope="col">Price</th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <c:choose>
                                                <c:when test="${empty sessionScope.cartSession}">
                                                <td colspan="3" style="text-align: center;">NO ITEMS IN THE ORDER SUMMARY</td>
                                                <script>
                                                    $(document).ready(function () {
                                                        alert('There is no items in the cart. Please shop to add items into the cart and checkout.');
                                                        window.location.href = 'customer_product.jsp'; // Redirect to continue shopping page
                                                    });
                                                </script>
                                            </c:when>
                                            <c:otherwise>
                                                <c:forEach items="${sessionScope.cartSession}" var="cartItem">
                                                    <c:set var="itemID" value="${cartItem.id}" />
                                                    <c:set var="discountPercent" value="${cartItem.discountPercentage}" />
                                                    <%
                                                        String productId = (String) pageContext.getAttribute("itemID");
                                                        String productName = prodControl.getProductRecord(productId).getProductName();
                                                    %>
                                                    <c:if test = "${exinstingCustomer != null}">
                                                        <input type="hidde" name="id" id="id" value="${existingCustomer.customerId}"/>
                                                    </c:if>
                                                    <tr>
                                                        <td rowspan="2">
                                                            <input type="hidden" name="productIds" value="${itemID}"/>
                                                            <input type="hidden" name="quantityCart" value="${cartItem.quantity}"/>
                                                            <input type="hidden" name="productPic" value="${cartItem.picName}"/>
                                                            <img class="img-sm" src="../image/${cartItem.picName}" alt="ProductImage" class="avatar-lg rounded" height="125" weight="125"/>
                                                        </td>
                                                        <td class="text-truncate"><%= productName%></td>
                                                        <td style="text-align: center;">
                                                            <c:choose>
                                                                <c:when test="${discountPercent == 0}">
                                                                    <span class="totalItemPrice" name="totalItemPrice">RM ${String.format("%.2f", cartItem.price * cartItem.quantity)}</span>
                                                                    <span class="itemSubTotal" name="itemSubTotal" style="display: none;">RM ${String.format("%.2f", cartItem.price * cartItem.quantity)}</span>
                                                                    <input type="hidden" name="discountItemTotal" value="0.00"/>
                                                                </c:when>
                                                                <c:otherwise>
                                                                    <span class="totalItemPrice" id="totalItemPrice" style="text-decoration: line-through; -webkit-text-decoration-color: red; text-decoration-color: red;">RM ${String.format("%.2f", cartItem.price * cartItem.quantity)}</span>
                                                                    <br/>
                                                                    <span class="price" name="discount" id="discount">RM ${String.format("%.2f", (cartItem.price * (1 - discountPercent)) * cartItem.quantity)}</span>
                                                                    <span class="itemSubTotal" name="itemSubTotal" style="display: none;">RM ${String.format("%.2f", (cartItem.price * (1 - discountPercent)) * cartItem.quantity)}</span>
                                                                    <input type="hidden" name="discountItemTotal" value="${(cartItem.price * discountPercent) * cartItem.quantity}"/>
                                                                </c:otherwise>
                                                            </c:choose>
                                                            <input type="hidden" id="itemDiscount" name="itemDiscount" value="${cartItem.price * discountPercent}">
                                                        </td>
                                                    </tr>
                                                    <tr class="row-bottom">
                                                        <td class="text-muted mb-0 mt-1">
                                                            <c:choose>
                                                                <c:when test="${discountPercent == 0}">
                                                                    <span class="unitPrice">RM ${String.format("%.2f", cartItem.price)}</span>
                                                                </c:when>
                                                                <c:otherwise>
                                                                    <span class="unitPrice" style="text-decoration: line-through; -webkit-text-decoration-color: red; text-decoration-color: red;">RM ${String.format("%.2f", cartItem.price)}</span>
                                                                    <span style="color: red;">RM ${String.format("%.2f", cartItem.price * (1 - discountPercent))}</span>
                                                                </c:otherwise>
                                                            </c:choose>
                                                            <span>x ${cartItem.quantity}</span>
                                                        </td>
                                                    </tr>
                                                </c:forEach>
                                            </c:otherwise>
                                        </c:choose>
                                        </tbody>
                                        <tfoot>
                                            <tr class="row-bottom">
                                                <td colspan="2">
                                                    <h5 class="font-size-14 m-0" style="font-size: 16px;">Subtotal :</h5>
                                                </td>
                                                <td id="subTotal" style="text-align: center;">
                                                    RM 0.00
                                                </td>
                                            </tr>
                                            <tr class="row-bottom">
                                                <td colspan="2">
                                                    <h5 class="font-size-14 m-0" style="font-size: 16px;">Discount :</h5>
                                                </td>
                                                <td id="discountTotal" style="text-align: center;">
                                                    RM 0.00
                                                </td>
                                            </tr>
                                            <tr class="row-bottom">
                                                <td colspan="2">
                                                    <h5 class="font-size-14 m-0" style="font-size: 16px;">Shipping Charge:</h5>
                                                    <span id="minSpendText" style="color: #969696;">No Min. Spend Apply</span>
                                                </td>
                                                <td id="shippingFee" style="text-align: center;">
                                                    RM 0.00
                                                </td>
                                            </tr>
                                            <tr class="bg-light">
                                                <td colspan="2">
                                                    <h5 class="font-size-14 m-0" style="font-size: 16px;">Grand Total:</h5>
                                                </td>
                                                <td id="grandTotal" style="text-align: center;">
                                                    RM 0.00
                                                </td>
                                            </tr>
                                        </tfoot>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </section>
        <jsp:include page="customer_footer.jsp" />
    </body>
</html>
