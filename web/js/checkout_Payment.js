/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

/* global LocalDateTime */

var stateSelected = false;
var paymentMethodSelected = false;
var validPayment = false;
var minValuePrice = parseFloat(sessionStorage.getItem('minValuePrice'));
console.log("minValuePrice from sessionStorage:", minValuePrice);

$(document).ready(function () {
    $('#creditCardInfo, #ewalletInfo, #bankInfo, #visa-card, #master-card').hide();
    $('#master, #visa').prop('checked', false);
    $('#showPasswordCheckbox').prop('checked', false);
    $('#state').prop('selectedIndex', 0);
    $('#shipFee').val('RM 0.00');
    updateTotal();
    $('#state').on('change', function () {
        var deliverValue = selectedState();
        checkMin(deliverValue);
        validateAndSubmit();
    });

    $('#cancelBtn').click(function (event) {
        event.preventDefault();
        var confirmCancel = confirm("Are you sure you want to cancel payment?");

        if (confirmCancel) {
            window.location.href = "customer_product.jsp";
        }
    });

    //check name
    $.validator.addMethod("alphabetic", function (value, element) {
        return /^[A-Za-z\s]*$/.test(value);
    }, "Please enter alphabetic characters only.");

    //check card number is it numeric
    $.validator.addMethod("numeric", function (value, element) {
        return /^[0-9]+$/.test(value);
    }, "Please enter numeric characters only.");

    $.validator.addMethod("passwordPattern", function (value, element) {
        return /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$/.test(value);
    }, "Password must have at least 8 characters, 1 uppercase letter, 1 lowercase letter, and 1 digit.");


    $('#visa-card-form').validate({
        rules: {
            card_holder_name: {
                required: true,
                alphabetic: true
            },
            card_number: {
                required: true,
                numeric: true,
                minlength: 16,
                maxlength: 16
            },
            mm: {
                required: true,
                digits: true,
                range: [1, 12]
            },
            yy: {
                required: true,
                digits: true,
                minlength: 2,
                maxlength: 2
            },
            cvc: {
                required: true,
                minlength: 3,
                maxlength: 4,
                digits: true
            }
        },
        messages: {
            card_holder_name: {
                required: "Please enter the card holder name.",
                alphabetic: "Please enter alphabetic characters only."
            },
            card_number: {
                required: "Please enter a valid card number.",
                numeric: "Please enter numeric characters only.",
                minlength: "Please enter a valid 16-digit card number.",
                maxlength: "Please enter a valid 16-digit card number."
            },
            mm: {
                required: "Please enter the expiration month.",
                digits: "Please enter a numeric month between 1 and 12.",
                range: "Please enter a valid month between 1 and 12."
            },
            yy: {
                required: "Please enter the expiration year.",
                digits: "Please enter a 2-digit year.",
                minlength: "Please enter a 2-digit year.",
                maxlength: "Please enter a 2-digit year."
            },
            cvc: {
                required: "Please enter the CVV code.",
                minlength: "Please enter a valid 3 or 4 digit CVV code.",
                maxlength: "Please enter a valid 3 or 4 digit CVV code.",
                digits: "Please enter only digits for the CVV code."
            }
        }
    });

    $('#master-card-form').validate({
        rules: {
            card_holder_name: {
                required: true,
                alphabetic: true
            },
            card_number: {
                required: true,
                numeric: true,
                minlength: 16,
                maxlength: 16
            },
            mm: {
                required: true,
                digits: true,
                range: [1, 12]
            },
            yy: {
                required: true,
                digits: true,
                minlength: 2,
                maxlength: 2
            },
            cvc: {
                required: true,
                minlength: 3,
                maxlength: 4,
                digits: true
            }
        },
        messages: {
            card_holder_name: {
                required: "Please enter the card holder name.",
                alphabetic: "Please enter alphabetic characters only."
            },
            card_number: {
                required: "Please enter a valid card number.",
                numeric: "Please enter numeric characters only.",
                minlength: "Please enter a valid 16-digit card number.",
                maxlength: "Please enter a valid 16-digit card number."
            },
            mm: {
                required: "Please enter the expiration month.",
                digits: "Please enter a numeric month between 1 and 12.",
                range: "Please enter a valid month between 1 and 12."
            },
            yy: {
                required: "Please enter the expiration year.",
                digits: "Please enter a 2-digit year.",
                minlength: "Please enter a 2-digit year.",
                maxlength: "Please enter a 2-digit year."
            },
            cvc: {
                required: "Please enter the CVV code.",
                minlength: "Please enter a valid 3 or 4 digit CVV code.",
                maxlength: "Please enter a valid 3 or 4 digit CVV code.",
                digits: "Please enter only digits for the CVV code."
            }
        }
    });

    $('#ewallet-form').validate({
        rules: {
            ewallet_phone: {
                required: true,
                digits: true,
                minlength: 10,
                maxlength: 11
            },
            ewallet_pin: {
                required: true,
                digits: true,
                minlength: 6,
                maxlength: 6
            }
        },
        messages: {
            ewallet_phone: {
                required: "Please enter phone number.",
                digits: "Please enter only digits for phone number.",
                minlength: "Please enter a 10 digit valid phone number.",
                maxlength: "Please enter a 10 digit valid phone number."
            },
            ewallet_pin: {
                required: "Please enter the pin code.",
                digits: "Please enter only digits for the pin code.",
                minlength: "Please enter a valid 6 digit pin code.",
                maxlength: "Please enter a valid 6 digit pin code."
            }
        }
    });

    $('#bank-form').validate({
        rules: {
            accNum: {
                required: true,
                digits: true,
                minlength: 10,
                maxlength: 10
            },
            accPass: {
                required: true,
                passwordPattern: true
            }
        },
        messages: {
            accNum: {
                required: "Please enter bank account number.",
                digits: "Please enter only digits for bank account number.",
                minlength: "Please enter a 10 digit valid bank account number.",
                maxlength: "Please enter a 10 digit valid bank account number."
            },
            accPass: {
                required: "Please enter the passsword."
            }
        }
    });
});

