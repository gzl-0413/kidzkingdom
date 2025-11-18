<%-- 
    Document   : staff_edit
    Created on : 6 May 2024, 1:49:37 am
    Author     : USER
--%>

<%@page import="da.UserStaffDA"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="controller.MaintainUserStaffControl" %>
<%@page import="domain.UserStaff" %>
<%@page import="java.util.*" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<jsp:useBean id="customerList" scope="page" class="controller.MaintainUserStaffControl"></jsp:useBean>
<jsp:useBean id="custRecord" scope="page" class="domain.UserStaff"></jsp:useBean>
<%@page errorPage = "staff_edit_error.jsp" %>
<%
    String userId = "";
    Cookie[] cookies = request.getCookies();
    if (cookies != null) {
        for (Cookie cookie : cookies) {
            if (cookie.getName().equals("UserID")) {
                userId = cookie.getValue();
                break;
            }
        }
    }

    // Get error messages from request attribute
    List<String> errorMessages = (List<String>) request.getAttribute("errorMessages");
    // Initialize form values from session or request parameters
    String userID = "";
    String username = "";
    String address = "";
    String city = "";
    String state = "";
    String email = "";
    String contactNumber = "";
    String icNumber = "";
    System.out.println("errorMessages" + errorMessages);
    // Check if there are any errors
    if (errorMessages != null && !errorMessages.isEmpty()) {
        // If errors exist, store form values from request parameters into session
        userID = request.getParameter("userID");
        username = request.getParameter("custName");
        address = request.getParameter("custAddress");
        city = request.getParameter("custCity");
        state = request.getParameter("custState");
        email = request.getParameter("custEmail");
        contactNumber = request.getParameter("custContact");
        icNumber = request.getParameter("custIC");

        // Store form values into session
        session.setAttribute("userID", userID);
        session.setAttribute("username", username);
        session.setAttribute("address", address);
        session.setAttribute("city", city);
        session.setAttribute("state", state);
        session.setAttribute("email", email);
        session.setAttribute("contactNumber", contactNumber);
        session.setAttribute("icNumber", icNumber);
    } else {
        // If no errors, retrieve form values from session
        userID = (String) session.getAttribute("userID");
        username = (String) session.getAttribute("username");
        address = (String) session.getAttribute("address");
        city = (String) session.getAttribute("city");
        state = (String) session.getAttribute("state");
        email = (String) session.getAttribute("email");
        contactNumber = (String) session.getAttribute("contactNumber");
        icNumber = (String) session.getAttribute("icNumber");

        session.removeAttribute("userID");
        session.removeAttribute("username");
        session.removeAttribute("address");
        session.removeAttribute("city");
        session.removeAttribute("state");
        session.removeAttribute("email");
        session.removeAttribute("contactNumber");
        session.removeAttribute("icNumber");
    }
