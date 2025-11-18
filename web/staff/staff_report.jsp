<%-- 
    Document   : report
    Created on : 3 May 2024, 6:51:12 pm
    Author     : Yuki
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Report</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.3.0/font/bootstrap-icons.css">
        <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.1.1/css/all.min.css" />
        <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.4/jquery.min.js"></script>
        <style>
            h1{
                text-align: center;
                font-family: Verdana, sans-serif;
                font-size: 60px;
                font-variant: small-caps;
                margin: 0;
                padding: 0;
            }

            .reportBtn{
                font-size: 35px;
                font-family: "Palatino";
                margin: 15px auto;
                padding: auto 10px;
                width: 850px;
                height: 80px;
                display: block;
                align-items: center;
                justify-content: center;
                border-radius: 15px;
                background-color: rgb(153, 187, 255);
                cursor: pointer;
            }

            .reportBtn:hover{
                background-color: rgb(0, 64, 255);
                border-color: rgb(0, 64, 255);
                color: white;
                border-color:rgb(102, 140, 255);
                box-shadow: 2px 3px 5px rgb(0, 64, 255);
                transform: scale(1.05);
            }

            .reportBtn i{
                margin: 10px;
            }

            .selectType{
                margin-top: 80px;
            }


        </style>
    </head>
    <body>
        <jsp:include page="staff_header.jsp" />

        <section class="main-content">
            <h1>Report</h1>
            <section class="selectType">
                <button type="button" class="reportBtn" name="reportType" id="prodSales" value="productSales">
                    <i class="fa-solid fa-square-poll-vertical"></i>
                    Top Sales of Product
                </button>
                <button type="button" class="reportBtn" name="reportType" id="ctgSales" value="categorySales">
                    <i class="fa-solid fa-chart-pie"></i>
                    Top Sales of Product Category
                </button>
                <button type="button" class="reportBtn" name="reportType" id="custRegis" value="customerRegis">
                    <i class="fa-solid fa-users"></i>
                    Top Customer Purchase
                </button>
                <button type="button" class="reportBtn" name="reportType" id="countrySales" value="countrySales">
                    <i class="fa-solid fa-earth-americas"></i>
                    Customer and Sales State Overview
                </button>
            </section>
        </section>

        <jsp:include page="staff_footer.jsp" />
    </body>

    <script>
        $(document).ready(function(){
            $('.reportBtn').click(function(){
                var type = $(this).val();

                document.cookie = "reportType=" + type + ";expires=" + getCookieExpiration(1);
                window.location.href = 'report_form.jsp';
            })
        });

        function getCookieExpiration(days) {
            var date = new Date();
            date.setTime(date.getTime() + (days * 24 * 60 * 60 * 1000));
            return date.toUTCString();
        }
    </script>
</html>
