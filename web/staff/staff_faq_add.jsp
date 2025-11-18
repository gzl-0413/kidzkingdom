<%-- 
    Document   : staff_add_faq
    Created on : 5 Apr 2024, 12:08:14 am
    Author     : Wen Ling
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>New FAQ</title>
        <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
        <link href="../css/staff_add_mod_faq.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <jsp:include page="staff_header.jsp"/>
        <section class="main-content">
            <form action="MaintainFAQControl" method="post" id="add-discount" >
                <h1>Add New FAQ</h1>
                <table class="add_faq staff-form">
                    <tr>
                        <th class="firstRow">Question</th>
                        <th class="secondRow">:</th>
                        <td>
                            <textarea id="ques" required rows="10" cols="80" name="question"></textarea>
                        </td>
                    </tr>
                    <tr>
                        <th class="firstRow">Answer</th>
                        <th class="secondRow">:</th>
                        <td>
                            <textarea id="ans" required rows="10" cols="80" name="answer"></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="3" class="btn">
                            <input type="hidden" name="action" value="add" />
                            <input type="button" value="Cancel" onclick="cancelAdd();" id="cancelModifyProd" class="cancelAdd">
                            <input type="submit" value="Add" name="submit" id="modifyProd"  class="addNew" />
                        </td>
                    </tr>
                </table>
            </form>
        </section>
        <jsp:include page="staff_footer.jsp"/>

        <script>
            function cancelAdd() {
                if (confirm('Are you sure you want to quit from adding New FAQ?\nIf yes, the information filled in will not be stored.')) {
                    window.location = 'staff_faq.jsp';
                }
            }

            $(document).ready(function () {
                // Form submission handling
                $('#add-discount').submit(function (event) {
                    event.preventDefault(); // Prevent default form submission

                    // Display confirmation dialog
                    var confirmAdd = confirm("Are you sure you want to add this FAQ?");
                    if (!confirmAdd)
                        return; // If user cancels, do nothing

                    // Serialize form data
                    var formData = $(this).serialize();

                    // AJAX submission
                    $.ajax({
                        url: $(this).attr('action'),
                        type: 'POST',
                        data: formData,
                        success: function (response) {
                            // Handle success response
                            alert('FAQ added successfully!');
                            var confirmCon = confirm("Do you want to continually add this FAQ?"); // This line opens a confirmation dialog with the specified message and stores the user's response (true if they clicked OK, false if they clicked Cancel) in the variable confirmCon.

                            if (confirmCon) { 
                                window.location = 'staff_faq_add.jsp'; 
                            } else if (!confirmCon) { 
                                window.location = 'staff_faq.jsp'; 
                            }
                        },
                        error: function (xhr, status, error) {
                            // Handle error response
                            alert('An error occurred while adding FAQ: ' + error);
                        }
                    });
                });
            });
        </script>
    </body>
</html>
