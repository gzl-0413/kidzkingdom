<%-- 
    Document   : report
    Created on : 3 May 2024, 6:51:12 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="domain.Report" %>
<%@page import="javax.servlet.RequestDispatcher" %>
<%@page import="java.util.*" %>
<%@page import="com.google.gson.*" %>
<%@page errorPage = "report_error.jsp" %>

<%@page import="da.CategorySalesReport" %>
<%@page import="da.CustomerPurchaseReport" %>
<%@page import="da.SalesProductReport" %>
<%@page import="da.CustomerStateReport" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Report</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
        <link href="../css/report.css" rel="stylesheet" type="text/css"/>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <script src="https://cdn.amcharts.com/lib/4/core.js"></script>
        <script src="https://cdn.amcharts.com/lib/4/charts.js"></script>
        <script src="https://cdn.amcharts.com/lib/4/themes/animated.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/3.7.0/chart.min.js"></script>
        <script src="../js/report.js" type="text/javascript"></script>
    </head>
    <body>
        <% 
            String type = (String) session.getAttribute("type");
            Report report = null;

            // cast your own report at here;
            if(type.equals("categorySales")){
                report = (CategorySalesReport) session.getAttribute("report");
            } else if (type.equals("customerRegis")) {
                report = (CustomerPurchaseReport) session.getAttribute("report");
            } else if (type.equals("productSales")) {
                report = (SalesProductReport) session.getAttribute("report");
            } else if (type.equalsIgnoreCase("countrySales")){
                report = (CustomerStateReport) session.getAttribute("report");
            } else {
        %>
        <script>window.location.href = 'report_error.jsp'; </script>
        <%  } %>
        <header>
            <span class="logo">
                <img src="../image/reportLogo.png" alt="ball" weight="180px" height="130px" class="logo"/>
            </span>
            <div class="companyNameAdd">
                <h1>KidzKingdom</h1>
                <p>77, Lorong Lembah Permai 3,<br/>11200 Tanjung Bungah,<br/> Pulau Pinang.</p>
            </div>
            <div class="dateTimeInfo">
                <p>
                    <b>Generate Date Time: </b> <%= report.getGenerateDateTime() %>
                </p>
                <p>
                    <b>Generate By: </b> <%= report.getName() %>
                </p>
            </div>
        </header>
        <hr/>

        <section class="main-content">
            <section class="title">
                <h1><%= report.getTitle() %></h1>
                <p>From <%= report.getStartDate() %> To <%= report.getEndDate() %></p>
            </section>

            <section class="content">
                <%-- guys, please put your report content code at here
                    use if-else statement
                --%>
                <% 
                    if(report instanceof CategorySalesReport){
                        report.generateReport(session);
                        ArrayList<String> ctgID = new ArrayList<String>();
                        ArrayList<String> ctgName = new ArrayList<String>();
                        ArrayList<Integer> qty = new ArrayList<Integer>();
                        List<Object[]> ctgSales = (List<Object[]>) session.getAttribute("ctgSales");
                        if(ctgSales == null || ctgSales.isEmpty()){
                            RequestDispatcher dispatcher = request.getRequestDispatcher("report_error.jsp");
                            dispatcher.forward(request, response);
                        } else {
                            for (Object[] data : ctgSales) {
                                String categoryID = (String) data[0];
                                String categoryName = (String) data[1];
                                Integer totalQuantity = ((Number) data[2]).intValue();
                                ctgID.add(categoryID);
                                ctgName.add(categoryName);
                                qty.add(totalQuantity);
                            }
                %>
                <section class="report1">
                    <script>displayCtgChart(<%= new Gson().toJson(ctgName) %>, <%= new Gson().toJson(qty) %>);</script>
                    <div class='chart'>
                        <p class="label">Sales by Category</p>
                        <div class="pie" id='ctgSalesChart' style="width: 100%; height: 400px;"></div>
                    </div>
                    <div class="table">
                        <table class="report-table">
                            <thead>
                                <tr>
                                    <th>Category ID</th>
                                    <th>Category Name</th>
                                    <th>Sales</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%  for(int i = 0; i < ctgID.size(); i++){ %>
                                <tr>
                                    <td><%= ctgID.get(i) %></td>
                                    <td><%= ctgName.get(i) %></td>
                                    <td><%= qty.get(i) %></td>
                                </tr>
                                <%  } %>
                            </tbody>
                        </table>
                    </div>
                </section>
                <div class="page-break"></div>
                <%
                    ArrayList<String> prodID = new ArrayList<String>();
                    ArrayList<String> prodName = new ArrayList<String>();
                    ArrayList<Integer> prodQty = new ArrayList<Integer>();
                    List<Object[]> ctgProdSales = (List<Object[]>) session.getAttribute("ctgProdSales");
                    if(ctgProdSales == null || ctgProdSales.isEmpty()){
                        RequestDispatcher dispatcher = request.getRequestDispatcher("report_error.jsp");
                        dispatcher.forward(request, response);
                    } else {
                        for (Object[] data : ctgProdSales) {
                            String productID = (String) data[0];
                            String productName = (String) data[1];
                            Integer quantity = ((Number) data[2]).intValue();
                            prodID.add(productID);
                            prodName.add(productName);
                            prodQty.add(quantity);
                        }
                %>
                <section class="report2">
                    <script>displayCtgProd(<%= new Gson().toJson(prodName) %>, <%= new Gson().toJson(prodQty) %>);</script>
                    <div class='chart'>
                        <p class="label">Product Sales in <%= ctgName.get(0) %></p>
                        <div class="pie" id='ctgProdSalesChart' style="width: 100%; height: 400px;"></div>
                    </div>
                    <div class="table">
                        <table class="report-table">
                            <thead>
                                <tr>
                                    <th>Product ID</th>
                                    <th>Product Name</th>
                                    <th>Sales</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%  for(int i = 0; i < prodID.size(); i++){ %>
                                <tr>
                                    <td><%= prodID.get(i) %></td>
                                    <td><%= prodName.get(i) %></td>
                                    <td><%= prodQty.get(i) %></td>
                                </tr>
                                <%  } %>
                            </tbody>
                        </table>
                    </div>
                </section>
                <%  } } } else if (report instanceof CustomerStateReport) {
                        report.generateReport(session);
                        ArrayList<String> state = new ArrayList<String>();
                        ArrayList<Integer> qty = new ArrayList<Integer>();
                        List<Object[]> custState = (List<Object[]>) session.getAttribute("custState");
                        if (custState == null || custState.isEmpty()) {
                            RequestDispatcher dispatcher = request.getRequestDispatcher("report_error.jsp");
                            dispatcher.forward(request, response);
                        } else {
                            for (Object[] data : custState) {
                                String stateName = (String) data[0];
                                Integer quantity = ((Number) data[1]).intValue();
                                state.add(stateName);
                                qty.add(quantity);
                            }
                            %>

                <section class="report1">
                    <h1>Customer State Overview</h1>
                    <script>displayStateChart(<%= new Gson().toJson(state)%>, <%= new Gson().toJson(qty)%>);</script>

                    <div class="chart">
                        <div class="pie" id="statePieChart" style="width: 100%; height: 400px;"></div>
                    </div>

                    <div class="table">
                        <table class="report-table">
                            <thead>
                                <tr>
                                    <th>State</th>
                                    <th>Quantity</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%  for (int i = 0; i < state.size(); i++) {%>
                                <tr>
                                    <td><%= state.get(i)%></td>
                                    <td><%= qty.get(i)%></td>
                                </tr>
                                <%  }%>
                            <tbody>
                        </table>
                    </div>
                </section>

                <div class="page-break"></div>

                <%  if(report instanceof CustomerStateReport) {
                        report.generateReport(session);
                        ArrayList<String> sOrder = new ArrayList<String>();
                        ArrayList<Integer> sQty = new ArrayList<Integer>();
                        List<Object[]> stateSales = (List<Object[]>) session.getAttribute("stateSales");
                        if (stateSales == null || stateSales.isEmpty()) {
                            RequestDispatcher dispatcher = request.getRequestDispatcher("report_error.jsp");
                            dispatcher.forward(request, response);
                        } else {
                            for (Object[] data : stateSales) {
                                String stateOrder = (String) data[0];
                                Integer salesQty = ((Number) data[1]).intValue();
                                sOrder.add(stateOrder);
                                sQty.add(salesQty);
                            }
                        }
                %>

                <section class="report2">
                    <h1>State Sales Overview</h1>
                    <script>displayStateSalesChart(<%= new Gson().toJson(sOrder)%>, <%= new Gson().toJson(sQty)%>);</script>
                    <div class='chart'>
                        <div class="pie" id='StateSalesPieChart' style="width: 100%; height: 400px;"></div>
                    </div>
                    <div class="table">
                        <table class="report-table">
                            <thead>
                                <tr>
                                    <th>State</th>
                                    <th>Sales(qty)</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%  for (int i = 0; i < sOrder.size(); i++) {%>
                                <tr>
                                    <td><%= sOrder.get(i)%></td>
                                    <td><%= sQty.get(i)%></td>
                                </tr>
                                <%  } %>
                            </tbody>
                        </table>
                    </div>
                </section>
                <%  } } } else if(report instanceof CustomerPurchaseReport){
                        report.generateReport(session);
                        ArrayList<String> userID = new ArrayList<String>();
                        ArrayList<String> username = new ArrayList<String>();
                        ArrayList<Integer> quantity = new ArrayList<Integer>();
                        ArrayList<Double> totalPurchase = new ArrayList<Double>();
                        List<Object[]> custPurList = (List<Object[]>) session.getAttribute("custPurList");
                        if(custPurList == null || custPurList.isEmpty()){
                            RequestDispatcher dispatcher = request.getRequestDispatcher("report_error.jsp");
                            dispatcher.forward(request, response);
                        } else {
                            for (Object[] data : custPurList) {
                                String userIDdata = (String) data[0];
                                String usernameData = (String) data[1];
                                Double totalPurchaseData = (Double) data[2];
                                Integer quantityData = (Integer) data[3];
                                userID.add(userIDdata);
                                username.add(usernameData);
                                totalPurchase.add(totalPurchaseData);
                                quantity.add(quantityData);
                            }
                            System.out.println("got1");
                %>
                <section class="report1">
                    <script>displayTopCustPurDaily(<%= new Gson().toJson(userID) %>, <%= new Gson().toJson(totalPurchase) %>, <%= new Gson().toJson(quantity) %>);</script>
                    <div class='chart'>
                        <p class="label">Top 10 Customer Purchase</p>
                        <div class="line" id='custPurLine' style="width: 100%; height: 600px;"></div>
                    </div>
                    <div class="table">
                        <table class="report-table">
                            <thead>
                                <tr>
                                    <th>User ID</th>
                                    <th class="custPurUsername">Username</th>
                                    <th>Total Purchase Quantity</th>
                                    <th>Total Purchase Amount (RM)</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%  for(int i = 0; i < userID.size(); i++){ %>
                                <tr>
                                    <td><%= userID.get(i) %></td>
                                    <td><%= username.get(i) %></td>
                                    <td><%= quantity.get(i) %></td>
                                    <td><%= String.format("%.2f", totalPurchase.get(i)) %></td>
                                </tr>
                                <%  } %>
                            </tbody>
                        </table>
                    </div>
                </section>
                <%  } } else if (report instanceof SalesProductReport) {
                        report.generateReport(session);
                        ArrayList<String> productID = new ArrayList<String>();
                        ArrayList<String> productName = new ArrayList<String>();
                        ArrayList<Integer> quantity = new ArrayList<Integer>();
                        ArrayList<Double> revenue = new ArrayList<Double>();
                        List<Object[]> prodSales = (List<Object[]>) session.getAttribute("prodSales");
                        if (prodSales == null || prodSales.isEmpty()) {
                            RequestDispatcher dispatcher = request.getRequestDispatcher("report_error.jsp");
                            dispatcher.forward(request, response);
                        } else {
                            for (Object[] data : prodSales) {
                                String prodIDData = (String) data[0];
                                String prodNameData = (String) data[1];
                                Integer totalQtyData = (Integer) data[2];
                                Double revenueData = (Double) data[3];
                                productID.add(prodIDData);
                                productName.add(prodNameData);
                                quantity.add(totalQtyData);
                                revenue.add(revenueData);
                            }
                            System.out.println("GOT DATA");
                %>
                <section class="report1">
                    <script>displayTopProduct(<%= new Gson().toJson(productID)%>, <%= new Gson().toJson(quantity)%>, <%= new Gson().toJson(revenue)%>);</script>
                    <div class='chart'>
                        <p class="label">Top 10 Products Sold</p>
                        <div class="line" id='topProdLine' style="width: 100%; height: 600px;"></div>
                    </div>
                    <div class="table">
                        <table class="report-table">
                            <thead>
                                <tr>
                                    <th>Product ID</th>
                                    <th class="prodSalesName">Product Name</th>
                                    <th>Total Quantity</th>
                                    <th>Total Revenue (RM)</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%  for (int i = 0; i < productID.size(); i++) {%>
                                <tr>
                                    <td><%= productID.get(i)%></td>
                                    <td><%= productName.get(i)%></td>
                                    <td><%= quantity.get(i)%></td>
                                    <td><%= String.format("%.2f", revenue.get(i))%></td>
                                </tr>
                                <%  } %>
                            </tbody>
                        </table>
                    </div>
                </section>
                <% } } else {%>
                <script>window.location.href = 'report_error.jsp';</script>
                <% } %>
            </section>

            <div class="btn">
                <button type="button" id="print" name="print" onclick="window.print()" class="addNew">
                    <i class="fa-solid fa-print"></i>
                    Print
                </button>
                <button type="button" name="exit" id="exit" class="cancelAdd">
                    <i class="fa-solid fa-right-from-bracket"></i>
                    Exit
                </button>
            </div>
        </section>
        
        <footer>
            &copy; Copyrighted.2024 Developed by [KidzKingdom]. All rights reserved.
        </footer>
    </body>
</html>
