<%-- 
    Document   : staff_order
    Created on : May 1, 2024, 2:58:57 PM
    Author     : Chloe
--%>

<%@page import="controller.MaintainOrderControl" %>
<%@page import="domain.Order" %>
<%@page import="da.OrderDA" %>
<%@page import="java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:useBean id="orderRecord" scope="page" class="controller.MaintainOrderControl" />
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Order</title>
        <link href="../css/record_table.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_order.css" rel="stylesheet" type="text/css"/>
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <link rel="stylesheet" href="https://cdn.datatables.net/2.0.5/css/dataTables.dataTables.css" />
        <script src="https://cdn.datatables.net/2.0.5/js/dataTables.js"></script>
        <script>
            $(document).ready(function () {
                $('#record-table').DataTable();

                $('#record-table tbody').on('click', 'tr', function () {
                    var orderID = $(this).find('td:first-child').text();
                    window.location.href = 'order_edit.jsp?oid=' + orderID;
                });
                let table = new DataTable('#record-table');

                // Function to handle date input changes and filtering
                function handleDateInput() {
                    let minDateInput = document.getElementById('min');
                    let maxDateInput = document.getElementById('max');

                    if (minDateInput.value && maxDateInput.value) {
                        let startDate = new Date(minDateInput.value + 'T00:00:00'); // Set start time to 00:00:00
                        let endDate = new Date(maxDateInput.value + 'T23:59:59'); // Set end time to 23:59:59

                        if (endDate < startDate) {
                            alert('End date cannot be earlier than start date.');
                            minDateInput.value = ''; // Clear the start date input
                            maxDateInput.value = ''; // Clear the end date input

                            DataTable.ext.search.pop();
                            table.draw();
                            return;
                        }

                    }

                    // Custom filtering function which will search data in column one between two values
                    DataTable.ext.search.push(function (settings, data, dataIndex) {
                        let min = minDateInput.value ? new Date(minDateInput.value + 'T00:00:00') : null;
                        let max = maxDateInput.value ? new Date(maxDateInput.value + 'T23:59:59') : null;

                        let dataDateParts = data[1].split(' ')[0].split('-');
                        let dataDate = new Date(dataDateParts[2], dataDateParts[1] - 1, dataDateParts[0]);
                        
                        if ((!min && !max) || (min && max && dataDate >= min && dataDate <= max) || (min && !max && dataDate >= min) || (!min && max && dataDate <= max)) {
                            return true;
                        } else {
                            return false;
                        }
                    });

                    // Refilter the table
                    table.draw();
                }

                // Attach event listeners to date inputs
                document.getElementById('min').addEventListener('change', handleDateInput);
                document.getElementById('max').addEventListener('change', handleDateInput);
                // Check if page is refreshed
                let isRefreshed = performance.navigation.type === 1;
                if (isRefreshed) {
                    document.getElementById('min').value = ''; // Clear start date input
                    document.getElementById('max').value = ''; // Clear end date input
                    document.getElementById('status').selectedIndex = 0;
                }

                function handleOrderStatusInput() {
                    let selectedStatus = document.getElementById('status').value.toLowerCase();
                    DataTable.ext.search.pop();
                    DataTable.ext.search.push(function (settings, data, dataIndex) {
                        let orderStatus = data[3].toLowerCase();

                        if (selectedStatus === 'status') {
                            return true; // Skip filtering if "Select Method" is chosen
                        } else if (orderStatus === selectedStatus) {
                            return true;
                            orderStatus = '';// Return true if the payment method matches the selected method
                        } else {
                            return false; // Otherwise, exclude this row from the filtered results
                        }
                    });
                    table.draw();
                }
                document.getElementById('status').addEventListener('change', handleOrderStatusInput);

                function resetFilters() {
                    document.getElementById('min').value = '';
                    document.getElementById('max').value = '';
                    document.getElementById('status').selectedIndex = 0; // Select the default option

                    DataTable.ext.search.pop();
                    table.draw();
                }

                document.getElementById('restart').addEventListener('click', resetFilters);
            });
        </script>
    </head>
    <body>
        <style>
            div.dt-container div.dt-layout-cell.dt-end {
                font-size: 20px;
                text-align: right;
            }
            div.dt-container .dt-length,
            div.dt-container .dt-search,
            div.dt-container .dt-info,
            div.dt-container .dt-processing,
            div.dt-container .dt-paging {
                color: inherit;
                font-size: 25px;
            }
        </style>
        <jsp:include page="staff_header.jsp" />
        <section class='main-content' style="max-width: 80%; margin-left: 30px;">
            <h1>Order</h1> 
            <table border="0" cellspacing="5" cellpadding="5"> 
                <tr>
                    <td class="start-date">Start date:</td>
                    <td><input type="date" id="min" name="min" class="start-date"></td>
                    <td class="end-date">End date:</td>
                    <td><input type="date" id="max" name="max" class="end-date"></td>
                    <td class="method" >Order Status:</td>
                    <td>
                        <select name="status" id="status" class="method" style="width: 150px;">
                            <option value="method" selected>Select Status</option>
                            <option value="shipping">Shipping</option>
                            <option value="delivery">Delivery</option>
                            <option value="completed">Completed</option>
                        </select>
                    </td>
                    <td><input type="reset" id="restart" class="restart" value="Clear"></td>
                </tr>
            </table>
            <table class="record-table" id="record-table" style="width: 100%; font-size: 20px;">
                <thead>
                    <tr>
                        <th style="text-align: center;">Order ID</th>
                        <th style="text-align: center;">Date & Time</th>
                        <th style="text-align: center;">Total Price</th>
                        <th style="text-align: center;">Status</th>
                        <th style="text-align: center;">User ID</th>
                    </tr>
                </thead>
                <tbody>
                    <% ArrayList<Order> orderList = orderRecord.getAllRecord();
                        int numPages = (int) Math.ceil(orderList.size() / 10.0);
                        if (orderList.isEmpty()) {
                    %>
                <br/> 
                <hr style="margin-top: 20px"/> 
                <b id="empty-list">
                    No Order Record Found.</b> 
                <br/>
                <% } else {
                    for (Order order : orderList) {
                %>
                <tr class="record">
                    <td style="text-align: center;"><%= order.getOrderID()%></td>
                    <td style="text-align: center;"><%= order.getFormattedOrderDT()%></td>
                    <td style="text-align: center;">RM <%= String.format("%.2f", order.getOrderTotal())%></td>
                    <td style="text-align: center;"><%= order.getOrderStatus()%></td>
                    <td style="text-align: center;"><%= order.getUserOrder()%></td>
                    <% }
                        }
                    %>
                </tr>
                </tbody>
            </table>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
