<%-- 
    Document   : order_edit
    Created on : May 2, 2024, 4:40:03 AM
    Author     : Chloe
--%>

<%@page import="java.util.ArrayList"%>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="controller.MaintainOrderControl" %>
<%@ page import="domain.Order" %>
<%@page import="javax.servlet.RequestDispatcher" %>
<%@ page errorPage = "order_edit_error.jsp" %>
<%@page import="domain.Order"%>
<%@page import="domain.Product"%>
<jsp:useBean id="orderList" scope="page" class="controller.MaintainOrderControl" />
<jsp:useBean id="userControl" scope="page" class="controller.MaintainUserStaffControl" />
<jsp:useBean id="prodDet" scope="page" class="domain.Product" />
<jsp:useBean id="orderRecord" scope="page" class="domain.Order" />
<jsp:useBean id="orderProdRecord" scope="page" class="domain.Order" />
<jsp:useBean id="userDet" scope="page" class="domain.UserStaff" />
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Order</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
        <link href="../css/product_edit.css" rel="stylesheet" type="text/css"/>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <script src="../js/order_edit.js" type="text/javascript"></script>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <style>
            .firstCol {
                width: 15%;
                text-align: left;
                padding-right: 10px;
            }
            .secondCol {
                width: 5%;
                text-align: center;
                padding: 0 5px;
            }
            td:nth-child(3) {
                width: 65%;
                padding-left: 10px;
            }
            .product-container {
                display: flex;
                flex-wrap: wrap;
            }
            .product-item {
                margin-right: 20px;
                margin-bottom: 20px;
                font-size: 18px;
            }
            .product-item img {
                margin-right: 10px;
            }
        </style>
        <jsp:include page="staff_header.jsp" />
        <section class='main-content'>
            <%
                String ordID = request.getParameter("oid");
                orderRecord = orderList.getOrderEditRecord(ordID);
                if (orderRecord == null) {
            %>
            <script>window.location.href = 'order_edit_error.jsp';</script>
            <%  } else {
                String userID = orderRecord.getUserOrder();
                userDet = userControl.selectRecord(userID);
                ArrayList<Product> orderProducts = new ArrayList<Product>();
                if (orderRecord != null) {
                    orderProducts = orderList.getOrderProductRecord(ordID);
                }
            %>
            <h1>Update Order</h1>
            <form class='staff-form' name="prod-form" id="prod-form" method="POST" enctype="multipart/form-data">
                <table style="width: 90%; font-size: 18px; margin: auto;">
                    <tr>
                        <td colspan="3">
                            <ul class="errMsg" id="errMsg"></ul>
                        </td>
                    </tr>
                    <tr>
                        <td class="firstCol">Order ID</td>
                        <td class="secondCol">:</td>
                        <td>
                            <input type="text" name="orderID" id="orderID" value="<%= orderRecord.getOrderID()%>" readonly="readonly" disabled="disabled" />
                        </td>
                    </tr>
                    <tr>
                        <td class="firstCol">Order Date</td>
                        <td class="secondCol">:</td>
                        <td>
                            <input type="text" name="orderDate" value="<%= orderRecord.getFormattedOrderDT()%>" readonly="readonly" disabled="disabled" />
                        </td>
                    </tr>
                    <!-- PRODUCT INFO -->
                    <tr>
                        <td class="firstCol" style="text-align: left; vertical-align: top;">Product Ordered</td>
                        <td class="secondCol" style="vertical-align: top;">:</td>
                        <td>
                            <div class="product-container">
                                <%
                                    for (Product product : orderProducts) {
                                %>
                                <div class="product-item">
                                    <img src="../image/<%= product.getPicName()%>" class="prodIMg" alt="productImg" width="150px" height="150px">
                                    <div class="product-details">
                                        <span><%= product.getProductID()%> -- <%= product.getProductName()%></span>
                                        <br/>
                                        <span>Quantity: <%= product.getQuantity()%></span>
                                    </div>
                                </div>
                                <% }%>
                            </div>
                        </td>   
                    </tr>          
                    <tr>
                        <td class="firstCol">Price (RM)</td>
                        <td class="secondCol">:</td>
                        <td>
                            <input type="text" name="orderPrice" value="RM <%= String.format("%.2f", orderRecord.getOrderTotal())%>" readonly="readonly" disabled="disabled"/>                            
                        </td>
                    </tr>
                    <!-- USER INFO -->
                    <tr>
                        <td class="firstCol">Username</td>
                        <td class="secondCol">:</td>
                        <td>
                            <input type="text" name="username" value="<%= userDet.getUsername()%>" readonly="readonly" disabled="disabled" />
                        </td>
                    </tr>
                    <tr>
                        <td class="firstCol">Contact Number</td>
                        <td class="secondCol">:</td>
                        <td>
                            <input type="text" name="userContact" value="<%= userDet.getContactNumber()%>" readonly="readonly" disabled="disabled" />
                        </td>
                    </tr>
                    <tr>
                        <td class="firstCol">Ship Address
                        <td class="secondCol">:</td>
                        <td>
                            <input type="text" name="orderAdd" value="<%= orderRecord.getShipAddress()%>, <%= orderRecord.getCity()%>, <%= orderRecord.getState()%>" readonly="readonly" disabled="disabled" />
                        </td>
                    </tr>
                    <tr>
                        <td class="firstCol">Order Status <span class="important">*</span></td>
                        <td class="secondCol">:</td>
                        <td>
                            <div class="output">
                                <input type="text" name="orderStatus" value="<%= orderRecord.getOrderStatus()%>" readonly="readonly" disabled required />                            
                            </div>
                            <div class="selection" style="display: none;">
                                <select name="orderStatus" id="orderStatus" disabled>
                                    <option value="Completed" <%= orderRecord.getOrderStatus().equals("Completed") ? "selected" : ""%>>Completed</option>
                                    <option value="Shipping" <%= orderRecord.getOrderStatus().equals("Shipping") ? "selected" : ""%>>Shipping</option>
                                    <option value="Delivery" <%= orderRecord.getOrderStatus().equals("Delivery") ? "selected" : ""%>>Delivery</option>
                                </select>

                            </div>
                        </td>
                    </tr>
                </table>

                <%-- copy the class='btn' code below and put it in your form after the table --%>
                <div class="btn" id="statusField">
                    <%
                        if (!orderRecord.getOrderStatus().equals("Completed")) {
                    %>
                    <button type="button" name="modify" id="modifyBtn" class="addNew">
                        <i class="fa-solid fa-pen-to-square"></i>
                        Modify Order
                    </button>
                <%  } %>
                    <button type="button" name="exit" id="exit" class="addNew" onclick="window.location.href = 'staff_order.jsp';">
                        <i class="fa-solid fa-right-from-bracket"></i>
                        Exit
                    </button> 
                </div>

                <div class="btn" id="modifyField">
                    <button type="submit" name="modifyProd" id="modifyProd" class="addNew">                        
                        Confirm
                        <input type="hidden" name="action" value="updateOrder"/>
                    </button>
                    <button type="reset" name="cancelModifyProd" id="cancelModifyProd" class="cancelAdd">
                        Cancel
                    </button>
                </div>
            </form>
            <%
                }
            %>
        </section>
        <script>
            $('#prod-form').submit(function (event) {
                event.preventDefault();

                var formData = {
                    orderID: $('#orderID').val(),
                    orderStatus: $('#orderStatus').val(),
                    action: 'updateOrder'
                };

                $.ajax({
                    url: 'maintainOrderControl',
                    type: 'POST',
                    data: formData,
                    success: function (response) {
                        if (response.error) {
                            alert('Error updating order.');
                        } else {
                            alert("Order updated successfully!");
                            window.location.href = 'staff_order.jsp';
                        }
                    },
                    error: function (xhr, status, error) {
                        alert('There is an error in updating order.');
                    }
                });
            });
        </script>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