%>
<% String alertMessage = (String) request.getAttribute("alertMessage");
    System.out.println("alertMessage" + alertMessage);

    if (alertMessage != null && !alertMessage.isEmpty()) {%>
<script type="text/javascript">
        alert('<%= alertMessage%>');
</script>
<% } %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Customer</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
        <script src="../js/customer_profile.js"></script>
        <script src="../js/staff_cust_management.js"></script>
        <link rel="stylesheet" href="../css/cust_staff_registerErrorMsg.css"/>
        <style>
            h1 {
                text-align: center;
                font-family: Verdana, sans-serif;
                font-size: 60px;
                font-variant: small-caps;
                margin: 0;
                padding: 0;
            }
            .staff-form .important{
                display: none;
            }
            .staff-form table td input{
                border: none;
                background-color: white;
            }
        </style>
        <script>
            $(document).ready(function () {
                $('#modifyBtn').click(function () {
                    $('#statusField').css("display", "none");
                    $('#modifyField').css("display", "block");
                    $('.important').css("display", "inline-block");
                    var input = $('.staff-form input');
                    console.log(input);
                    for (var i = 0; i < input.length; i++) {
                        if (i !== 3) {
                            $(input[i]).attr("disabled", false);
                            $(input[i]).css({
                                "background-color": "rgb(242, 242, 242)",
                                "border": "1px solid grey"
                            });
                        }
                    }

                    $('.staff-form select').attr("disabled", false);
                    $('.staff-form textarea').attr("disabled", false);
                    $('.staff-form textarea').css({
                        "background-color": "rgb(242, 242, 242)",
                        "border": "1px solid grey"
                    });
                });
            });
        </script>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />

        <%
            UserStaffDA userControl = new UserStaffDA();
            UserStaff user = userControl.getRecordBasedOnID(userId);
            String position = user.getPosition();
            if (position.equals("Staff")) {
                response.sendRedirect("customer_edit_error.jsp");
            }
            String custID = request.getParameter("id");
            custRecord = customerList.selectRecord(custID);
            Long userICNumber = custRecord.getIcNumber();
            String icString = String.valueOf(userICNumber);
            if (icString.length() < 12) {
                StringBuilder paddedIC = new StringBuilder();
                Formatter formatter = new Formatter(paddedIC);
                formatter.format("%012d", userICNumber);
                icString = paddedIC.toString();
            }
        %>

        <script>setTitle('<%= custRecord.getUserID()%>');</script>
        <section class="main-content">
            <h1>Staff</h1>
            <form class="staff-form" name="cust-form" id="cust-form" method="post" enctype="multipart/form-data" action="maintainUserStaff">
                <input type="hidden" name="action" value="managerModifyStaff" >
                <input type="hidden" name="custOriEmail" value="<%= custRecord.getEmail()%>"/>
                <input type="hidden" name="userPic" id="userPicInput" value="<%= custRecord.getPictureName()%>">
                <table>
                    <tr>
                        <td colspan="2">
                            <ul class="errMsg" id="errMsg"></ul>
                        </td>
                    </tr>
                    <tr>
                        <td>Staff ID: <span class="important">*</span></td>
                        <td>
                            <input type="text" name="userID" value="<%= custRecord.getUserID()%>" disabled="disabled" readonly="readonly" />
                        </td>
                    </tr>
                    <tr>
                        <td>Username: <span class="important">*</span></td>
                        <td>
                            <input type="text" name="custName" value="<%= custRecord.getUsername()%>" disabled="disabled" required />
                        </td>
                    </tr>
                    <tr>
                        <td>Address : <span class="important">*</span></td>
                        <td>
                            <input type="text" name="custAddress" value="<%= custRecord.getAddress()%>" readonly="readonly" disabled="disabled" />
                        </td>
                    </tr>
                    </tr>
                    <tr>
                        <td>City: <span class="important">*</span></td>
                        <td>
                            <input type="text" name="custCity" value="<%= custRecord.getCity()%>" disabled="disabled" required />
                        </td>
                    </tr>
                    </tr>
                    <tr>
                        <td>State: <span class="important">*</span></td>
                        <td>
                            <input type="text" name="custState" value="<%= custRecord.getState()%>" disabled="disabled" required />
                        </td>
                    </tr>
                    </tr>
                    <tr>
                        <td>Contact Number: <span class="important">*</span></td>
                        <td>
                            <input type="number" name="custContact" value="0<%= custRecord.getContactNumber()%>" disabled="disabled" required />
                        </td>
                    </tr>
                    </tr>
                    <tr>
                        <td>Email: </td>
                        <td>
                            <input type="text" name="custEmail" value="<%= custRecord.getEmail()%>" disabled="disabled" required />
                        </td>
                    </tr>
                    </tr>
                    <tr>
                        <td>Profile Picture: </td>
                        <td>
                            <label for="profileImageInput" class="profile-picture">
                                <img src="<%= custRecord.getPictureName() != null ? "../image/" + custRecord.getPictureName() : "../image/defaultProfile.png"%>" alt="Profile Picture" style="width: 200px; height: 200px;">
                                <input type="file" name="profileImage" id="profileImageInput" value="<%= custRecord.getPictureName()%>" accept="image/*" style="display: none;" onchange="displaySelectedImage(event)" disabled="disabled" />
                            </label>
                        </td>
                    </tr>
                    </tr>
                    <tr>
                        <td>IC Number: <span class="important">*</span></td>
                        <td>
                            <input type="number" name="custIC" value="<%= icString%>" disabled="disabled" required />
                        </td>
                    </tr>
                </table>


                <div class="btn" id="statusField">
                    <button type="button" name="modify" id="modifyBtn" class="addNew">
                        <i class="fa-solid fa-pen-to-square"></i>
                        Modify Customer
                    </button>
                    <button type="button" name="delete" id="delete" class="cancelAdd" onclick="deleteCustomer('<%= custRecord.getUserID()%>')">
                        <i class="fa-solid fa-trash-can"></i>
                        Delete Customer
                    </button>
                    <button type="button" name="exit" id="exit" class="addNew" onclick="window.location.href = 'staff_customer.jsp';">
                        <i class="fa-solid fa-right-from-bracket"></i>
                        Exit
                    </button> 
                </div>

                <div class="btn" id="modifyField">
                    <input type="hidden" name="action" value="updateProd" />
                    <input type="hidden" name="userID" value="<%= custRecord.getUserID()%>" />
                    <button type="submit" name="modifyProd" id="modifyProd"  class="addNew">                        
                        Confirm
                    </button>
                    <button type="reset" name="cancelModifyProd" id="cancelModifyProd" class="cancelAdd">
                        Cancel
                    </button>
                </div>
            </form>

            <jsp:include page="staff_footer.jsp" />
        </section>
        <% if (errorMessages != null && !errorMessages.isEmpty()) { %>
        <div class="modal-overlay">
            <div class="modal">
                <div class="modal-header">

                    <button class="close-button" onclick="closeModal()">x</button>
                    <h3>Edit Error</h3>
                </div>
                <div class="error-container">
                    <% for (String errorMsg : errorMessages) {%>
                    <p><%= errorMsg%></p>
                    <% } %>
                </div>
            </div>
        </div>
        <% }%>
    </body>
</html>

