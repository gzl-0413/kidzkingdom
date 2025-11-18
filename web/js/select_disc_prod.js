/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

$(document).ready(function () {

    $('#checkAll').on('click', function(){
        if (!$(this).prop('checked')) {
            $('.discProd').prop('checked', true);
        } else {
            $('.discProd').prop('checked', false);
        }
    });

    $('#cancelAddProd').click(function () {
        if (confirm('Are you sure to quit from selection Discount Product?\nIf yes, the information selected in will not be store')) {
            $('#select-disc-prod').css("display", "none");
            $('#add-new-discount').css("display", "block");
            $('.modify-disc').css("display", "block");
        }
    });

    $('#checkAll').on('change', function () {
        $('.discProd').prop('checked', $(this).prop('checked'));
    });

    // Individual Checkbox Change
    $('.discProd').on('change', function () {
        if (!$(this).prop('checked')) {
            $('#checkAll').prop('checked', false);
        } else {
            // Check if all checkboxes are checked
            if ($('.discProd:checked').length === $('.discProd').length) {
                $('#checkAll').prop('checked', true);
            }
        }
    });

    $("#searchProdID").submit(function (event) {
        event.preventDefault();
        var id = $('#prodID').val();
        var discID = $('#discID').val();
        $.ajax({
            url: "MaintainProductControl",
            method: "GET",
            data: {
                prodID: id,
                discID: discID,
                content: "searchDiscProdID"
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

    $('.search-bar select').on('change', function(){
        search();
    });

    function search(){
        const ctgSelect = $('#category-selection').val()
        const ageSelect = $('#ageGroup').val();
        const priceSelect = $('#price').val();
        var discID = $('#discID').val();

        $.ajax({
            url: "MaintainProductControl",
            method: "GET",
            data: {
                category: ctgSelect,
                ageGroup: ageSelect,
                price: priceSelect,
                discID: discID,
                content: "discProdSearch"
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

function tickCheckBox(row){
    console.log("tickCheckBox function called");
    var checkbox = $(row).find('.discProd');
    checkbox.prop('checked', !checkbox.prop('checked'));

    updateSelectAll();
}

function updateSelectAll() {
    var allChecked = true;
    $('.discProd').each(function() {
        if (!$(this).prop('checked')) {
            allChecked = false;
            return false; // Exit the loop early if any checkbox is unchecked
        }
    });
    $('#checkAll').prop('checked', allChecked);
}