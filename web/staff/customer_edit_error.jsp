<%-- 
    Document   : customer_edit_error
    Created on : 5 May 2024, 3:01:38 am
    Author     : USER
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Customer</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_product_nav.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />
        <section class="main-content">
            <h1>Customer</h1>
            
            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Unable to find the customer</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_customer.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
