<%-- 
    Document   : error_handle_page
    Created on : 16 Apr 2024, 8:22:01 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Product</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="customer_header.jsp" /> 

        <section class="main-content">
            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Unable to find the product</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'customer_product.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>

        <jsp:include page="customer_footer.jsp" />
    </body>
</html>
