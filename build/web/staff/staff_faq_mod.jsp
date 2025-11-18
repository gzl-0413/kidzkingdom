<%-- 
    Document   : staff_mod_faq
    Created on : 5 Apr 2024, 12:58:49 am
    Author     : Wen Ling
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="domain.FAQ" %>
<%@page errorPage = "faq_mod_error.jsp" %>
<jsp:useBean id="faq" scope="page" class="controller.MaintainFAQControl"></jsp:useBean>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Modify staff</title>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_add_mod_faq.css" rel="stylesheet" type="text/css"/>
        <link href="../css/error_page.css" rel="stylesheet" type="text/css"/>
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
    </head>
    <body>
        <jsp:include page="staff_header.jsp"/>
        <section class="main-content">
            <% String id = request.getParameter("id");
                FAQ original = null;
                if (id != null) {
                    original = faq.getDetail(id);
                    String style = "padding-bottom: 10px;";
            %>
            <h1>FAQ</h1>
            <table class="add_faq">
                <form action="" method="post" class="update">
                    <tr>
                        <td style="<%=style%>" class="fistRow">FAQ ID</td>
                        <td style="<%=style%>" class="secondRow">:</td>
                        <td style="<%=style%>"><%=original.getFAQID()%></td>
                    </tr>
                    <tr>
                        <td class="fistRow">Question</td>
                        <td class="secondRow">:</td>
                        <td>
                            <textarea id="ques" class="mod" required rows="8" cols="60" name="ques" disabled="disabled"><%=original.getQuestion()%></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td class="fistRow">Answer</td>
                        <td class="secondRow">:</td>
                        <td><textarea id="ans" class="mod" required rows="8" cols="60" name="ans" disabled="disabled"><%=original.getAnswer()%></textarea></td>
                    </tr>
                    <input type="hidden" name="id" value="<%=id%>" />
                    <input type="hidden" name="action" value="update" />
                    <tr>
                        <td colspan="3" class="btn">
                            <div id="statusField">
                                <button id="exit" class="addNew">
                                    <i class="fa-solid fa-right-from-bracket"></i>
                                    Exit
                                </button>
                                <button id="delFAQ" class="cancelAdd">
                                    <i class="fa-solid fa-trash-can"></i>
                                    Delete
                                </button>
                                <button id="modifyBtn" class="addNew">
                                    <i class="fa-solid fa-pen-to-square"></i>
                                    Update
                                </button>
                            </div>
                            <div id="modifyField">
                                <input type="button" value="Cancel" id="cancelMod" class="cancelAdd">
                                <input type="submit" value="Confirm" name="submit" id="submit-mod"  class="addNew" />
                            </div>
                        </td>
                    </tr>
                </form>
            </table>
            <%} else {%>
            <h1>FAQ</h1>

            <section class="modal">
                <div class="modal-content">
                    <h1>Error</h1>
                    <p>The FAQ cannot found !</p>
                    <button type="button" name="close" class="close-btn" onclick="window.location.href = 'staff_faq.jsp'">
                        Close
                    </button>
                </div>
            </section>
            <%}%>
        </section>

        <jsp:include page="staff_footer.jsp"/>
        <script>
            $(document).ready(function () {
                $('#statusField').css("display", "block");
                $('#modifyField').css("display", "none");

                // Exit Function
                $('#exit').click(function () {
                    event.preventDefault(); // Prevent form submission
                    window.location = 'staff_faq.jsp';
                });

                // Delete FAQ Function
                $('#delFAQ').click(function () {
                    event.preventDefault(); // Prevent form submission
                    var confirmDel = confirm("Are you sure you want to delete this FAQ?");
                    if (confirmDel) {
                        $.ajax({
                            url: 'MaintainFAQControl',
                            type: 'GET',
                            data: {id: '<%=id%>'},
                            success: function (response) {
                                alert('FAQ deleted successfully!');
                                window.location = 'staff_faq.jsp';
                            },
                            error: function (xhr, status, error) {
                                alert('An error occurred while deleting FAQ: ' + error);
                            }
                        });
                    } else {
                        return false; // Prevents further action if cancel is clicked
                    }
                });

                // Cancel Modification Function
                $('#cancelMod').click(function () {
                    event.preventDefault(); // Prevent form submission
                    if (confirm('Are you sure you want to quit from modifying FAQ?\nIf yes, the information filled in will not be stored.')) {
                        $('#statusField').show(); // Show status buttons
                        $('#modifyField').hide(); // Hide modification buttons
                        window.location = 'staff_faq_mod.jsp?id=<%=id%>';
                    }
                });

                // Modify FAQ Function
                $('#modifyBtn').click(function () {
                    event.preventDefault(); // Prevent default behavior of the button
                    $('#statusField').hide(); // Hide status buttons
                    $('#modifyField').show(); // Show modification buttons
                    $('#ques').prop("disabled", false); // Enable modification fields
                    $('#ans').prop("disabled", false);
                    $('.mod').css('border-color', 'black');
                    $('.mod').css('background-color', '#f2f2f2');
                });
                // Update FAQ Function
                $('.update').submit(function (event) {
                    event.preventDefault(); // Prevent form submission
                    var confirmUpdate = confirm("Are you sure you want to update this FAQ?");
                    if (confirmUpdate) {
                        var formData = $(this).closest("form").serialize(); // Serialize form data
                        $.ajax({
                            url: 'MaintainFAQControl',
                            type: 'POST',
                            data: formData,
                            success: function (response) {
                                alert('FAQ updated successfully!');
                                window.location.reload(); // Reload page
                            },
                            error: function (xhr, status, error) {
                                alert('An error occurred while updating FAQ: ' + error);
                            }
                        });
                    }
                });
            });
        </script>

    </body>
</html>