window.onbeforeunload = function () {
    return 'Are you sure you want to refresh this page? Any unsaved changes will be lost.';
};


function togglePasswordVisibility() {
    var passwordField = document.getElementById("password");
    if (passwordField.type === "password") {
        passwordField.type = "text";
    } else {
        passwordField.type = "password";
    }
}

function showPaymentInfo(paymentType, selectedDiv) {
    $('#creditCardInfo, #ewalletInfo, #bankInfo').hide();
    $('#' + paymentType).show();

    // Remove 'selected' class from all divs
    $('[name=payOption]').removeClass('selected');
    // Add 'selected' class to the clicked div
    $(selectedDiv).addClass('selected');
}

function showCardInfo(cardType) {
    $('#visa-card, #master-card').hide();
    if (cardType === 'visa-card') {
        $('#master').prop('checked', false);
        $('#visa-card').show();
    } else if (cardType === 'master-card') {
        $('#visa').prop('checked', false);
        $('#master-card').show();
    }
}

function updateTotal() {
    var subtotal = 0;
    var discountTotal = 0;
    $('#summary-table tbody tr').each(function () {
        var totalItem = $(this).find('.totalItemPrice').text().replace('RM ', '').replace(',', '');
        ;
        var itemSubtotalInput = 0;
        var itemSubtotalText = $(this).find('.itemSubTotal').text().replace('RM ', '').replace(',', '');
        itemSubtotalInput = parseFloat(itemSubtotalText);

        if (!isNaN(itemSubtotalInput)) {
            subtotal += itemSubtotalInput;
            discountTotal += (totalItem - itemSubtotalInput);
        }
    });
    if (discountTotal !== 0) {
        $('#discountTotal').text('- RM ' + discountTotal.toFixed(2));
        console.log("SET DISCOUNT TOTAL IF DISCOUNT = 0 > " + $('#discountTotal').text());
        $('#discountTotal').css('color', 'red');
    } else {
        $('#discountTotal').text('RM ' + discountTotal.toFixed(2));
        console.log("SET DISCOUNT TOTAL IF DISCOUNT = 0 > " + $('#discountTotal').text());
    }
    $('#subTotal').text('RM ' + subtotal.toFixed(2));
    console.log("SET SUBTOTAL > " + $('#subTotal').text());
    $('#grandTotal').text('RM ' + subtotal.toFixed(2));
}

