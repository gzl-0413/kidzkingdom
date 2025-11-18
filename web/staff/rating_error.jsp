<%-- 
    Document   : rating_error
    Created on : 29 Apr 2024, 3:51:40 am
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Rating</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />
        <section class="main-content">
            <h1>Rating</h1>
            
            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Please Input the Search Method !!</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_rating.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
