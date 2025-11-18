<%-- 
    Document   : manager_add_staff
    Created on : 30 Apr 2024, 2:39:28 am
    Author     : USER
--%>

<%@ page import="controller.MaintainUserStaffControl" %>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="java.util.Iterator" %>

<%
    // Get error messages from request attribute
    List<String> errorMessages = (List<String>) request.getAttribute("errorMessages");
    // Initialize form values from session or request parameters
    String username = "";
    String address = "";
    String city = "";
    String state = "";
    String email = "";
    String contactNumber = "";
    String icNumber = "";

    // Check if there are any errors
    if (errorMessages != null && !errorMessages.isEmpty()) {
        // If errors exist, store form values from request parameters into session
        username = request.getParameter("username");
        address = request.getParameter("address");
        city = request.getParameter("city");
        state = request.getParameter("state");
        email = request.getParameter("email");
        contactNumber = request.getParameter("contNo");
        icNumber = request.getParameter("icNum");

        // Store form values into session
        session.setAttribute("username", username);
        session.setAttribute("address", address);
        session.setAttribute("city", city);
        session.setAttribute("state", state);
        session.setAttribute("email", email);
        session.setAttribute("contactNumber", contactNumber);
        session.setAttribute("icNumber", icNumber);
    } else {
        // If no errors, retrieve form values from session
        username = (String) session.getAttribute("username");
        address = (String) session.getAttribute("address");
        city = (String) session.getAttribute("city");
        state = (String) session.getAttribute("state");
        email = (String) session.getAttribute("email");
        contactNumber = (String) session.getAttribute("contactNumber");
        icNumber = (String) session.getAttribute("icNumber");
        session.invalidate();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add New Staff</title>
    <link rel="stylesheet" href="../css/add_prooduct.css"/>
    <link rel="stylesheet" href="../css/cust_staff_registerErrorMsg.css"/>
</head>
<script>
    function closeModal() {
        var modalOverlay = document.querySelector('.modal-overlay');
        modalOverlay.style.display = 'none';
    }
    
    function confirmCancel() {
        if (confirm("Are you sure to cancel add staff?")) {
            window.location.href = "manager_staff.jsp";
        } else {
            return false;
        }
    }
</script>
<style>
    .leftTD {
        padding-right: 20px;
        padding-left: 50px;
    }
</style>
<body>
    <jsp:include page="staff_header.jsp" />
    <section class="main-content">
        <h1>New Staff</h1>
        <div class="register_outer_container">
            <div class="container">
                <form action="maintainUserStaff" method="post" enctype="multipart/form-data">
                    <input type="hidden" name="action" value="verifyREGISTER">
                    <input type="hidden" name="position" value="managerAddstaff">
                    <input type="hidden" name="registerVerification" value="true">
                    <input type="hidden" name="userEmail" value="empty">
                    <table>
                        <tr>
                            <td class="leftTD"><label for="username">Username: </label><span class="important">*</span></td>
                            <td><input type="text" id="username" name="username" value="<%= (username != null) ? username : "" %>" required><br></td>
                        </tr>
                        <tr>
                            <td class="leftTD"><label for="address">Address: </label><span class="important">*</span></td>
                            <td><input type="text" id="address" name="address" value="<%= (address != null) ? address : "" %>" required><br></td>
                        </tr>
                        <tr>
                            <td class="leftTD"><label for="city">City: </label><span class="important">*</span></td>
                            <td><input type="text" id="city" name="city" value="<%= (city != null) ? city : "" %>" required><br></td>
                        </tr>
                        <tr>
                            <td class="leftTD"><label for="state">State: </label><span class="important">*</span></td>
                            <td><input type="text" id="state" name="state" value="<%= (state != null) ? state : "" %>" required><br></td>
                        </tr>
                        <tr>
                            <td class="leftTD"><label for="email">Email: </label><span class="important">*</span></td>
                            <td><input type="email" id="email" name="email" value="<%= (email != null) ? email : "" %>" required><br></td>
                        </tr>
                        <tr>
                            <td class="leftTD"><label for="contNo">Contact Number: </label><span class="important">*</span></td>
                            <td><input type="number" id="contNo" name="contNo" value="<%= (contactNumber != null) ? contactNumber : "" %>" required><br></td>
                        </tr>
                        <tr>
                            <td class="leftTD"><label for="icNum">IC Number: </label><span class="important">*</span></td>
                            <td><input type="number" id="icNum" name="icNum" value="<%= (icNumber != null) ? icNumber : "" %>" required><br></td>
                        </tr>
                        <tr>
                            <td class="leftTD"><label for="picture">Upload Picture: </label><span class="important">*</span></td>
                            <td><input type="file" id="picture" name="picture" accept="image/*"><br></td>
                        </tr>
                    </table>
                    <div class="btn">
                        <input type="submit" value="Add" class="addNew">
                        <input type="reset" value="Cancel" class="cancelAdd" onclick="confirmCancel()"/>
                    </div>
                </form>
            </div>
        </div>
    </section>
    <% if (errorMessages != null && !errorMessages.isEmpty()) { %>
        <div class="modal-overlay">
            <div class="modalErr">
                <div class="modal-header">
                    
                    <button class="close-button" onclick="closeModal()">x</button>
                    <h3>Error</h3>
                </div>
                <div class="error-container">
                    <% for (String errorMsg : errorMessages) { %>
                        <p><%= errorMsg %></p>
                    <% } %>
                </div>
            </div>
        </div>
    <% } %>

<jsp:include page="staff_footer.jsp" />
</body>
</html>