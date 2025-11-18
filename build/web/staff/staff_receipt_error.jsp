<%-- 
    Document   : staff_receipt_error
    Created on : May 9, 2024, 4:05:08 AM
    Author     : Chloe
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Transaction Receipt</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />
        <section class="main-content">
            <h1>Receipt</h1>

            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Unable to find the receipt</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_payment.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
