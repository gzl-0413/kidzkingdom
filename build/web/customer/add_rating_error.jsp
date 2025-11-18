<%-- 
    Document   : add_rating_error
    Created on : 29 Apr 2024, 3:15:11 am
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Add Rating</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="customer_header.jsp" /> 

        <section class="main-content">
            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Unable to add the review</p>
                    <%--jx pls put the page got review button--%>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'purchase_history.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>

        <jsp:include page="customer_footer.jsp" />
    </body>
</html>
