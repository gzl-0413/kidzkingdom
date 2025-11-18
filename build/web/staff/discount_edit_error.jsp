<%-- 
    Document   : discount_edit_error
    Created on : 2 May 2024, 6:34:51 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Discount</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />

        <section class="main-content">
            <h1>Discount</h1>

            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Unable to find the discount record</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_discount.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>

        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
