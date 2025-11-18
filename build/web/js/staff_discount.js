/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


$(document).ready(function () {

    $("#btnAddNew").click(function () {
        window.location = 'add_discount.jsp';
    });

    $("#searchDiscID").submit(function (event) {
        event.preventDefault();
        search();
    });

    search();

    $('input[type="radio"]').on('click', function(){        
        var opt = $(this).val();

        $.ajax({
            url: "MaintainDiscountControl",
            method: "GET",
            data: {
                freeDelivery: opt,
                content: "searchDiscDelivery",
            },
            dataType: "json",
            success: function (response) {
                $('.table-content').html(response);
            },
            error: function (xhr, status, error) {
                console.error("Error:", error);
            }
        });
    });

    $('#searchDate').submit(function (event){
        event.preventDefault();
        
        var formData = new FormData();
        $(this).serializeArray().forEach(function (item) {
            formData.append(item.name, item.value);
        });

        formData.append("action", "searchDiscDate");

        $.ajax({
            url: "MaintainDiscountControl",
            method: "POST",
            data: formData,
            processData: false,
            contentType: false,
            success: function (response) {
                $('.table-content').html(response);
            },
            error: function (xhr, status, error) {
                console.error("Error:", error);
            }
        });
    });

    function search(){
        var id = $('#discID').val();
        
        $.ajax({
            url: "MaintainDiscountControl",
            method: "GET",
            data: {
                discID: id,
                content: "searchDiscID",
            },
            dataType: "json",
            success: function (response) {
                $('.table-content').html(response);
            },
            error: function (xhr, status, error) {
                console.error("Error:", error);
            }
        });
    }
});

function show(id){
    window.location.href = 'discount_edit.jsp?id=' + id;
}