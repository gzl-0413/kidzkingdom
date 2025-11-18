/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

$(document).ready(function () {

    $("#btnAddNew").click(function () {
        window.location = 'add_product.jsp';
    });

    $("#prodID").on('input', function () {
        var id = $(this).val().trim();
        
        $.ajax({
            url: "MaintainProductControl",
            method: "GET",
            data: {
                prodID: id,
                content: "searchProdID"
            },
            dataType: "json",
            success: function (response) {
                $('.prod-content').html(response);
            },
            error: function (xhr, status, error) {
                console.error("Error:", error);
            }
        });
    });
    
    search();

    $('.search-bar select').on('change', function(){
        search();
    });

    function search(){
        const ctgSelect = $('#category-selection').val();
        const ageSelect = $('#ageGroup').val();
        const priceSelect = $('#price').val();

        $.ajax({
            url: "MaintainProductControl",
            method: "GET",
            data: {
                category: ctgSelect,
                ageGroup: ageSelect,
                price: priceSelect,
                content: "prodSearch"
            },
            dataType: "json",
            success: function (response) {
                $('.prod-content').html(response);
            },
            error: function (xhr, status, error) {
                console.error("Error:", error);
            }
        })
    }
});

function selected(id) {
    var url = "product_edit.jsp?id=" + id;
    window.location.href = url;
}