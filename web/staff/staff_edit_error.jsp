<%-- 
    Document   : staff_edit_error
    Created on : 6 May 2024, 1:49:49 am
    Author     : USER
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Staff</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_product_nav.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />
        <section class="main-content">
            <h1>Staff</h1>
            
            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Unable to find the staff</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'manager_staff.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
