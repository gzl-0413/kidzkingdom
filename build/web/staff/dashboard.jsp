<%-- 
    Document   : dashboard
    Created on : 7 May 2024, 11:38:53 pm
    Author     : USER
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.*"%>
<%@page import="java.time.*" %>
<%@page import="java.time.format.*" %>
<%@page import="com.google.gson.*" %>
<%@page import="da.Rating_DA"%>
<%@page import="domain.Report" %>
<jsp:useBean id="rating" scope="page" class="controller.MaintainRatingControl"></jsp:useBean>
<jsp:useBean id="productSales" scope="page" class="controller.MaintainProductControl"></jsp:useBean>

<%@page import="da.CategorySalesReport" %>
<%@page import="da.CustomerPurchaseReport" %>

    <!DOCTYPE html>
    <html>
        <head>
            <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
            <title>Dashboard</title>
        <% String alertMessage = (String) request.getAttribute("alertMessage");
            System.out.println("alertMessage" + alertMessage);
            if (alertMessage != null && !alertMessage.isEmpty()) {%>
        <script type="text/javascript">
            var confirmation = confirm('<%= alertMessage%>');
            if (confirmation) {
                window.location.href = "staff_updatePassword.jsp";
            } else {
                window.location.href = "dashboard.jsp";
            }
        </script>
        <% } %>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <script src="https://cdn.amcharts.com/lib/4/core.js"></script>
        <script src="https://cdn.amcharts.com/lib/4/charts.js"></script>
        <script src="https://cdn.amcharts.com/lib/4/themes/animated.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
        <script src="https://cdnjs.cloudflare.com/ajax/libs/Chart.js/2.9.4/Chart.min.js"></script>
        <link href="../css/dashboard.css" rel="stylesheet" type="text/css"/>
        <script src="../js/report.js" type="text/javascript"></script>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />
        <section class="main-content">
            <section class="dash-box">
                <section class="GZL">
                <%
                    LocalDate endDate = LocalDate.now();
                    LocalDate startDate = endDate.minusMonths(1);
                    CustomerPurchaseReport customerPurchaseReport = new CustomerPurchaseReport("Customer Purchase Rate", "Customer Purchase Rate", startDate, endDate);
                    customerPurchaseReport.generateReport(session);
                %>
                    <h1>Customer Purchases Rate</h1>
                        <p class="label">Top 5 Customers by Purchase Amount</p>
                        <div class="GZL-container">
                            <div class="custPurChart">
                                <%
                                    ArrayList<String> userID = new ArrayList<String>();
                                    ArrayList<String> username = new ArrayList<String>();
                                    ArrayList<Integer> quantity = new ArrayList<Integer>();
                                    ArrayList<Double> totalPurchase = new ArrayList<Double>();
                                    List<Object[]> custPurList = (List<Object[]>) session.getAttribute("custPurList");

                                    int count1 = 0;
                                    for (Object[] data : custPurList) {
                                        String userIDdata = (String) data[0];
                                        String usernameData = (String) data[1];
                                        Double totalPurchaseData = (Double) data[2];
                                        Integer quantityData = (Integer) data[3];
                                        userID.add(userIDdata);
                                        username.add(usernameData);
                                        totalPurchase.add(totalPurchaseData);
                                        quantity.add(quantityData);
                                        count1 ++;
                                        if (count1 >= 5) {
                                            break;
                                        }
                                    }

                                %>
                                <script>displayTopCustPurWithoutScroll(<%= new Gson().toJson(userID) %>, <%= new Gson().toJson(totalPurchase) %>, <%= new Gson().toJson(quantity) %>);</script>
                                <div class="line" id='custPurLine' style="width: 340px; height: 300px;"></div>
                            </div>
                        
                        <table class="custPurTable">
                            <thead>
                                <tr>
                                    <th>User ID</th>
                                    <th>Username</th>
                                    <th>Quantity</th>
                                    <th>Total Purchase (RM)</th>
                                </tr>
                            </thead>
                            <tbody>
                            <% 
                            if (custPurList != null) {
                                int count = 0;
                                for (Object[] result : custPurList) {
                                    if (count >= 5) {
                                        break; // Exit the loop after displaying the first 5 records
                                    }
                                    String userIDD = (String) result[0];
                                    String usernameD = (String) result[1];
                                    Double totalPurchaseD = (Double) result[2];
                                    Integer quantityD = (Integer) result[3];
                            %>
                                <tr>
                                    <td><%= userIDD %></td>
                                    <td><%= usernameD %></td>
                                    <td><%= quantityD %></td>
                                    <td><%= String.format("%.2f", totalPurchaseD) %></td>
                                </tr>
                            <% 
                                    count++;
                                }
                            }
                            %>
                            </tbody>
                        </table>
                    </div>
                </section>
            </section>
            <section class="dash-box">
                <section class="wl">
                    <h1>Customer Satisfaction</h1>
                    <%
                        // Initialization
                        int[] dataStar = new int[5];
                        int result = 0;

                        double avg = rating.overallAvg();
                        double total = avg / 5.0 * 100.00;
                        int percentage1 = (int) total;
                    %>
                    <div class="allRating">
                        <p>Rating Percentage: <b><%=percentage1%> % (
                                <% if (percentage1 > 89) {
                                        result = 1;%>
                                Very High 
                                <%} else if (percentage1 >= 60 && percentage1 <= 89) {
                                    result = 2;%>
                                High
                                <%} else if (percentage1 >= 30 && percentage1 < 60) {
                                    result = 3;%>
                                Low
                                <%} else if (percentage1 >= 0 && percentage1 < 30) {
                                    result = 4;%>
                                Very Low
                                <%}%>
                                Percentage)
                            </b>
                        </p>
                        <div class="myChart">
                            <canvas id="myChart" width="280" height="175"></canvas>
                            <div class="titleBarChart">Overall Rate Star on Our Products</div>
                        </div>
                        <table class="scale-score">
                            <caption>Percentage Rating Scale Score</caption>
                            <tr>
                                <td>Percentage (%)</td>
                                <td>Interpretation</td>
                            </tr>
                            <%if (result == 4) {%>
                            <tr style="color:red;">
                                <td> 0 - 29</td>
                                <td >Very Low</td>
                            </tr>
                            <%} else {%>
                            <tr>
                                <td> 0 - 29</td>
                                <td >Very Low</td>
                            </tr>
                            <%}
                                if (result == 3) {%>
                            <tr style="color:pink;">
                                <td> 30 - 59</td>
                                <td>Low</td>
                            </tr>
                            <%} else {%>
                            <tr>
                                <td> 30 - 59</td>
                                <td>Low</td>
                            </tr>
                            <%}
                                if (result == 2) {%>
                            <tr style="color:blue;">
                                <td> 60 - 89</td>
                                <td>High</td>
                            </tr>
                            <%} else {%>
                            <tr>
                                <td> 60 - 89</td>
                                <td>High</td>
                            </tr>
                            <%}
                                if (result == 1) {%>
                            <tr style="color:purple;">
                                <td> 90 - 100</td>
                                <td>Very High</td>
                            </tr>
                            <%} else {%>
                            <tr>
                                <td> 90 - 100</td>
                                <td>Very High</td>
                            </tr>
                            <%}%>
                        </table>
                        <div class="star-score">
                            <span class="starRate">Star Rate:</span>
                            <%
                                // Retrieve all ratings from the map
                                Map<Integer, Integer> starRate = rating.retrieveAllRatings();
                                // Loop to generate filled stars
                                for (int i = 1; i < 6; i++) { %>
                            <div class="stars">
                                <% // Generate filled stars
                                    for (int j = 0; j < i; j++) { %>
                                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="star" viewBox="0 0 16 16">
                                <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                                </svg>
                                <% } %>
                                <% // Generate unfilled stars
                                    for (int j = 5; j > i; j--) { %>
                                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="star" viewBox="0 0 16 16">
                                <path d="M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z"/>
                                </svg>
                                <% } %>
                                <% // Display rating countfor 
                                    int p = 0;
                                    for (Map.Entry<Integer, Integer> entry : starRate.entrySet()) {
                                        if (entry.getKey() == i) {
                                            double e = (double) entry.getValue() / (double) rating.countRating() * 100.00;
                                            int percentage = (int) e;
                                %>
                                <span class="count"><%=percentage%>% (<%=entry.getValue()%>)</span>
                                <%
                                        }
                                        dataStar[p] = entry.getValue();
                                        p++;
                                    } %>
                            </div>
                            <% }%>
                        </div>
                        <div class="high-low">
                            <%
                                Map.Entry<String, Map<Double, Integer>> high = rating.findHighestRatingProduct(rating.ratingProductDashBoard());
                                Map.Entry<String, Map<Double, Integer>> low = rating.findLowestRatingProduct(rating.ratingProductDashBoard());
                            %>
                            <div class="high">
                                <span>Highest Satisfaction Product</span>
                                <div class="high-detail">
                                    <p><%=high.getKey()%></p>
                                    <div class="high-low-star">
                                        <%
                                            double star = high.getValue().keySet().iterator().next();
                                            int starInt = (int) star;
                                            double halfStar = star - (double) starInt;
                                            int emptyStar = 5 - starInt;
                                            for (int j = 0; j < starInt; j++) { %>
                                        <svg xmlns="http://www.w3.org/2000/svg" width="13" height="13" fill="currentColor" class="star" viewBox="0 0 16 16">
                                        <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                                        </svg>
                                        <%}
                                            if (halfStar != 0) {%>
                                        <svg xmlns="http://www.w3.org/2000/svg" width="13" height="13" fill="currentColor" class="star" viewBox="0 0 16 16">
                                        <path d="M5.354 5.119 7.538.792A.52.52 0 0 1 8 .5c.183 0 .366.097.465.292l2.184 4.327 4.898.696A.54.54 0 0 1 16 6.32a.55.55 0 0 1-.17.445l-3.523 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256a.5.5 0 0 1-.146.05c-.342.06-.668-.254-.6-.642l.83-4.73L.173 6.765a.55.55 0 0 1-.172-.403.6.6 0 0 1 .085-.302.51.51 0 0 1 .37-.245zM8 12.027a.5.5 0 0 1 .232.056l3.686 1.894-.694-3.957a.56.56 0 0 1 .162-.505l2.907-2.77-4.052-.576a.53.53 0 0 1-.393-.288L8.001 2.223 8 2.226z"/>
                                        </svg>
                                        <%  emptyStar--;
                                            }
                                            if (emptyStar != 0) {
                                                for (int j = 0; j < emptyStar; j++) { %>
                                        <svg xmlns="http://www.w3.org/2000/svg" width="13" height="13" fill="currentColor" class="star" viewBox="0 0 16 16">
                                        <path d="M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z"/>
                                        </svg>
                                        <%}
                                            }%>
                                    </div>
                                    <p class="star-detail"><%=String.format("%.1f", star)%>/5.0 (<%=high.getValue().values().iterator().next()%>)</p>
                                </div>
                            </div> 
                            <div class="low">
                                <span>Lowest Satisfaction Product</span>
                                <div class="low-detail">
                                    <p style = "margin-top: 0" > <%=low.getKey()%></p>
                                    <div class="high-low-star">
                                        <%
                                            double lowstar = low.getValue().keySet().iterator().next();
                                            int lowstarInt = (int) lowstar;
                                            double lowhalfStar = lowstar - (double) lowstarInt;
                                            int lowemptyStar = 5 - lowstarInt;
                                            for (int j = 0; j < lowstarInt; j++) { %>
                                        <svg xmlns="http://www.w3.org/2000/svg" width="13" height="13" fill="currentColor" class="star" viewBox="0 0 16 16">
                                        <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                                        </svg>
                                        <%}
                                            if (lowhalfStar != 0) {%>
                                        <svg xmlns="http://www.w3.org/2000/svg" width="13" height="13" fill="currentColor" class="star" viewBox="0 0 16 16">
                                        <path d="M5.354 5.119 7.538.792A.52.52 0 0 1 8 .5c.183 0 .366.097.465.292l2.184 4.327 4.898.696A.54.54 0 0 1 16 6.32a.55.55 0 0 1-.17.445l-3.523 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256a.5.5 0 0 1-.146.05c-.342.06-.668-.254-.6-.642l.83-4.73L.173 6.765a.55.55 0 0 1-.172-.403.6.6 0 0 1 .085-.302.51.51 0 0 1 .37-.245zM8 12.027a.5.5 0 0 1 .232.056l3.686 1.894-.694-3.957a.56.56 0 0 1 .162-.505l2.907-2.77-4.052-.576a.53.53 0 0 1-.393-.288L8.001 2.223 8 2.226z"/>
                                        </svg>
                                        <%  lowemptyStar--;
                                            }
                                            if (lowemptyStar != 0) {
                                                for (int j = 0; j < lowemptyStar; j++) { %>
                                        <svg xmlns="http://www.w3.org/2000/svg" width="13" height="12" fill="currentColor" class="star" viewBox="0 0 16 16">
                                        <path d="M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z"/>
                                        </svg>
                                        <%}
                                            }%>
                                    </div>
                                    <p class="star-detail"><%=String.format("%.1f", lowstar)%>/5.0 (<%=low.getValue().values().iterator().next()%>)</p>
                                </div>
                            </div>
                        </div>
                    </div>
                    </div>
                </section>
            </section>
            <section class="dash-box">
                <section class="LZ">                    
                    <h1>Sales By Product</h1>
                    <p class="label" id="label-product">Top 5 Sold Products</p>
                    <div class="product-container">
                        <div class="chart">
                            <%
                                List<Object[]> prodSales = (List<Object[]>) productSales.getPastThirtyProductSales();
                                ArrayList<String> productID = new ArrayList<String>();
                                ArrayList<String> productName = new ArrayList<String>();
                                ArrayList<Integer> prodQty = new ArrayList<Integer>();
                                ArrayList<Double> revenue = new ArrayList<Double>();
                                for (Object[] data : prodSales) {
                                    String prodIDData = (String) data[0];
                                    String prodNameData = (String) data[1];
                                    Integer totalQtyData = (Integer) data[2];
                                    Double revenueData = (Double) data[3];
                                    productID.add(prodIDData);
                                    productName.add(prodNameData);
                                    prodQty.add(totalQtyData);
                                    revenue.add(revenueData);
                                }
                                System.out.println("GOT DATA IN DASHBOARD");
                            %>
                            <script>displayTop5Product(<%= new Gson().toJson(productID)%>, <%= new Gson().toJson(prodQty)%>, <%= new Gson().toJson(revenue)%>);</script>
                            <div class="line" id='topProdLine' style="width: 125%; height: 300px;"></div>
                        </div>
                        <table class="product-table">
                            <thead>
                                <tr>
                                    <th>Product ID</th>
                                    <th>Total Quantity</th>
                                    <th>Total Revenue (RM)</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%  for (int i = 0; i < productID.size(); i++) {%>
                                <tr>
                                    <td><%= productID.get(i)%></td>
                                    <td><%= prodQty.get(i)%></td>
                                    <td><%= String.format("%.2f", revenue.get(i))%></td>
                                </tr>
                                <%  }%>
                            </tbody>
                        </table>
                    </div>
                </section>
            </section>
            <section class="dash-box">
                <section class="PJX">
                <%
                    CategorySalesReport ctgSalesReport = new CategorySalesReport("", "", startDate, endDate);
                    ctgSalesReport.generateReport(session);
                %>
                    <h1>Sales By Category</h1>
                        <p class="label">Top 5 Category By Sales</p>
                        <div class="PJX-container">
                                <%
                                    ArrayList<String> ctgID = new ArrayList<String>();
                                    ArrayList<String> ctgName = new ArrayList<String>();
                                    ArrayList<Integer> qty = new ArrayList<Integer>();
                                    List<Object[]> ctgSales = (List<Object[]>) session.getAttribute("ctgSales");

                                    int salesCount = 0;
                                    for (Object[] data : ctgSales) {
                                        String categoryID = (String) data[0];
                                        String categoryName = (String) data[1];
                                        Integer totalQuantity = ((Number) data[2]).intValue();
                                        ctgID.add(categoryID);
                                        ctgName.add(categoryName);
                                        qty.add(totalQuantity);
                                        salesCount ++;
                                        if (salesCount >= 5) {
                                            break;
                                        }
                                    }
                                %>
                            <div class="chart">
                                <script>display5CtgChart(<%= new Gson().toJson(ctgName) %>, <%= new Gson().toJson(qty) %>);</script>
                                <div class="pie" id='ctgSalesChart' style="width: 340px; height: 300px;"></div>
                            </div>
                        
                        <table class="ctgSalesTable">
                            <thead>
                                <tr>
                                    <th>Category ID</th>
                                    <th>Category Name</th>
                                    <th>Sales</th>
                                </tr>
                            </thead>
                            <tbody>
                            <%  if (ctgSales != null) {
                                salesCount = 0;
                                for (Object[] data : ctgSales) {
                                    if (salesCount >= 5) {
                                        break; // Exit the loop after displaying the first 5 records
                                    }
                                    String categoryID = (String) data[0];
                                    String categoryName = (String) data[1];
                                    Integer totalQuantity = ((Number) data[2]).intValue();
                            %>
                                <tr>
                                    <td><%= ctgID.get(salesCount) %></td>
                                    <td><%= ctgName.get(salesCount) %></td>
                                    <td><%= qty.get(salesCount) %></td>
                                </tr>
                            <% 
                                    salesCount++;
                                }
                            }
                            %>
                            </tbody>
                        </table>
                    </div>
                </section>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
    <%
        String[] labelStar = {"1 star", "2 stars", "3 stars", "4 stars", "5 stars"};
    %>

    <script>
        var ctx3 = document.getElementById('myChart').getContext('2d');

        var dataStar = <%= new Gson().toJson(dataStar)%>;
        var labelStar = <%= new Gson().toJson(labelStar)%>;
        var myChart = new Chart(ctx3, {
            type: 'bar',
            data: {
                labels: labelStar,
                datasets: [{
                        label: 'Star Ratings',
                        data: dataStar,
                        backgroundColor: [
                            'rgba(255, 99, 132, 0.2)',
                            'rgba(54, 162, 235, 0.2)',
                            'rgba(255, 206, 86, 0.2)',
                            'rgba(75, 192, 192, 0.2)',
                            'rgba(153, 102, 255, 0.2)'
                        ],
                        borderColor: [
                            'rgba(255, 99, 132, 1)',
                            'rgba(54, 162, 235, 1)',
                            'rgba(255, 206, 86, 1)',
                            'rgba(75, 192, 192, 1)',
                            'rgba(153, 102, 255, 1)'
                        ],
                        borderWidth: 1
                    }]
            },
            options: {
                scales: {
                    yAxes: [{
                            ticks: {
                                beginAtZero: true
                            }
                        }]
                },
                // Set the height of the chart
                responsive: false,
                maintainAspectRatio: false,
                // Set the height explicitly
                height: 330
            }
        });
    </script>
</html>


