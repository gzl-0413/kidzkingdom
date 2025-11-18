<%-- 
    Document   : report_error
    Created on : 3 May 2024, 9:59:43 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Report</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />

        <section class="main-content">
            <h1>Report</h1>

            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Sorry, Unable to generate report. Please try again</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_report.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>

        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
