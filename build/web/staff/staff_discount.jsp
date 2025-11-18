<%-- 
    Document   : staff_discount
    Created on : 20 Apr 2024, 10:08:49 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="controller.MaintainDiscountControl" %>
<%@page import="domain.Discount" %>
<%@page import="java.util.*" %>
<jsp:useBean id="discRecord" scope="page" class="controller.MaintainDiscountControl"></jsp:useBean>


<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Discount</title>
        <link href="../css/staff_discount.css" rel="stylesheet" type="text/css"/>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <script src="../js/staff_discount.js" type="text/javascript"></script>
        <link href="../css/record_table.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />
        
        <section class="main-content">
            <h1>Discount</h1>

            <div class="addNew-bar">
                <button type="button" name="btnAddNew" id='btnAddNew' class="btn">
                    <i class="fa fa-plus" aria-hidden="true"></i>
                    Add
                </button>

                <div id="search-ID">
                    <form name="searchDiscID" id="searchDiscID">
                        <input type="text" name="discID" id="discID" placeholder="Search From Discount ID"/>
                        <button type="submit" name="searchID" id="searchID" class="btn">
                            <i class="fa fa-search" aria-hidden="true"></i>
                        </button>
                    </form>
                </div>
            </div>

            <% 
                ArrayList<Discount> discList = discRecord.getAllDiscountRecord();
                if(discList.isEmpty()){
            %>
            <br/> <hr style="margin-top: 20px"/> <b id="empty-list">
                Not Discount Record Found. Please add in new discount record.</b> <br/>
            <%  } else { %>
            <div class="search-bar">
                <span class="freeDelivery-bar">
                    <span class="label">Delivery Fee: </span>
                    <span class="selection">
                        <input type="radio" name="deliveryFee" id="free" value="true" />
                        <label for="free">Free</label>
                        <input type="radio" name="deliveryFee" id="charge" value="false" />
                        <label for="charge">Chargeable</label>
                    </span>
                </span>
                <span class="label">|</span>
                <span class="date-bar">
                    <form name="searchDate" id="searchDate">
                        <span class="startDate">
                            <span class="label">Start Date: </span>
                            <input type="date" name="startDate" required />
                        </span>
                        <span class="endDate">
                            <span class="label">End Date: </span>
                            <input type="date" name="endDate" required />
                        </span>
                        <button type="submit" name="searchDate" id="searchDate" class="btn">
                            <i class="fa fa-search" aria-hidden="true"></i>
                        </button>
                    </form>
                </span>
            </div>
            <section class="table">
                <table class="record-table">
                    <thead>
                        <tr>
                            <th>Discount ID</th>
                            <th>Promotion Picture</th>
                            <th>Delivery Fee</th>
                            <th>Discount Percentage (%)</th>
                            <th>Minimum Spend (RM)</th>
                            <th style="width: 200px;">Start Date</th>
                            <th style="width: 200px;">End Date</th>                        
                            <th>Number of Discount Product</th>
                        </tr>
                    </thead>
                    <tbody class="table-content"></tbody>
                </table>
            </section>
            <% } %>
            
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
