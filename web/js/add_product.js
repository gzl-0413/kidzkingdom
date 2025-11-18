/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

window.onclick = function (event) {
    var modal = document.getElementById("category-modal");

    if (event.target == modal) {
        $('.modal').css("display", "none");
        $("#newCategory").val("");
        $('#categoryErrMsg').text("");
    }
};

$(document).ready(function () {

    $("#btnAddNew").click(function () {
        $('.modal').css("display", "block");
    });

    $('#closebtn').click(function () {
        $('.modal').css("display", "none");
        $("#newCategory").val("");
        $('#categoryErrMsg').text("");
    });

    $('#cancelAddCategory').click(function () {
        if (confirm('Are you sure to quit from adding New Category?\nIf yes, the information fill in will not be store')) {
            $('.modal').css("display", "none");
            $("#newCategory").val("");
            $('#categoryErrMsg').text("");
        }
    });

    $('#cancelAddProduct').click(function () {
        if (confirm('Are you sure to quit from adding New Product?\nIf yes, the information fill in will not be store')) {
            window.location = "staff_product.jsp";
        }
    });

    $('#images').change(function (event) {
        var files = event.target.files;
        $('.image-display').empty();
        for (var i = 0; i < files.length; i++) {
            var file = files[i];
            var reader = new FileReader();
            reader.onload = function (e) {
                var input = `<img class="imgFile" src="${e.target.result}" />`
                $('.image-display').append(input);
            };
            reader.readAsDataURL(file);
        }
    });

    $('#mainImg').change(function (event) {
        var files = event.target.files;
        $('.main-image-display').empty();
        for (var i = 0; i < files.length; i++) {
            var file = files[i];
            var reader = new FileReader();
            reader.onload = function (e) {
                var input = `<img class="imgFile" src="${e.target.result}" />`
                $('.main-image-display').append(input);
            };
            reader.readAsDataURL(file);
        }
    });

    $('#add-category').submit(function (event) {
        event.preventDefault();
        $('#categoryErrMsg').text("");

        var formData = new FormData();
        $(this).serializeArray().forEach(function (item) {
            formData.append(item.name, item.value);            
        });

        $.ajax({
            url: 'MaintainProductControl',
            type: 'POST',
            data: formData,
            processData: false,
            contentType: false,
            success: function (response) {                
                if (response.error) {
                    alert("Unable to add new Category");
                    $('#categoryErrMsg').text(response.error);
                    $("#newCategory").focus();
                } else {
                    alert("Category added successfully!");
                    $("#newCategory").val("");
                    $('#categoryErrMsg').text("");
                    $('.modal').css("display", "none");
                    refreshCategoryOptions();
                }
            },
            error: function (xhr, status, error) {
                console.error('Error', error);
            }
        });
    });

    $('#add-product').submit(function (event) {
        event.preventDefault();
        $('#productErrMsg').text("");

        var formData = new FormData();
        $(this).serializeArray().forEach(function (item) {
            formData.append(item.name, item.value);
        });

        var mainImgFile = $('#mainImg')[0].files;
        formData.append("mainImg", mainImgFile[0]);

        var files = $('#images')[0].files;

        for (var i = 0; i < files.length; i++) {
            formData.append('images', files[i]);
        }

        $.ajax({
            url: 'MaintainProductControl',
            type: 'POST',
            data: formData,
            processData: false,
            contentType: false,
            success: function (data) {
                if (data.trim().length > 0) {
                    alert("Unable to add new product");
                    var errors = data.split('\n');
                    $.each(errors, function (index, error) {
                        if(index < errors.length - 1){
                            $('#productErrMsg').append('<li>' + error + '</li>');
                        }
                    });
                } else {
                    alert("Product added successfully!");
                    $('#productErrMsg').text("");
                    if (confirm("Do you want to continue to add another product?")) {
                        $('#add-product').trigger("reset");
                        $('.main-image-display').empty();
                        $('.image-display').empty();
                    } else {
                        window.location = "staff_product.jsp";
                    }
                }
            },
            error: function (xhr, status, error) {
                console.error('Error', error);
            }
        });
    });
});


function refreshCategoryOptions() {
    var content = "category";

    fetch('MaintainProductControl?content=' + encodeURIComponent(content), {
        method: 'GET'
    })
        .then(response => {
            if (!response.ok) {
                throw new Error('Network response was not OK');
            }
            return response.json();
        })
        .then(data => {
            var categorySelect = document.getElementById("category");
            categorySelect.innerHTML = '';
            data.forEach(category => {
                var option = document.createElement('option');
                option.value = category.categoryID;
                option.text = category.name;
                categorySelect.appendChild(option);
            });
        })
        .catch(error => console.error('Error', error));
}