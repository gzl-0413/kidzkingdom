<%-- 
    Document   : report_form
    Created on : 3 May 2024, 8:11:31 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page errorPage = "report_form_error.jsp" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Report</title>
        <link href="../css/staff_form.css" rel="stylesheet" type="text/css"/>
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <style>
            h1{
                text-align: center;
                font-family: Verdana, sans-serif;
                font-size: 60px;
                font-variant: small-caps;
                margin: 0;
                padding: 0;
                position: relative;
                top: 50px;
            }

            .btn{
                margin-top: 20px;
            }

            #selectNum{
                display: none;
            }
        </style>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />

        <section class="main-content">
            <h1>Report</h1>
            <form class="staff-form" name="reportForm" id="reportForm" enctype="multipart/form-data">
                <table>
                    <tr>
                        <td colspan="2">
                            <ul class="errMsg" id="errMsg"></ul>
                        </td>
                    </tr>
                    <tr>
                        <td style="width: 250px;">Report Title: <span class="important">*</span></td>
                        <td>
                            <input type="text" name="title" value="" required />
                        </td>
                    </tr>
                    <tr>
                        <td>Generate By: <span class="important">*</span></td>
                        <td>
                            <input type="text" name="name" value="" required />
                        </td>
                    </tr>
                    <tr>
                        <td>Report Period: <span class="important">*</span></td>
                        <td>
                            <select name="period" id="period">
                                <option value="daily">Daily</option>
                                <option value="monthly">Monthly</option>
                                <option value="yearly">Yearly</option>
                            </select>
                        </td>
                    </tr>
                    <tr id="selectNum">
                        <td>Number of Month / Year To Genearate <span class="important">*</span></td>
                        <td><input type="number" name="num" id="num" min="1" max="12" step="1" /></td>
                    </tr>
                    <tr>
                        <td>Report Start Date: <span class="important">*</span></td>
                        <td><input type="date" name="startDate" id="startDate" required /></td>
                    </tr>
                    <tr>
                        <td>Report End Date: <span class="important">*</span></td>
                        <td><input type="date" name="endDate" id="endDate" required /></td>
                    </tr>
                </table>

                <div class="btn">
                    <input type="hidden" name="type" id="type" value="" />
                    <input type="submit" value="Generate Report" name="generate" id="generate" class="addNew" />
                    <input type="button" value="Cancel" name="cancelGenerate" id="cancelGenerate" class="cancelAdd" />
                </div>
            </form>

        </section>
        
        <jsp:include page="staff_footer.jsp" />
    </body>
    <script>
        $(document).ready(function(){
            var type = getCookie("reportType");
            $('#type').val(type);
            
            if(type == ""){
                window.location.href = 'report_form_error.jsp';
            }

            function getCookie(cookieName) {
                var name = cookieName + "=";
                var decodedCookie = decodeURIComponent(document.cookie);
                var cookieArray = decodedCookie.split(';');
                for (var i = 0; i < cookieArray.length; i++) {
                    var cookie = cookieArray[i];
                    while (cookie.charAt(0) === ' ') {
                        cookie = cookie.substring(1);
                    }
                    if (cookie.indexOf(name) === 0) {
                        return cookie.substring(name.length, cookie.length);
                    }
                }
                return "";
            }

            $('#cancelGenerate').click(function(){
                if (confirm('Are you sure to quit from generate report?\nIf yes, the information fill in will not be store')) {
                    window.location.href = 'staff_report.jsp';
                }
            });

            $('#reportForm').submit(function (event){
                event.preventDefault();
                $('#errMsg').text("");

                var formData = new FormData();
                $(this).serializeArray().forEach(function (item) {
                    formData.append(item.name, item.value);
                });

                if($('#endDate').prop("disabled")){
                    var endDate = $('#endDate').val();
                    formData.append("endDate", endDate);
                }

                $.ajax({
                    url: 'GenerateReport',
                    method: 'POST',
                    data: formData,
                    processData: false,
                    contentType: false,
                    success: function (response) {
                        if(response.error){
                            alert("Unable to generate report");
                            var error = response.errMsg;
                            $.each(error, function (index, err) {
                                $('#errMsg').append('<li>' + err + '</li>');
                            });
                        } else {
                            window.location.href = 'report.jsp';
                        }
                    },
                    error: function (xhr, status, error) {
                            console.error('Error', error);
                    }
                });
            });

            $('#period').on('change', function(){
                $('#endDate').val("");
                var selection = $(this).val();
                var startDate = $('#startDate').val();
                var num = $('#num').val();
                if(selection != "daily"){
                    $('#selectNum').show();
                    $('#endDate').prop("disabled", true);
                    $('#num').attr("required", true);
                } else {
                    $('#selectNum').css("display", "none");
                    $('#endDate').prop("disabled", false);
                    $('#num').attr("required", false);
                }
                if(startDate != "" && num != ""){
                    changeDate();
                }
            });

            $('#num').on('change', function(){
                $('#endDate').val("");
                var startDate = $('#startDate').val();
                if(startDate != ""){
                    changeDate();
                }
            })

            $('#startDate').on('change', function(){
                $('#endDate').val("");
                changeDate();
            });

            function changeDate(){
                var startDate = new Date($('#startDate').val());
                var num = parseInt($('#num').val());
                var endDate = startDate;
                var selection = $('#period').val();
                var today = new Date();

                if(selection != "daily"){
                    if(num > 12 || num < 1){
                        alert("The max value for number of month / year to generate is 12 and min value for it is 1");
                        $('#num').focus();
                    } else {
                        if(selection === "monthly"){
                            endDate.setMonth(startDate.getMonth() + num);
                        } else if(selection === "yearly"){
                            endDate.setFullYear(endDate.getFullYear() + num);
                        } else {
                            alert("Invalid selection in report period");
                        }

                        if(endDate >= today){
                            alert("Invalid Report Start Date. Sorry unable to generate " + num + " " + selection + " report");
                        } else {
                            $('#endDate').val(endDate.toISOString().slice(0,10));
                        }
                    }
                }
            }
        });
    </script>
</html>
