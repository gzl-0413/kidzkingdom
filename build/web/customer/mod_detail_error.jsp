<%-- 
    Document   : error
    Created on : 28 Apr 2024, 7:48:02 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Rating Detail</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="customer_header.jsp" /> 

        <section class="main-content">
            <h1>Rating</h1>
            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Unable to find the review</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'customer_rating_his.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>

        <jsp:include page="customer_footer.jsp" />
    </body>
</html>
