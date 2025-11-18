<%-- 
    Document   : staff_reply_rating
    Created on : 7 Apr 2024, 5:42:57 pm
    Author     : Wen Ling
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="domain.Product" %>
<%@page import="domain.Rating" %>
<%@page import="domain.UserStaff" %>
<%@page import="domain.PicRating" %>
<%@page import="domain.Pic" %>
<%@page import="controller.MaintainRatingControl" %>
<jsp:useBean id="categoryList" scope="page" class="controller.MaintainProductControl"></jsp:useBean>
<jsp:useBean id="rating" scope="page" class="controller.MaintainRatingControl"></jsp:useBean>
<jsp:useBean id="user" scope="page" class="controller.MaintainUserStaffControl"></jsp:useBean>
<%@page errorPage = "reply_error.jsp" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Rating</title>
        <link href="../css/staff_rating_reply.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="//cdnjs.cloudflare.com/ajax/libs/font-awesome/5.13.0/css/all.min.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
    </head>
    <body>
        <jsp:include page="staff_header.jsp"/>
        <section class="main-content">
            <%
                if (request.getParameter("id") != null) {
                    String id = request.getParameter("id");
                    Rating record = rating.getRecordBasedRatingID(id);
                    UserStaff mem = user.selectRecord(record.getUserID().getUserID());
                    Product prod = categoryList.getProductRecord(record.getProductID().getProductID());
                    PicRating[] picRating = rating.getPicRating(id);
                    String picName = "";
                    for (Pic pic : prod.getPicList()) {
                        if (pic.getMainImg()) {
                            picName = pic.getPicName();
                        }
                    }
            %>
            <h1>Rating</h1>
            <table class="reply">
                <tr>
                    <td class="firstRow">Rating ID</td>
                    <td class="secondRow">:</td>
                    <td style="width:300px;"><%=id%></td>
                    <td>Date and Time</td>
                    <td class="secondRow">:</td>
                    <td><%=record.getDateTimeformat()%></td>
                </tr>
                <tr>
                    <td>Username</td>
                    <td class="secondRow">:</td>
                    <td>
                        <img src="../image/<%= mem.getPictureName() != null ? mem.getPictureName() : "defaultProfile.png" %>" class="userImg" alt="user" width="50px" height="50px"/>
                    </td>
                    <td>Order ID</td>
                    <td class="secondRow">:</td>
                    <td  colspan="4"><%=record.getOrder().getOrderID()%></td>
                </tr>
                <tr>
                    <td colspan="2"></td>
                    <td  colspan="4">
                        <%=mem.getUserID()%> - <%=mem.getUsername()%>
                    </td>
                </tr>
                <tr>
                    <td>Star Rate</td>
                    <td class="secondRow">:</td>
                    <td colspan="4">
                        <%
                            int emptyStar = 5 - record.getRate();
                            for (int i = 0; i < record.getRate(); i++) {
                        %>
                        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" fill="currentColor" class="bi bi-star-fill" viewBox="0 0 16 16" style="color:yellow;">
                        <path d="M3.612 15.443c-.386.198-.824-.149-.746-.592l.83-4.73L.173 6.765c-.329-.314-.158-.888.283-.95l4.898-.696L7.538.792c.197-.39.73-.39.927 0l2.184 4.327 4.898.696c.441.062.612.636.282.95l-3.522 3.356.83 4.73c.078.443-.36.79-.746.592L8 13.187l-4.389 2.256z"/>
                        </svg>
                        <%}
                            for (int j = 0; j < emptyStar; j++) { %>
                        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" fill="currentColor" class="star" viewBox="0 0 16 16" style="color:yellow;">
                        <path d="M2.866 14.85c-.078.444.36.791.746.593l4.39-2.256 4.389 2.256c.386.198.824-.149.746-.592l-.83-4.73 3.522-3.356c.33-.314.16-.888-.282-.95l-4.898-.696L8.465.792a.513.513 0 0 0-.927 0L5.354 5.12l-4.898.696c-.441.062-.612.636-.283.95l3.523 3.356-.83 4.73zm4.905-2.767-3.686 1.894.694-3.957a.56.56 0 0 0-.163-.505L1.71 6.745l4.052-.576a.53.53 0 0 0 .393-.288L8 2.223l1.847 3.658a.53.53 0 0 0 .393.288l4.052.575-2.906 2.77a.56.56 0 0 0-.163.506l.694 3.957-3.686-1.894a.5.5 0 0 0-.461 0z"/>
                        </svg>
                        <%}%>
                    </td>
                </tr>
                <tr>
                    <td>Product Detail</td>
                    <td class="secondRow">:</td>
                    <td  colspan="4">
                        <img src="../image/<%= picName%>" class="prodImg" alt="" width="20%">
                    </td>
                </tr>
                <tr>
                    <td colspan="2"></td>
                    <td  colspan="4">
                        <%=prod.getProductID()%> - <%=prod.getProductName()%>
                    </td>
                </tr>
                <tr>
                    <td>Comment</td>
                    <td class="secondRow">:</td>
                    <td colspan="4"><%=record.getContent()%></td>
                </tr>
                <%if (record.getReply() != null && !record.getReply().equals("")) {%>
                <tr>
                    <td>Reply</td>
                    <td class="secondRow">:</td>
                    <td><%=record.getReply()%></td>
                </tr>
                <%}%>
                <%if (picRating.length > 0) {%>
                <tr>
                    <td>Rating Image(s)</td>
                    <td class="secondRow">:</td>
                    <td colspan="4">
                        <% // Assuming picRating is an array of integers representing image IDs or URLs
                            for (int i = 0; i < picRating.length; i++) {
                        %>
                        <img src="../image/<%= picRating[i].getPicName()%>" alt="Rating Image <%= i + 1%>" width="20%">
                        <% }%>
                    </td>
                </tr>
                <%}%>
                <tr>
                    <td colspan="6">
                        <div style="float:right;" class="btns">
                            <input type="hidden" name="reply" value=""/>
                            <button type="button" id="replyBtn" class="addNew">
                                <i class="fa-solid fa-pen-to-square"></i>
                                Reply
                            </button>
                            <%if (record.getReply() != null && !record.getReply().equals("")) {%>
                            <button type="button" id="del" class="cancelAdd">
                                <i class="fa-solid fa-trash-can"></i>
                                Delete
                            </button>
                            <%}%>
                            <button type="button" id="exit" class="addNew">
                                <i class="fa-solid fa-right-from-bracket"></i>
                                Exit
                            </button>
                        </div>
                    </td>
                </tr>
            </table>
            <section class="modalreply" id="modalReply">
                <form id="replyForm" method="post" action="MaintainRatingControl" class="replyForm">
                    <h1>Reply</h1>
                    <input type="button" value="&times;" name="closebtn" id="closebtn"/>
                    <table>
                        <tr>
                            <td>Comment</td>
                            <td>:</td>
                            <td><%=record.getContent()%></td>
                        </tr>
                        <tr>
                            <td>Reply</td>
                            <td>:</td>
                            <td><textarea name="reply" id="reply" rows="4" cols="50"><%= record.getReply() != null ? record.getReply() : ""%></textarea></td>
                        </tr>
                        <tr>
                            <td colspan="3">
                                <input type="hidden" name="ratingid" value="<%=id%>" id="id"/>
                                <input type="hidden" name="actions" value="updateReply" />
                                <input type="button" value="Cancel" class="cancelAdd" id="reset" style="float:right;">
                                <input type="submit" value="Confirm" class="addNew"style="float:right;"/>
                            </td>
                        </tr>
                    </table>
                </form>
            </section>
            <%} else {%>
            <h1>Rating</h1>
            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>No record for this record</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_rating.jsp'">
                        Close
                    </button>
                </div>
            </section>
            <%}%>
        </section>
        <jsp:include page="staff_footer.jsp"/>
    </body>
