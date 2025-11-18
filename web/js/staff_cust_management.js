/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

$(document).ready(function(){
    $('#statusField').css("display", "block");
    $('#modifyField').css("display", "none");

    $('#cancelModifyProd').click(function(){
        if (confirm('Are you sure to quit from modifying the customer\'s detail?\nIf yes, the information fill in will not be store')) {
            location.reload();
        }
    });

});

function deleteCustomer(custID) {
    if (confirm("Are you sure you want to delete this customer?")) {
        $.ajax({
            type: "POST",
            url: "maintainUserStaff",
            data: { action: "deleteCust", custID: custID },
            success: function(response) {
                alert(response);
                window.location.href = "staff_customer.jsp";
            },
            error: function(xhr, status, error) {
                alert("An error occurred while deleting the customer.");
                console.error(xhr.responseText);
            }
        });
    }
}

function deleteStaff(custID) {
    if (confirm("Are you sure you want to delete this customer?")) {
        $.ajax({
            type: "POST",
            url: "maintainUserStaff",
            data: { action: "deleteCust", custID: custID },
            success: function(response) {
                alert(response);
                window.location.href = "manager_staff.jsp";
            },
            error: function(xhr, status, error) {
                alert("An error occurred while deleting the customer.");
                console.error(xhr.responseText);
            }
        });
    }
}

function setTitle(username) {
    document.title = username;
}