<%-- 
    Document   : order_edit_error
    Created on : May 2, 2024, 4:40:44 AM
    Author     : Chloe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Order Management</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_product_nav.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
    <jsp:include page="staff_header.jsp" />
        <h1>Order</h1>

        <section class="modal">
            <div class="modal-content">
                <h1>Error</h1>
                <p>Unable to find the order.</p>
                <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_order.jsp'">
                    Close
                </button>
            </div>
        </section>
    </section>
    <jsp:include page="staff_footer.jsp" />
</body>
</html>