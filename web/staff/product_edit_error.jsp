<%-- 
    Document   : error_handle
    Created on : 22 Mar 2024, 8:24:53 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isErrorPage="true" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Product</title>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_product_nav.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />
        <section class="main-content">
            <div id="nav">
                <nav>
                    <ul>
                        <li><a href="staff_product.jsp">Product</a></li>
                        <li><a href="staff_category.jsp">Category</a></li>
                    </ul> 
                </nav>
            </div>
            
            <h1>Product</h1>
            
            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>Unable to find the product</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_product.jsp'">
                        Close
                    </button>
                </div>
            </section>
        </section>
        <jsp:include page="staff_footer.jsp" />
    </body>
</html>
