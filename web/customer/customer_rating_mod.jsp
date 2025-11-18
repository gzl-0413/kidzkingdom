<%-- 
    Document   : customer
    Created on : 7 Apr 2024, 6:18:59 pm
    Author     : Wen Ling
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
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/4.7.0/css/font-awesome.min.css">
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <script src="../js/customer_rating_add.js" type="text/javascript"></script>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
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
                    if (retrieve != null && !prod.getProductID().equals("")) {
                        String picName = "";
                        for (Pic pic : prod.getPicList()) {
                            if (pic.getMainImg()) {
                                picName = pic.getPicName();
                            }
                        }
                %>
                <form action="" method="post" class="mod_rating">
                    <tr>
                        <th colspan="2"  rowspan="8"><img src="../image/<%= picName%>" class="prodImg" alt=""></td>
                        <th colspan="3"><%=prod.getProductName()%></td>
                    </tr>
                    <tr>
                        <%--jx here--%>
                        <td>Star Rate</td>
                        <td>:</td>
                        <td>
                            <div class="starRating">
                                <% int ratingValue = retrieve.getRate(); %>
                                <% for (int i = 5; i >= 1; i--) {%>
                                <input type="radio" name="rating" id="star<%= i%>" value="<%= i%>" <% if (i == ratingValue) { %> checked <% }%> />
                                <label for="star<%= i%>"><span class="fa fa-star"></span></label>
                                    <% }%>
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>Comment</td>
                        <td>:</td>
                        <td>
                            <textarea id="comment" class="comment" name="comment" rows="4" cols="50"><%=retrieve.getContent()%></textarea>
                        </td>
                    </tr>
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
                        <td style="width: 500px;">
                            <div id="ratingImages">
                                <% // Display existing rating images
                                    for (int i = 0; i < picRating.length; i++) {
                                %>
                                <div class="cancelImg">
                                    <a href="customer_rating_mod.jsp?prid=<%=picRating[i].getPicRID()%>&id=<%=id%>&pid=<%=pid%>" class="cancelImgBtn">
                                        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" fill="currentColor" class="celImgBtn" viewBox="0 0 16 16">
                                        <path d="M2 0a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2V2a2 2 0 0 0-2-2zm3.354 4.646L8 7.293l2.646-2.647a.5.5 0 0 1 .708.708L8.707 8l2.647 2.646a.5.5 0 0 1-.708.708L8 8.707l-2.646 2.647a.5.5 0 0 1-.708-.708L7.293 8 4.646 5.354a.5.5 0 1 1 .708-.708"/>
                                        </svg>
                                    </a>
                                    <img src="../image/<%= picRating[i].getPicName()%>" alt="Rating Image <%= i + 1%>" width="20%">
                                </div>
                                <%}

                                    int total = 3; // Total allowed rating images
                                    int addNew = total - picRating.length; // Calculate how many new images can be added
                                    if (addNew != 0) {
                                %>
                                <input type="file" id="images" name="images" multiple accept="image/jpeg, image/png, image/jpg" onchange="handleFileSelect(this)">
                                <div class="image-display">

                                </div>
                                <% }
                                %>
                            </div>
                            <input type="file" id="images" name="images" multiple accept="image/jpeg, image/png, image/jpg" style="display: none;" onchange="handleFileSelect(this)">
                        </td>
                    </tr>
                    <%} else {%>
                    <tr>
                        <td>
                            Rating image
                        </td>
                        <td>:</td>
                        <td>
                            <!-- Input field to upload new images -->
                            <input type="file" id="images" name="images" multiple accept="image/jpeg, image/png, image/jpg" onchange="handleFileSelect(this)">
                            <div class="image-display">
                                <!-- Placeholder for displaying uploaded images -->
                            </div>
                        </td>
                    </tr>
                    <%}%>
                    <tr>
                        <td colspan="2">
                            <input type="hidden" name="ratingid" value="<%=id%>" />
                            <input type="hidden" name="actions" value="update" />
                        </td>
                        <td>
                            <input type="button" value="Cancel" onclick="window.location.href = 'customer_rating_his.jsp'" class="go_back">
                            <input type="submit" value="Update" class="submit" class="update" style="float:right;"/>
                        </td>
                    </tr>
                </form>
                <%} else {%>
                <section class="modal">
                    <div class="modal-content">
                        <h1>Error</h1>
                        <p>Unable to modify the review</p>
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

<script>
    $(document).ready(function () {
        // Handle click event on delete button
        $('.cancelImgBtn').click(function () {
            // Display confirmation dialog
            var confirmDel = confirm("Are you sure you want to delete this Image?");

            // Check user's response
            if (confirmDel) {
                $.ajax({
    <%
        String prid = request.getParameter("prid");

        rating.delPicRecord(prid);
    %>
                    success: function (response) {
                        // Handle success response
                        alert('Images deleted successfully!');
                        // Optionally, reload the page or update the review list
                        window.location = "customer_rating_mod.jsp?id=<%=id%>&pid=<%=pid%>";
                    },
                    error: function (xhr, status, error) {
                        // Handle error response
                        alert('An error occurred while deleting review: ' + error);
                    }
                });
            } else {
                return false;
            }
        });
        $('.go_back').click(function () {
            if (confirm('Are you sure to quit from this page?\nIf yes, the information fill in will not be store')) {
                window.location = 'customer_rating_his.jsp';
            }
        });
    });

</script>