function saveBillingInfo(event) {
    event.preventDefault();
    var nameInput = $('#billing-name').val();
    var phoneInput = $('#billing-phone').val();
    var addressInput = $('#billing-address').val();
    var cityInput = $('#billing-city').val();
    var stateInput = $('#billing-state').val();

    var addressErr = $('#address-error').text('');
    var cityErr = $('#city-error').text('');
    var stateErr = $('#state-error').text('');

    if (addressInput === '') {
        addressErr.text("Address cannot be empty.");
        return;
    }
    if (cityInput === '') {
        cityErr.text("City cannot be empty.");
        return;
    }
    if (stateInput === '') {
        stateErr.text("State cannot be empty.");
        return;
    }

    var cityRegex = /^[A-Za-z]+$/;
    var stateRegex = /^[A-Za-z]+$/;
    if (!cityRegex.test(cityInput)) {
        cityErr.text("City should contain only alphabetical characters.");
        return;
    }
    if (!stateRegex.test(stateInput)) {
        stateErr.text("State should contain only alphabetical characters.");
        return;
    }
    updateSummary(nameInput, addressInput, cityInput, stateInput, phoneInput);
}

function updateSummary(name, address, city, state, phone) {
    $('#sum-name').text(name);
    $('#sum-fullAddress').text('Address: ' + address + ', ' + city + ', ' + state);
    $('#sum-number').text('Phone: ' + phone);
    disableEditInfo();
}

function selectedState() {
    console.log("GO IN SELECT SHIPPING TYPE");
    var deliverValue = 0;
    var selectedState = $('#state').find(':selected').val();
    console.log(selectedState);
    if (selectedState === "Standard") {
        deliverValue = 20;
    } else if (selectedState === "Express") {
        deliverValue = 25;
    } else {
        deliverValue = 0;
        $('#minSpendText').text('No Min. Spend Apply');
    }
    $('#shipFee').val('RM ' + deliverValue.toFixed(2));
    $('#shippingFee').text('RM ' + deliverValue.toFixed(2));
    return deliverValue;
}

function checkMin(deliverValue) {
    var finalSubtotal = parseFloat($('#subTotal').text().replace('RM ', '').replace(',', ''));
    var finalShip = 0;
    if (minValuePrice !== Infinity) {
        if (finalSubtotal >= minValuePrice) {
            finalShip = 0;
            console.log("SET MIN SPEND FREE SHIPPING > " + finalShip);
            $('#minSpendText').text('Free Shipping(Min. Spend RM' + minValuePrice.toFixed(2) + ')');
            $('#shippingFee').text('RM ' + finalShip.toFixed(2));
        } else {
            finalShip = deliverValue;
            console.log("SET MIN SPEND NO FREE SHIPPING > " + finalShip);
            $('#minSpendText').text('No Min. Spend Apply');
            $('#shippingFee').text('RM ' + finalShip.toFixed(2));
        }
    } else {
        $('#minSpendText').text('No Min. Spend Apply');
        finalShip = deliverValue;
    }

    var finalGrandtotal = finalSubtotal + finalShip;
    $('#grandTotal').text('RM ' + finalGrandtotal.toFixed(2));
    $('#minSpendText').show();
}

function validateAndSubmit() {
    var shippingError = $('#status-error');
    // Check if either Standard or Express is selected
    if ($('#state').val() !== "Standard" && $('#state').val() !== "Express") {
        shippingError.text("Please select either Standard or Express shipping.");
        stateSelected = false; //State not selected
    } else {
        shippingError.text("");
        stateSelected = true;
    }
}

