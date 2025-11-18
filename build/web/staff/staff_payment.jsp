<%-- 
    Document   : staff_order
    Created on : May 1, 2024, 2:58:57 PM
    Author     : Chloe
--%>

<%@page import="controller.MaintainPaymentControl" %>
<%@page import="domain.Payment" %>
<%@page import="da.PaymentDA" %>
<%@page import="java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:useBean id="paymentRecord" scope="page" class="controller.MaintainPaymentControl" />
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Transaction</title>
        <link href="../css/record_table.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_order.css" rel="stylesheet" type="text/css"/>

        <!-- Include jQuery and DataTables CSS -->
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <link rel="stylesheet" href="https://cdn.datatables.net/2.0.5/css/dataTables.dataTables.css" />
        <link rel="stylesheet" href="https://cdn.datatables.net/2.0.5/css/dataTables.dataTables.css" />
        <!-- Include DataTables JS -->
        <script src="https://cdn.datatables.net/2.0.5/js/dataTables.js"></script>
        <script>
            $(document).ready(function () {
                $('#record-table').DataTable();
                
                $('#record-table tbody').on('click', 'tr', function () {
                    var orderID = $(this).find('td:nth-child(5)').text();
                    window.location.href = 'staff_receipt.jsp?oid=' + orderID;
                });

                let table = new DataTable('#record-table');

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
                    table.draw();
                }
                document.getElementById('min').addEventListener('change', handleDateInput);
                document.getElementById('max').addEventListener('change', handleDateInput);

                // Check if page is refreshed
                let isRefreshed = performance.navigation.type === 1;
                if (isRefreshed) {
                    document.getElementById('min').value = '';
                    document.getElementById('max').value = '';
                    document.getElementById('status').selectedIndex = 0;
                }

                function handlePaymentMethodInput() {
                    let selectedMethod = document.getElementById('method').value.toLowerCase();
                    DataTable.ext.search.pop();
                    DataTable.ext.search.push(function (settings, data, dataIndex) {
                        let paymentMethod = data[2].toLowerCase();

                        if (selectedMethod === 'method') {
                            return true; // Skip filtering if "Select Method" is chosen
                        } else if (paymentMethod === selectedMethod) {
                            return true;
                            paymentMethod = '';// Return true if the payment method matches the selected method
                        } else {
                            return false; // Otherwise, exclude this row from the filtered results
                        }
                    });
                    table.draw();
                }
                document.getElementById('method').addEventListener('change', handlePaymentMethodInput);

                function resetFilters() {
                    document.getElementById('min').value = '';
                    document.getElementById('max').value = '';
                    document.getElementById('method').selectedIndex = 0; // Select the default option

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
                font-size: 25px;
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
            <h1>Transaction</h1> 
            <table border="0" cellspacing="5" cellpadding="5"> 
                <tr>
                    <td class="start-date">Start date:</td>
                    <td><input type="date" id="min" name="min" class="start-date"></td>
                    <td class="end-date">End date:</td>
                    <td><input type="date" id="max" name="max" class="end-date"></td>
                    <td class="method">Payment Method:</td>
                    <td>
                        <select name="method" id="method" class="method" style="width: 150px;">
                            <option value="method" selected>Select Method</option>
                            <option value="bank">Bank</option>
                            <option value="ewallet">Ewallet</option>
                            <option value="card">Card</option>
                        </select>
                    </td>
                    <td><input type="reset" id="restart" class="restart" value="Clear"></td>
                </tr>
            </table>
            <table class="record-table" id="record-table" style="width: 100%; font-size: 20px;">
                <thead>
                    <tr>
                        <th style="text-align: center;">Payment ID</th>
                        <th style="text-align: center;">Date & Time</th>
                        <th style="text-align: center;">Method</th>
                        <th style="text-align: center;">Total Price</th>
                        <th style="text-align: center;">Order ID</th>
                        <th style="text-align: center;">User ID</th>
                    </tr>
                </thead>
                <tbody>
                    <% ArrayList<Payment> payList = paymentRecord.getAllRecord();
                        int numPages = (int) Math.ceil(payList.size() / 10.0);
                        if (payList.isEmpty()) {
                    %>
                <br/> 
                <hr style="margin-top: 20px"/> 
                <b id="empty-list">
                    No Payment Record Found.</b> 
                <br/>
                <% } else {
                    for (Payment payment : payList) {
                %>
                <tr class="record">
                    <td style="text-align: center;"><%= payment.getPaymentID()%></td>
                    <td style="text-align: center;"><%= payment.getFormattedPayDT()%></td>
                    <td style="text-align: center;"><%= payment.getPayMethod()%></td>
                    <td style="text-align: center;">RM <%= String.format("%.2f", payment.getPayTotal())%></td>
                    <td style="text-align: center;"><%= payment.getOrderValue()%></td>
                    <td style="text-align: center;"><%= payment.getUserValue()%></td>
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
