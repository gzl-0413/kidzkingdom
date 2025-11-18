/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

$(document).ready(function(){
    $('#statusField').css("display", "block");
    $('#modifyField').css("display", "none");

    $('#modifyBtn').click(function(){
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

    $('#cancelModifyProd').click(function () {
        if (confirm('Are you sure to quit from modifying the category?\nIf yes, the information fill in will not be store')) {
            location.reload();
        }
    });

    $('#delete').click(function(){
        var id = $('input[name="ctgID"]').val();
        console.log(id);
        if(confirm("Are you sure want to delete this category and related product?")){
            $.ajax({
                url: "MaintainProductControl",
                method: "GET",
                data: {
                    ctgID: id,
                    content: "deleteCtg"
                },
                dataType: "json",
                success: function (response) {                    
                    if(response.error){
                        alert(response.error);
                    } else {
                        alert("Category " + id + " have been deleted successfully");
                        window.location.href = "staff_category.jsp";
                    }
                },
                error: function (xhr, status, error) {
                    console.error("Error:", error);
                }
            });
        }
    });

    $('#ctg-form').submit(function (event){
        event.preventDefault();
        $('#ctgErrMsg').text("");

        var formData = new FormData();

        if (confirm("Are you sure to modify this category?")) {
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
                        alert("Unable to modify the category");
                        $('#ctgErrMsg').text(response.error);
                        $("#ctgName").focus();
                    } else {
                        alert("Category modify successfully!");
                        $('#ctgErrMsg').text("");
                        location.reload();
                    }
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            });
        }
    });
})