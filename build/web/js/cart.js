/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

$(document).ready(function () {
    updateTotal();
    checkMin();
    $('#newUser').val('');
    $('#password').val('');
    $('#state').on('change', selectedState);
    var userCookieValue = $('#userCookie').val();

    function checkMin() {
        var minValuePrice = Infinity;
        $('.table-shopping-cart tbody tr').each(function () {
            var minValue = parseFloat($(this).find('#minValue').val());
            if (minValue !== 0 && minValue < minValuePrice) {
                minValuePrice = minValue;
            } 
        });
        $('#minVal').val(minValuePrice);
        console.log("MIN IN CHECK > " + minValuePrice);
        sessionStorage.setItem('minValuePrice', minValuePrice);
        return minValuePrice;
    }

    $('#checkout-modal').hide();

    $("#chkOutBtn").click(function () {
        if (userCookieValue !== "null") {
            console.log("NOT NULL USER VALUE > " + userCookieValue);
            $('#checkout-modal').css("display", "block");
            document.getElementById("newUser").focus();
        } else if (userCookieValue === "null") {
            console.log("NULL USER VALUE > " + userCookieValue);
            console.log("Login first");
            alert("Please login to checkout.");
            window.location.href = "customer_login.jsp";
        }
    });

    $('#closebtn').click(function () {
        $('.modal').css("display", "none");
        $("#newUser").val("");
        $('#categoryErrMsg').text("");
    });

    $('#cancelSubmitUser').click(function () {
        if (confirm('Are you sure to quit from checkout?\n')) {
            $('#checkout-modal').css("display", "none");
            $("#newUser").val("");
            $('#categoryErrMsg').text("");
        }
    });

    $('#submit-user').submit(function (event) {
        event.preventDefault();

        var enteredUserID = $('#newUser').val();

        console.log("USER COOKIE VALUE " + userCookieValue);
        console.log("USER ENTER VALUE " + enteredUserID);

        if (userCookieValue !== enteredUserID) {
            alert("The logged-in user does not match the entered user. Please log in with the correct user.");
            $('#newUser').val('');
            $('#password').val('');
            document.getElementById("newUser").focus();
        } else {
            console.log("Username in cookie match with username entered by user");

            var formData = new FormData();
            $(this).serializeArray().forEach(function (item) {
                formData.append(item.name, item.value);
                console.log(item.value);
            });

            $.ajax({
                url: 'maintainCartControl',
                type: 'POST',
                data: formData,
                processData: false,
                contentType: false,
                success: function (response) {
                    if (response === 'success') {
                        $('#checkout-modal').css("display", "none");
                        alert("Check out successfully!");
                        window.location.href = "/assignment/customer/checkout_Payment.jsp";
                    } else {
                        alert("Password not match. Plese try again.");
                        $('#newUser').val('');
                        $('#password').val('');
                        document.getElementById("newUser").focus();
                    }
                },
                error: function (xhr, status, error) {
                    alert('There is an error in check out');
                    console.error('Error', error);
                }
            });
        }
    });
});

//calculate subtotal and total discount
function updateTotal() {
    var discountTotal = 0;
    var totalPrice = 0;

    $('.table-shopping-cart tbody tr').each(function () {
        var pricePerItem = parseFloat($(this).find('#cart-price').text().replace('RM ', '').replace(',', ''));
        var quantity = parseInt($(this).find('#quantityCart').val());
        var discountItem = parseFloat($(this).find('#discount').text().replace('RM ', '').replace(',', ''));
        var subtotal = discountItem * quantity;
        discountTotal += ((pricePerItem - discountItem) * quantity);
        totalPrice += subtotal;
    });
    if (discountTotal !== 0) {
        $('#discountPrice').css('color', 'red');
    }
    $('#subTotal').text('RM ' + totalPrice.toFixed(2));
    $('#discountPrice').text('- RM ' + discountTotal.toFixed(2));
}

function selectedState() {
    console.log("GO IN SELECT SHIPPING TYPE");
    var deliverValue = 0;
    var selectedState = $('#state').find(':selected').val();
    console.log(selectedState);
    if (selectedState === 'Standard') {
        deliverValue = 20;
        $('#shipPrice').text('RM ' + deliverValue.toFixed(2));
        console.log("SHIP PRICE STANDARD SET > " + deliverValue);
        console.log("SHIP PRICE STANDARD > " + $('#shipPrice').text());
        $('#shipFee').val(deliverValue);
    } else if (selectedState === "Express") {
        deliverValue = 25;
        $('#shipPrice').text('RM ' + deliverValue.toFixed(2));
        console.log("SHIP PRICE EXPRESS SET > " + deliverValue);
        console.log("SHIP PRICE EXPRESS > " + $('#shipPrice').text());
        $('#shipFee').val(deliverValue);
    } else {
        deliverValue = 0;
        $('#shipPrice').text('RM ' + deliverValue.toFixed(2));
        console.log("SHIP PRICE NO CHOOSE SET > " + deliverValue);
        console.log("SHIP PRICE NO CHOOSE > " + $('#shipPrice').text());
        $('#shipFee').val(deliverValue);
    }
    return deliverValue;
}