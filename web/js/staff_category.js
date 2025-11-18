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

$(document).ready(function(){
    $("#btnAddNew").click(function () {
        $('#category-modal').css("display", "block");
    });

    search();

    $("#ctgID").on('input', function () {
        search();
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
                    window.location.href = 'staff_category.jsp';
                }
            },
            error: function (xhr, status, error) {
                console.error('Error', error);
            }
        });
    });

    $('.closebtn').click(function () {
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

    function search(){
        var id = $('#ctgID').val().trim();
        $.ajax({
            url: "MaintainProductControl",
            method: "GET",
            data: {
                ctgID: id,
                content: "searchCtgID"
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
    window.location.href = "category_edit.jsp?id=" + id;
}
