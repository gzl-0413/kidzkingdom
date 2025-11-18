<%-- 
    Document   : his_not_found
    Created on : 28 Apr 2024, 8:40:23 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>My Review</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="customer_header.jsp" /> 

        <section class="main-content">
            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Unable to find the review</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'homepage.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>

        <jsp:include page="customer_footer.jsp" />
    </body>
</html>
