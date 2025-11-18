/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

$(document).ready(function () {
    $('#statusField').css("display", "block");
    $('#modifyField').css("display", "none");

    function setDefaultOption(orderStatus) {
        $('#orderStatus').val(orderStatus);
    }

    $('#modifyBtn').click(function () {
        $('.output').css("display", "none");
        $('.selection').css("display", "block");
        $('#statusField').css("display", "none");
        $('#modifyField').css("display", "block");
        var input = $('.staff-form input');

        var orderStatus = $('input[name="orderStatus"]').val();
        setDefaultOption(orderStatus);


        // Hide input field for order status and show selection list
        $('input[name="orderStatus"]').hide();
        $('#orderStatus').show();

        // Disable other input fields except for order status
        $('.staff-form input').not('[name="orderStatus"]').attr("disabled", true);
        $('.staff-form textarea').attr("disabled", true);

        $('.staff-form select').attr("disabled", false);
        $('.staff-form textarea').css({
            "background-color": "rgb(242, 242, 242)",
            "border": "1px solid grey"
        });
    });

    $('#cancelModifyProd').click(function () {
        if (confirm('Are you sure to quit from modifying the order?\nIf yes, the information fill in will not be store.')) {
            location.reload();
        }
    });
});