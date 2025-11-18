<%-- 
    Document   : staff_faq
    Created on : 20 Mar 2024, 3:58:00 pm
    Author     : Wen Ling
--%>
<%@ page import="domain.FAQ" %>

<jsp:useBean id="faq" scope="page" class="controller.MaintainFAQControl"></jsp:useBean>
<%
    String keyword = request.getParameter("search");
    FAQ[] test = faq.allFAQ();
    FAQ[] searchResult = null;
    boolean empty = true;
    if (keyword != null && !keyword.isEmpty()) {
        searchResult = faq.getFAQ(keyword);
        empty = false;
    }
%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>FAQ</title>
        <link href="../css/record_table.css" rel="stylesheet" type="text/css"/>
        <link rel="stylesheet" href="../css/staff_faq_rating.css"/>
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
    </head>
    <body>
        <jsp:include page="staff_header.jsp"/>
        <section class="main-content">
            <h1>FAQ</h1>
            <form method="get" action="">
                <div id="search-ID">
                    <input type="text" name="search" id="prodID" placeholder="Search Keyword"
                           value="<%= keyword != null ? keyword : ""%>"/>
                    <button type="submit" name="searchID" id="searchID" class="btn">
                        <i class="fa fa-search" aria-hidden="true"></i>
                    </button>
                    <a href="staff_faq_add.jsp" class="add" style="float:right;"> <i class="fa fa-plus" aria-hidden="true"></i>Add</a>
                </div>

                <section class='table'>
                    <table class='record-table' id="faq">
                        <thead>
                            <tr>
                                <th class="c">FAQ ID</th>
                                <th class="question">Question</th>
                                <th class="answer" style="width:700px;">Answer</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                int count = 0;
                                if (searchResult != null) {
                                    if (searchResult.length > 0 && searchResult != null) {
                                        for (int i = 0; i < searchResult.length; i++) {
                                            count++;
                            %>
                            <tr class="record">
                                <th class="c"><%=searchResult[i].getFAQID()%></th>
                                <td class="question"><%= searchResult[i].getQuestion()%></td>
                                <td class="answer"><%= searchResult[i].getAnswer()%></td>
                                <td class="action" style="display:none;"><%= searchResult[i].getFAQID()%></td>
                            </tr>
                            <%}} else{%>
                        <script>
                            alert("The record is not found!");
                            window.location.href = "staff_faq.jsp"; // Redirect to staff_rating.jsp
                        </script>
                        <%}
                        } else if (empty == true &&request.getParameter("search") == null) {
                            for (int i = 0; i < test.length; i++) {
                                count++;
                        %>
                        <tr class="record">
                            <th class="c"><%=test[i].getFAQID()%></th>
                            <td class="question"><%= test[i].getQuestion()%></td>
                            <td class="answer"><%= test[i].getAnswer()%></td>
                            <td class="action" style="display:none;"><%= test[i].getFAQID()%></td>
                        </tr>
                        <%}}else{%>
                        <script>
                            alert("Please enter the keyword !!");
                            window.location.href = "staff_faq.jsp"; // Redirect to staff_rating.jsp
                        </script>
                        <%}%>
                        </tbody>
                    </table>
                </section>
            </form>
        </section>
        <jsp:include page="staff_footer.jsp"/>
    </body>
</html>
<script>
    $(document).ready(function () {
        $(".record").click(function () {
            var id = $(this).find(".action").text(); // Get the ID from the hidden column of the clicked row
            window.location = 'staff_faq_mod.jsp?id=' + id;
        });
    });
</script>
