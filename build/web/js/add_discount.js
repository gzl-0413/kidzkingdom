/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

$(document).ready(function(){
    $('.select-prod-btn').click(function(){        
        $('.disc_prod').text("");
        $('#select-disc-prod').css("display", "block");
        $('#add-new-discount').css("display", "none");
        search();
    });

    $('#cancelAddDiscount').click(function () {
        if (confirm('Are you sure to quit from adding New Discount?\nIf yes, the information fill in will not be store')) {
            window.location = 'staff_discount.jsp';
        }
    });

    $('#discImg').change(function (event) {
        var files = event.target.files;
        $('.img-display').empty();
        for (var i = 0; i < files.length; i++) {
            var file = files[i];
            var reader = new FileReader();
            reader.onload = function (e) {
                var input = `<img class="imgFile" src="${e.target.result}" />`
                $('.img-display').append(input);
            };
            reader.readAsDataURL(file);
        }
    });

    $('#add-discount').submit(function (event){
        event.preventDefault();

        $('#errMsg').text("");
        var formData = new FormData();

        $(this).serializeArray().forEach(function (item) {
            formData.append(item.name, item.value);
        });

        var mainImgFile = $('#discImg')[0].files;
        formData.append("discImg", mainImgFile[0]);

        $.ajax({
            url: 'MaintainDiscountControl',
            type: 'POST',
            data: formData,
            processData: false,
            contentType: false,
            success: function (data) {
                if (data.trim().length > 0) {
                    alert("Unable to add new discount");
                    var errors = data.split('\n');
                    $.each(errors, function (index, error) {
                        if(index < errors.length - 1){
                            $('#errMsg').append('<li>' + error + '</li>');
                        }
                    });
                } else {
                    alert("Discount added successfully!");
                    $('#errMsg').text("");
                    if (confirm("Do you want to continue to add another discount?")) {
                        $('#add-discount').trigger("reset");                        
                        $('.img-display').empty();
                    } else {
                        window.location = "staff_discount.jsp";
                    }
                }                
            },
            error: function (xhr, status, error) {
                console.error('Error', error);
            }
        });
    });

    $('#select-prod').submit(function (event) {
        event.preventDefault();
        var checkbox = $('.discProd:checked').map(function(){
            return $(this).val();
        }).get();
        console.log(checkbox);

        if (checkbox.length != 0) {
            var formData = new FormData();

            $(this).serializeArray().forEach(function (item) {
                formData.append(item.name, item.value);
            });

            checkbox.forEach(function(value){
                formData.append("discProd", value);
            })

            $.ajax({
                url: 'MaintainDiscountControl',
                type: 'POST',
                data: formData,
                processData: false,
                contentType: false,
                dataType: 'json',
                success: function (response) {
                    console.log(response.prod);
                    alert("Discount Product selected successfully!");
                    $('.disc-prod').html(response.prod);
                    $('.label').text(response.calStr);
                    $('#select-disc-prod').css("display", "none");
                    $('#add-new-discount').css("display", "block");
                    checkLength();
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            });
        } else {
            alert("Please select at least one discount product");
        }
    });

    function checkLength() {
        if ($('#display-prod').length > 0) {
            $('.disc-prod').css({
                "width": "650px",
                "overflow": "auto",
                "height": "250px",
                "margin": "10px 0px"
            });
        }
    }
    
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
