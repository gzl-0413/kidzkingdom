<%-- 
    Document   : faq
    Created on : 20 Mar 2024, 10:31:40 am
    Author     : Wen Ling
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="domain.FAQ" %>
<jsp:useBean id="faq" scope="page" class="controller.MaintainFAQControl"></jsp:useBean>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>FAQ</title>
        <link rel="stylesheet" href="../css/customer_faq.css"/>
        <script type="text/javascript" src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    </head>
    <body>
        <jsp:include page="customer_header.jsp"/>
        <section class="main-content">
            <div class="faq">
                <%
                    FAQ[] test = new FAQ[faq.totalCountFAQ()];
                    test = faq.allFAQ();
                %>
                <img src="../image/FAQ.png" alt="FAQ" class="faqImg" width="1175px" height="279px"/>
                <table class="faq_table">
                    <% for (int i = 0; i < faq.totalCountFAQ(); i++) {%>
                    <tr class="faq1">
                        <th class="count"><%=i + 1%></th>
                        <th class="question" href="javascript:void(0);"><%= test[i].getQuestion()%>
                            <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-caret-down-fill" viewBox="0 0 16 16" style="float:right;">
                            <path d="M7.247 11.14 2.451 5.658C1.885 5.013 2.345 4 3.204 4h9.592a1 1 0 0 1 .753 1.659l-4.796 5.48a1 1 0 0 1-1.506 0z"/>
                            </svg>
                        </th>
                    </tr>
                    <tr class="faq2">
                        <td></td>
                        <td class="anwser"><%= test[i].getAnswer()%></td>
                    </tr>
                    <%}%>
                </table>
            </div>
        </section>
        <jsp:include page="customer_footer.jsp"/>
    </body>
</html>

<script type="text/javascript">
    $(document).ready(function () {
        $("tr.faq2").hide(); // Hide all answer rows initially

        $("tr.faq1").click(function (e) {
            var answerRow = $(this).next("tr.faq2"); // Get the corresponding answer row

            // Slide up other answer rows and slide down the clicked one
            answerRow.slideToggle(); // Toggles visibility of answer row

            e.stopPropagation(); // Prevent default link behavior
        });
    });

</script>
