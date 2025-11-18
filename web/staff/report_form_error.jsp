<%-- 
    Document   : report_form_error
    Created on : 3 May 2024, 8:37:18 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page errorPage="true" %>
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
                    <p>Please select the report type that you want to generate</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_report.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>

        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
