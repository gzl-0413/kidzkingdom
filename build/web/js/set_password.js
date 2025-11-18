/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

function togglePasswordVisibility() {
    var passwordField = document.getElementById("password");
    if (passwordField.type === "password") {
        passwordField.type = "text";
    } else {
        passwordField.type = "password";
    }
}

function toggleCPasswordVisibility() {
    var passwordField = document.getElementById("Cpassword");
    if (passwordField.type === "password") {
        passwordField.type = "text";
    } else {
        passwordField.type = "password";
    }
}

function confirmCancel() {
    if (confirm("Are you sure to cancel change password?")) {
        window.location.href = "staff_profile.jsp";
    } else {
        return false;
    }
}

function confirmCancelCust() {
    if (confirm("Are you sure to cancel change password?")) {
        window.location.href = "customer_profile.jsp";
    } else {
        return false;
    }
}
