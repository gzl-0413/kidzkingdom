<%-- 
    Document   : customer_rating_detail
    Created on : 19 Apr 2024, 9:11:11 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="domain.Product" %>
<%@page import="domain.Rating" %>
<%@page import="domain.Pic" %>
<%@page import="domain.PicRating" %>
<jsp:useBean id="categoryList" scope="page" class="controller.MaintainProductControl"></jsp:useBean>
<jsp:useBean id="rating" scope="page" class="controller.MaintainRatingControl"></jsp:useBean>
<%@page errorPage = "mod_detail_error.jsp" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Rating Detail</title>
        <link href="../css/customer_rating.css" rel="stylesheet" type="text/css"/>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="customer_header.jsp"/>
        <section class="main-content">
            <h1>Rating</h1>
            <table class="rating">
                <%
                    String id = request.getParameter("id");
                    String pid = request.getParameter("pid");
                    Rating retrieve = rating.getRecordBasedRatingID(id);
                    Product prod = categoryList.getProductRecord(pid);

                    if (id != null && !prod.getProductID().equals("")) {
                        String picName = "";
                        for (Pic pic : prod.getPicList()) {
                            if (pic.getMainImg()) {
                                picName = pic.getPicName();
                            }
                        }
                %>
                <tr>
                    <th colspan="2" rowspan="6"><img src="../image/<%= picName%>" class="prodImg" alt="" height="313px" width="259px"></td>
                    <th colspan="3"><%=prod.getProductName()%></td>
                </tr>
                <tr>
                    <%--jx here--%>
                    <td style="width:268px;">Star Rate</td>
                    <td>:</td>
                    <td>
                        <%
                            int emptyStar = 5 - retrieve.getRate();
                            for (int j = 0; j < retrieve.getRate(); j++) { %>
                        <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" fill="currentColor" class="star" viewBox="0 0 16 16">
                        <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                        </svg>
                        <%}
                            for (int j = 0; j < emptyStar; j++) { %>
                        <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" fill="currentColor" class="star" viewBox="0 0 16 16">
                        <path d="M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z"/>
                        </svg>
                        <%}%>
                    </td>
                </tr>
                <tr>
                    <td>Comment</td>
                    <td>:</td>
                    <td>
                        <%=retrieve.getContent()%>
                    </td>
                </tr>
                <%if (retrieve.getReply() != null) {%>
                <tr>
                    <td>Reply</td>
                    <td>:</td>
                    <td><%=retrieve.getReply()%></td>
                </tr>
                <%}%>
                <tr>
                    <td>Date and Time</td>
                    <td>:</td>
                    <td>
                        <%=retrieve.getDateTimeformat()%>
                    </td>
                </tr>
                <%
                    PicRating[] picRating = rating.getPicRating(id);
                    if (picRating != null) {
                %>
                <tr>
                    <td>
                        Rating Image(s)
                    </td>
                    <td>:</td>
                    <td>
                        <% // Assuming picRating is an array of integers representing image IDs or URLs
                            for (int i = 0; i < picRating.length; i++) {
                        %>

                        <img src="../image/<%= picRating[i].getPicName()%>" alt="Rating Image <%= i + 1%>" width="20%">
                        <% } // End of for loop %>
                    </td>
                </tr>
                <tr>
                    <td colspan="5">
                        <input type="button" value="Go Back" onclick="window.location.href = 'customer_rating_his.jsp'" class="go_back">
                    </td>
                </tr>
                <%}} else {%>
                <section class="modal">
                    <div class="modal-content">
                        <h1>Error</h1>
                        <p>Unable to add the review</p>
                        <%--jx pls put the page got review button--%>
                        <button type="button" name="close" class="close-btn" onclick="window.location.href = 'customer_rating_his.jsp'">
                            Close
                        </button>
                    </div>
                </section>
                <%}%>
            </table>
        </section>
        <jsp:include page="customer_footer.jsp"/>
    </body>
</html>
