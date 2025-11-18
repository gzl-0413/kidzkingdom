/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

function selected(id) {
    var url = "product_detail.jsp?id=" + id;
    window.location.href = url;
}

$(document).ready(function () {
    var allCtg = $('#allCtg');
    var allAge = $('#allAge');
    var allPrice = $('#allPrice');
    var ctgType = $('input[name="ctgType"]');
    var ageGroup = $('input[name="ageGroup"]');
    var priceGroup = $('input[name="priceGroup"]');

    const url = new URLSearchParams(window.location.search);

    if (url.has('category')) {
        const paramValue = url.get('category');

        $('input[name="ctgType"]').each(function () {
            var id = $(this).val();
            if (paramValue === id) {
                $(this).prop('checked', true);
                allCtg.prop('checked', false);
            }
        });
    }

    if (allCtg.is(':checked')) {
        ctgType.prop('checked', true);
    }

    if (allAge.is(':checked')) {
        ageGroup.prop('checked', true);
    }

    if (allPrice.is(':checked')) {
        priceGroup.prop('checked', true);
    }

    $('#allCtg').on('change', function () {
        ctgType.prop('checked', $(this).prop('checked'));
    });

    $('#allAge').on('change', function () {
        ageGroup.prop('checked', $(this).prop('checked'));
    });

    $('#allPrice').on('change', function () {
        priceGroup.prop('checked', $(this).prop('checked'));
    });

    $('input[name="ctgType"]').on('change', function () {
        var chk = $('input[name="ctgType"]:checked');
        if (!$(this).prop('checked')) {
            allCtg.prop('checked', false);
        } else {
            // Check if all checkboxes are checked            
            if (chk.length === ctgType.length - 1) {
                allCtg.prop('checked', true);
            }
        }
    });

    $('input[name="ageGroup"]').on('change', function () {
        var chk = $('input[name="ageGroup"]:checked');
        if (!$(this).prop('checked')) {
            allAge.prop('checked', false);
        } else {
            // Check if all checkboxes are checked            
            if (chk.length === ageGroup.length - 1) {
                allAge.prop('checked', true);
            }
        }
    });

    $('input[name="priceGroup"]').on('change', function () {
        var chk = $('input[name="priceGroup"]:checked');
        if (!$(this).prop('checked')) {
            allPrice.prop('checked', false);
        } else {
            // Check if all checkboxes are checked            
            if (chk.length === priceGroup.length - 1) {
                allPrice.prop('checked', true);
            }
        }
    });

    $('#search').on('input', function () {
        var search = $(this).val().trim();

        if (search !== "") {
            $.ajax({
                url: 'searchProduct',
                type: 'GET',
                data: {
                    content: "searchFromIDName",
                    search: search
                },
                success: function (response) {
                    $('.product-display').html(response);
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            });
        }
    });

    $('.chkBox').on('change', function () {
        search();
    });

    search();

    function search() {
        const ctgSelect = $('input[name="ctgType"]:checked').map(function () {
            return this.value;
        }).get();

        const ageSelect = $('input[name="ageGroup"]:checked').map(function () {
            return this.value;
        }).get();

        const priceSelect = $('input[name="priceGroup"]:checked').map(function () {
            return this.value;
        }).get();

        var formData = new FormData();

        if (ctgSelect.length === ctgType.length) {
            formData.append("category", "*");
        } else if (ctgSelect.length == 0) {
            formData.append("category", "");
        } else {
            for (var i = 0; i < ctgSelect.length; i++) {
                formData.append("category", ctgSelect[i]);
            }
        }

        if (ageSelect.length === ageGroup.length) {
            formData.append("ageGroup", "*");
        } else if (ageSelect.length == 0) {
            formData.append("ageGroup", "");
        } else {
            for (var i = 0; i < ageSelect.length; i++) {
                formData.append("ageGroup", ageSelect[i]);
            }
        }

        if (priceSelect.length === priceGroup.length) {
            formData.append("price", "*");
        } else if (priceSelect.length == 0) {
            formData.append("price", "");
        } else {
            for (var i = 0; i < priceSelect.length; i++) {
                formData.append("price", priceSelect[i]);
            }
        }

        formData.append("action", "search");

        $.ajax({
            url: 'searchProduct',
            type: 'POST',
            data: formData,
            processData: false,
            contentType: false,
            success: function (response) {
                $('.product-display').html(response);
            },
            error: function (xhr, status, error) {
                console.error('Error', error);
            }
        });
    }
});

function showList(type) {
    if (type == "ctg") {
        $('#category-bar').slideToggle();
    }
    if (type == "age") {
        $('#age-bar').slideToggle();
    }
    if (type == "price") {
        $('#price-bar').slideToggle();
    }
}