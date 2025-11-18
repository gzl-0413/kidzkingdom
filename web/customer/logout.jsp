<%-- 
    Document   : logout
    Created on : 25 Apr 2024, 10:57:00 am
    Author     : USER
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<jsp:useBean id="maintainUserStaffControl" scope="page" class="controller.MaintainUserStaffControl" />
<% 
    maintainUserStaffControl.logout(request, response);
    response.sendRedirect("customer_login.jsp");
%>
