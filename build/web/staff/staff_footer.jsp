<%-- 
    Document   : staff
    Created on : 17 Mar 2024, 5:10:22 pm
    Author     : User
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title></title>
        <style>
            /* Define styles for the footer */
            footer {
                height: 20px;
                padding: 0;
                bottom: 0;
                margin: 0;
                position: relative;
                width: calc(100% - 240px) !important;
                left: 240px;
                text-align: center; /* Center the text in the footer */
                font-family: Verdana, sans-serif;
                font-size: 13px;
            }

            footer::before{
                clear: both;
                content: "";
                display: table;
            }
        </style>
    </head>
    <body>
        <footer>
            &copy; Copyrighted.2024 Developed by [KidzKingdom].
            All rights reserved.
        </footer>
    </body>
</html>