</html>

<script>
    $(document).ready(function () {

        // Click event for opening reply modal
        $("#replyBtn").click(function (event) {
            event.preventDefault();
            $('#modalReply').css("display", "block");
            $('body').css("background-color", "#999999");
            $('#modalReply').css("background-color", "white");
        });

        // Click event for deleting reply
        $("#del").click(function (event) {
            event.preventDefault();
            console.log("Delete is called");
            var id = $("#id").val();
            if (confirm('Are you sure to delete reply?')) {
                $.ajax({
                    url: '../customer/MaintainRatingControl',
                    type: 'POST',
                    data: {actions: "del", ratingid: id},
                    success: function (data) {
                        if (data.trim() === "success") {
                            alert("Reply deleted successfully!");
                            // Redirect to staff_rating_reply.jsp with the same parameter 'id'
                            window.location = 'staff_rating_reply.jsp?id=' + encodeURIComponent(id);
                        } else {
                            alert("Unable to delete rating: " + data);
                        }
                    },
                    error: function (xhr, status, error) {
                        console.error('Error:', error);
                        alert("Unable to delete rating: " + error);
                    }
                });
            } else {
                return false;
            }
        });



        // Submit event for replying
        $('.replyForm').submit(function (event) {
            event.preventDefault();
            console.log("Submit is called");
            var formData = $(this).serialize(); // Serialize the form data

            $.ajax({
                url: '../customer/MaintainRatingControl',
                type: 'POST',
                data: formData,
                success: function (data) {
                    if (data.trim() === "success") {
                        alert("Reply updated successfully!");
                        window.location = 'staff_rating_reply.jsp?id=<%=request.getParameter("id")%>';
                    } else {
                        alert("Unable to update rating: " + data);
                    }
                },
                error: function (xhr, status, error) {
                    console.error('Error:', error);
                    alert("Unable to update rating: " + error);
                }
            });
        });

        // Click event for cancelling reply
        $('#reset').click(function (event) {
            event.preventDefault();
            if (confirm('Are you sure to cancel reply?\nIf yes, the information filled in will not be stored.')) {
                window.location = 'staff_rating_reply.jsp?id=<%=request.getParameter("id")%>';
            }
        });

        // Click event for closing modal
        $('#closebtn').click(function (event) {
            event.preventDefault();
            window.location = 'staff_rating_reply.jsp?id=<%=request.getParameter("id")%>';
        });

        // Click event for exiting rating page
        $('#exit').click(function (event) {
            event.preventDefault();
            window.location = 'staff_rating.jsp';
        });
    });

</script>
