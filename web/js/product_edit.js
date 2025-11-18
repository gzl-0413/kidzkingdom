/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

window.onclick = function (event) {
    var modal = document.getElementById("category-modal");
    var picModal = document.getElementById("modifyPic-modal");

    if (event.target == modal) {
        $('.modal').css("display", "none");
        $("#newCategory").val("");
        $('#categoryErrMsg').text("");
    } else if (event.target == picModal) {
        $('.modal').css("display", "none");
        $('.image-display').empty();
        $('.main-image-display').empty();
    }
};

$(document).ready(function () {

    $('#statusField').css("display", "block");
    $('#modifyField').css("display", "none");

    function checkScrollButtons() {
        var imageBar = $('.img-bar');
        var totalWidth = 0;
        imageBar.find('img').each(function () {
            totalWidth += $(this).outerWidth(true); // include margin
        });
        if (totalWidth > imageBar.width()) {
            $('.arrow').show(); // Display scroll buttons
        } else {
            $('.arrow').hide(); // Hide scroll buttons
        }
    }

    // Initial check when the document is ready
    checkScrollButtons();

    $('#leftArrow').click(function () {
        var imgBar = $('.img-bar');
        imgBar.scrollLeft(imgBar.scrollLeft() - 100); // Adjust scrolling speed as needed
    });

    // Function to scroll thumbnails container to the right
    $('#rightArrow').click(function () {
        var imgBar = $('.img-bar');
        imgBar.scrollLeft(imgBar.scrollLeft() + 100); // Adjust scrolling speed as needed
    });

    $(window).resize(function () {
        checkScrollButtons();
    });

    //change the input field from disabled become able to edit
    //you all copy the code start from here and modify based on the name and id you put
    $('#modifyBtn').click(function () {
        $('.output').css("display", "none");
        $('.selection').css("display", "block");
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
        $('.staff-form select').attr("disabled", false);
        $('.staff-form textarea').attr("disabled", false);
        $('.staff-form textarea').css({
            "background-color": "rgb(242, 242, 242)",
            "border": "1px solid grey"
        });
    })

    $('#cancelModifyProd').click(function () {
        if (confirm('Are you sure to quit from modifying the product?\nIf yes, the information fill in will not be store')) {
            location.reload();
        }
    });

    $('#delete').click(function () {
        var id = $('input[name="prodID"]').val();
        var ctg = $('input[name="oldCtg"]').val();
        if (confirm("Are you sure want to delete this product?")) {
            $.ajax({
                url: "MaintainProductControl",
                method: "GET",
                data: {
                    prodID: id,
                    content: "deleteProd",
                    ctgID: ctg
                },
                dataType: "json",
                success: function (response) {                    
                    if(response.error){
                        alert(response.error);
                    } else {
                        alert("Product " + id + " have been deleted successfully");
                        window.location.href = "staff_product.jsp";
                    }
                },
                error: function (xhr, status, error) {
                    console.error("Error:", error);
                }
            });
        }
    });

    $('#add-category').submit(function (event) {
        event.preventDefault();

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

    $("#btnAddNew").click(function () {
        $('#category-modal').css("display", "block");
    });

    $('#modifyPicBtn').click(function () {
        $('#modifyPic-modal').css("display", "block");
    });

    $('#cancelModifyPic').click(function () {
        if (confirm('Are you sure to quit from modifying product picture?\nIf yes, the information fill in will not be store')) {
            $('.modal').css("display", "none");
            $('.image-display').empty();
            $('.main-image-display').empty();
        }
    })

    $('.closebtn').click(function () {
        $('.modal').css("display", "none");
        $("#newCategory").val("");
        $('#categoryErrMsg').text("");
        $('.image-display').empty();
        $('.main-image-display').empty();
    });

    $('#cancelAddCategory').click(function () {
        if (confirm('Are you sure to quit from adding New Category?\nIf yes, the information fill in will not be store')) {
            $('.modal').css("display", "none");
            $("#newCategory").val("");
            $('#categoryErrMsg').text("");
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

    $('#modifyPicForm').submit(function (event) {
        event.preventDefault();

        var formData = new FormData();

        if (confirm("Are you sure to modify the product picture?")) {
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
                success: function (response) {
                    if(response.error){
                        alert(response.error);
                    } else {
                        alert("Product Picture modify successfully!");
                        location.reload();
                    }
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            })
        }
    });

    $('#prod-form').submit(function (event) {
        event.preventDefault();
        $('#productErrMsg').text("");

        var formData = new FormData();

        if (confirm("Are you sure to modify this product?")) {
            $(this).serializeArray().forEach(function (item) {
                formData.append(item.name, item.value);
            });

            $.ajax({
                url: 'MaintainProductControl',
                type: 'POST',
                data: formData,
                processData: false,
                contentType: false,
                success: function (data) {
                    if (data.trim().length > 0) {
                        alert("Unable to modify the product");
                        var errors = data.split('\n');
                        $.each(errors, function (index, error) {
                            if (index < errors.length - 1) {
                                $('#productErrMsg').append('<li>' + error + '</li>');
                            }
                        });
                    } else {
                        alert("Product modify successfully!");
                        $('#productErrMsg').text("");
                        location.reload();
                    }
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            });
        }
    });
});

function setTitle(prodName) {
    document.title = prodName;
}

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