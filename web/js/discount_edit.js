/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

window.onclick = function (event) {
    var picModal = document.getElementById("modifyPic-modal");

    if (event.target == picModal) {
        $('.modal').css("display", "none");
        $('.displayImg').empty();
    }
};

$(document).ready(function(){
    $('#statusField').css("display", "block");
    $('#modifyField').css("display", "none");

    $('#modifyPicBtn').click(function () {
        $('#modifyPic-modal').css("display", "block");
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

    $('#cancelModifyPic').click(function () {
        if (confirm('Are you sure to quit from modifying promotion picture?\nIf yes, the information fill in will not be store')) {
            $('.modal').css("display", "none");
            $('.img-display').empty();
        }
    });

    $('.closebtn').click(function () {
        $('.modal').css("display", "none");
        $('.img-display').empty();
    });

    $('#modifyPicForm').submit(function (event) {
        event.preventDefault();

        var formData = new FormData();

        if (confirm("Are you sure to modify the product picture?")) {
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
                success: function (response) {
                    if(response.error){
                        alert(response.error);
                    } else {
                        alert("Promotion Picture modify successfully!");
                        location.reload();
                    }
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            });
        }
    });

    $('#modifyBtn').click(function () {
        $('#statusField').css("display", "none");
        $('#modifyField').css("display", "block");
        $('.important').css("display", "inline-block");
        var input = $('.staff-form input');
        for (var i = 0; i < input.length; i++) {
            if (i != 0) {
                $(input[i]).attr("disabled", false);
                $(input[i]).css({
                    "background-color": "rgb(242, 242, 242)",
                    "border": "1px solid grey"
                });
            }
        }
    });

    $('#cancelModifyDisc').click(function () {
        if (confirm('Are you sure to quit from modifying the discount?\nIf yes, the information fill in will not be store')) {
            location.reload();
        }
    });

    $('#modifyDisc').submit (function (event){
        event.preventDefault();
        $('#errMsg').text("");

        var formData = new FormData();

        if (confirm("Are you sure to modify this discount?")) {
            $(this).serializeArray().forEach(function (item) {
                formData.append(item.name, item.value);
            });

            $.ajax({
                url: 'MaintainDiscountControl',
                type: 'POST',
                data: formData,
                processData: false,
                contentType: false,
                success: function (data) {
                    if (data.trim().length > 0) {
                        alert("Unable to add modify the discount");
                        var errors = data.split('\n');
                        $.each(errors, function (index, error) {
                            if(index < errors.length - 1){
                                $('#errMsg').append('<li>' + error + '</li>');
                            }
                        });
                    } else {
                        alert("Discount modify successfully!");
                        $('#errMsg').text("");
                        location.reload();
                    }                
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            });
        }
    });

    $('#delete').click(function () {
        var id = $('input[name="discID"]').val();

        if (confirm("Are you sure want to delete this discount?")) {
            $.ajax({
                url: "MaintainDiscountControl",
                method: "GET",
                data: {
                    discID: id,
                    content: "deleteDisc"
                },
                dataType: "json",
                success: function (response) {                    
                    if(response.error){
                        alert(response.error);
                    } else {
                        alert("Discount " + id + " have been deleted successfully");
                        window.location.href = "staff_discount.jsp";
                    }
                },
                error: function (xhr, status, error) {
                    console.error("Error:", error);
                }
            });
        }
    });

    $('#select-prod-btn').click(function(){
        $('#select-disc-prod').css("display", "block");
        $('.modify-disc').css("display", "none");
        search();
    });

    $('#select-prod').submit(function (event) {
        event.preventDefault();
        var checkbox = $('.discProd:checked').map(function(){
            return $(this).val();
        }).get();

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
                    if(response.error){
                        alert(response.error);                        
                    } else {
                        alert("Discount Product modify successfully!");
                        location.reload();
                    }
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            })
        } else {
            alert("Please select at least one discount product");
        }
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