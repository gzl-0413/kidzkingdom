<%-- 
    Document   : staff_customer
    Created on : 27 Apr 2024, 2:37:06 am
    Author     : USER
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="controller.MaintainUserStaffControl" %>
<%@page import="domain.UserStaff" %>
<%@page import="da.UserStaffDA" %>
<%@page import="java.util.*" %>
<jsp:useBean id="userStaffControl" scope="page" class="controller.MaintainUserStaffControl"></jsp:useBean>
<jsp:useBean id="userStaffDA" scope="page" class="da.UserStaffDA"></jsp:useBean>
<%@page errorPage = "staff_header_error.jsp" %>
<%
    String staffId = "";
    Cookie[] cookiesid = request.getCookies();
    if (cookiesid != null) {
        for (Cookie cookie : cookiesid) {
            if (cookie.getName().equals("UserID")) {
                staffId = cookie.getValue();
                break;
            }
        }
    }
    UserStaffDA userControl = new UserStaffDA();
    UserStaff userD = userControl.getRecordBasedOnID(staffId);
%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Customer</title>
    <link href="../css/staff_product.css" rel="stylesheet" type="text/css" />
    <link href="../css/staff_customer.css" rel="stylesheet" type="text/css" />
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
    <script src="../js/staff_customer.js" type="text/javascript"></script>
    <link href="../css/record_table.css" rel="stylesheet" type="text/css"/>
    
    <!-- Include jQuery and DataTables CSS -->
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    <!-- Include DataTables JS -->
    <script src="https://cdn.datatables.net/2.0.5/js/dataTables.js"></script>
    <script>
            $(document).ready(function () {
                $('#record-table').DataTable();
                    $('#record-table tbody').on('click', 'tr', function () {
                        var custID = $(this).find('td:nth-child(2)').text();
                        window.location.href = 'customer_edit.jsp?id=' + custID;
                    });
                let table = new DataTable('#record-table');

                // Function to handle date input changes and filtering
                function handleDateInput() {
                    let minDateInput = document.getElementById('min');
                    let maxDateInput = document.getElementById('max');

                    if (minDateInput.value && maxDateInput.value) {
                        let startDate = new Date(minDateInput.value + 'T00:00:00');
                        let endDate = new Date(maxDateInput.value + 'T23:59:59');

                        if (endDate < startDate) {
                            alert('End date cannot be earlier than start date.');
                            minDateInput.value = '';
                            maxDateInput.value = '';

                            DataTable.ext.search.pop();
                            table.draw();
                            return;
                        }

                    }

                    // Custom filtering function which will search data in column one between two values
                    DataTable.ext.search.push(function (settings, data, dataIndex) {
                        let min = minDateInput.value ? new Date(minDateInput.value + 'T00:00:00') : null;
                        let max = maxDateInput.value ? new Date(maxDateInput.value + 'T23:59:59') : null;

                        let dataDateParts = data[9].split(' ')[0].split('-');
                        let dataDate = new Date(dataDateParts[0], dataDateParts[1] - 1, dataDateParts[2]);

                        if ((!min && !max) || (min && max && dataDate >= min && dataDate <= max) || (min && !max && dataDate >= min) || (!min && max && dataDate <= max)) {
                            console.log("true ");
                            return true;
                        } else {
                            console.log("false ");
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
                    document.getElementById('min').value = '';
                    document.getElementById('max').value = '';
                }
            });
        </script>
<% String alertMessage = (String) request.getAttribute("alertMessage"); 
 if (alertMessage != null && !alertMessage.isEmpty()) { %>
    <script type="text/javascript">
        alert('<%= alertMessage %>');
    </script>
<% } %>
</head>
<body>
<jsp:include page="staff_header.jsp" />
<section class="main-content">
    <h1>Customer</h1>
    <div class="search-bar">
        <% System.out.println("userD.getPosition()" + userD.getPosition());
        if (userD.getPosition().equals("Manager")) { %>
            <button type="button" name="btnAddNew" id='btnAddNew' class="searchBtn">
                <i class="fa fa-plus" aria-hidden="true"></i>
                Add
            </button> <br/>
        <% } %>
    
        <table border="0" cellspacing="5" cellpadding="5" style="font-size: 23px;"> 
            <tr>
                <td>Start date:</td>
                <td><input type="date" id="min" name="min" class="start-date" style="font-size: 23px;"></td>
                <td>End date:</td>
                <td><input type="date" id="max" name="max" class="end-date" style="font-size: 23px;"></td>
            </tr>
        </table>
        </div>
    <%  
        ArrayList<UserStaff> userList = userStaffDA.getUserList();
        if (userList.isEmpty()) {
    %>
    <br/> 
    <hr style="margin-top: 20px"/> 
    <b id="empty-list">No users found.</b> 
    <br/>
    <% } else {
    %>
    <table class="record-table" id="record-table">
        <thead style="text-align: center;">
            <tr>
                <th>Profile Picture</th>
                <th>User ID</th>
                <th>Username</th>
                <th>Address</th>
                <th>Contact Number</th>
                <th>Email</th>
                <th>Register Date</th>
            </tr>
        </thead>
        <tbody>
    <%  
        for (UserStaff user : userList) {
            if (user.getPosition().equals("Customer")) {
    %>
            <tr>
                <td><img src="<%= user.getPictureName() != null ? "../image/" + user.getPictureName() : "../image/defaultProfile.png" %>" alt="User Image" class="custProfileImage"></td>
                <td><%= user.getUserID() %></td>
                <td><%= user.getUsername() %></td>
                <td><%= user.getAddress() %>, <%= user.getCity() %>, <%= user.getState() %></td>
                <td>0<%= user.getContactNumber() %></td>
                <td>
                    <% 
                        String email = user.getEmail();
                        String[] emailParts = email.split("@");
                    %>
                    <span id="emailBeforeAt"><%= emailParts[0] %></span>@<br>
                    <span id="emailAfterAt"><%= emailParts[1] %></span>
                </td>
                <td><%= user.getRDate() %></td>
            </tr>
    <%  
        }
    }
    %>
        </tbody>
    </table>
    <% } %>
</section>

<jsp:include page="staff_footer.jsp" />
</body>
</html>
