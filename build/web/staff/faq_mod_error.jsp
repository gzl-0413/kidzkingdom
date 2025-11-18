<%-- 
    Document   : faq_mod_error
    Created on : 2 May 2024, 7:12:11 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>

<%String faqID = request.getParameter("id");%>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title><%=faqID%> cannot found</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />
        <section class="main-content">
            <h1>FAQ</h1>

            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p><%=faqID%> cannot be found!</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_faq.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
