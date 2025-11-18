<%-- 
    Document   : staff_header_error
    Created on : 8 May 2024, 1:32:41 am
    Author     : USER
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title></title>
        <script>
            function onPageLoad() {
                window.location.href = 'staff_login.jsp';
            }
        </script>
    </head>
    <body onload="onPageLoad()">
    </body>
</html>