function submitPayment() {
    event.preventDefault();
    var shippingError = $('#status-error');
    var paymentError = $('#payment-error');
    if (!stateSelected) {
        shippingError.text("Please select a shipping type before submitting.");
        return; // Exit function without submitting
    }
    if ($('#creditCardInfo').is(':visible')) {
        paymentMethodSelected = true;
        if ($('#visa-card').is(':visible')) {
            validPayment = $('#visa-card-form').valid(); // Validate Visa card form
        } else if ($('#master-card').is(':visible')) {
            validPayment = $('#master-card-form').valid(); // Validate MasterCard form
        }
    } else if ($('#ewalletInfo').is(':visible')) {
        // eWallet is selected
        paymentMethodSelected = true;
        validPayment = $('#ewallet-form').valid(); // Validate eWallet form
    } else if ($('#bankInfo').is(':visible')) {
        // Bank is selected
        paymentMethodSelected = true;
        validPayment = $('#bank-form').valid(); // Validate bank form
    }

    // Display error message if no payment method is selected
    if (!paymentMethodSelected) {
        paymentError.text("Please select a payment method before submitting.");
        return;
    }

    // Display error message if the selected payment method form is invalid
    if (!validPayment) {
        paymentError.text("Please fill out the selected payment method form correctly before submitting.");
        return;
    }

    // Submit the form if all validations pass
    paymentError.text("");
    if ($('#creditCardInfo').is(':visible')) {
        selectedPaymentOption = 'Card';
    } else if ($('#ewalletInfo').is(':visible')) {
        selectedPaymentOption = 'Ewallet';
    } else if ($('#bankInfo').is(':visible')) {
        selectedPaymentOption = 'Bank';
    }

    var billMethod = $('input[name="paymentType"][value="' + selectedPaymentOption + '"]').val();
    var billShipType = $('#state').find(':selected').val();
    var billUserID = $('#billing-userID').val();
    var billName = $('#billing-name').val();
    var billPhone = $('#billing-phone').val();
    var billEmail = $('#billing-email').val();
    var billAddress = $('#billing-address').val();
    var billCity = $('#billing-city').val();
    var billState = $('#billing-state').val();
    var billSubtotal = $('#subTotal').text().replace('RM ', '').replace(',', '');
    var billDiscount = $('#discountTotal').text().replace('- RM ', '').replace(',', '');
    var billShip = $('#shippingFee').text().replace('RM ', '').replace(',', '');
    var billGrandtotal = $('#grandTotal').text().replace('RM ', '').replace(',', '');
    var productIds = [];
    $('input[name="productIds"]').each(function () {
        productIds.push($(this).val());
    });
    var productPic = [];
    $('input[name="productPic"]').each(function () {
        productPic.push($(this).val());
    });
    var qty = [];
    $('input[name="quantityCart"]').each(function () {
        qty.push($(this).val());
    });
    var billProdDisc = [];
    $('input[name="discountItemTotal"]').each(function () {
        billProdDisc.push($(this).val());
    });

    //format current date to pass 
    var currentDate = new Date();
    var year = currentDate.getFullYear();
    var month = ('0' + (currentDate.getMonth() + 1)).slice(-2);
    var day = ('0' + currentDate.getDate()).slice(-2);
    var hours = ('0' + currentDate.getHours()).slice(-2);
    var minutes = ('0' + currentDate.getMinutes()).slice(-2);
    var seconds = ('0' + currentDate.getSeconds()).slice(-2);
    var billDate = year + '-' + month + '-' + day + ' ' + hours + ':' + minutes + ':' + seconds;

    var formData = {
        action: 'submitOrder',
        billUserID: billUserID,
        billDate: billDate,
        billName: billName,
        billPhone: billPhone,
        billEmail: billEmail,
        billAddress: billAddress,
        billCity: billCity,
        billState: billState,
        billMethod: billMethod,
        billSubtotal: billSubtotal,
        billDiscount: billDiscount,
        billProdDisc: billProdDisc,
        productPic: productPic,
        billShip: billShip,
        billShipType: billShipType,
        billGrandtotal: billGrandtotal,
        productIds: productIds,
        qty: qty
    };
    console.log(formData);

    $.ajax({
        type: 'POST',
        url: 'maintainOrderControl',
        data: formData,
        success: function (response) {
            if (response.trim() === 'Order added successfully.') {
                alert('Order placed successfully. Payment completed successfully.');
                window.location.href = 'receipt.jsp';
            } else {
                alert('Faild to placed order. Please try again later.');
            }
        },
        error: function (xhr, status, error) {
            console.error('Error submit order.');
            alert('Error to placed order. Please try again later');
        }
    });
}

function enableEditInfo() {
    var addressErr = $('#address-error').text('');
    var cityErr = $('#city-error').text('');
    var stateErr = $('#state-error').text('');
    var shippingInputs = document.querySelectorAll('[name="billing-form"]');
    
    if (addressErr === '' && cityErr === '' && stateErr === '') {
        $('#billing-address').prop('disabled', false);
        $('#billing-city').prop('disabled', false);
        $('#billing-state').prop('disabled', false);
    }
}

function disableEditInfo() {
    var shippingInputs = document.querySelectorAll('[name="billing-form"]');
    shippingInputs.forEach(function (input) {
        input.disabled = !input.disabled;
    });
}