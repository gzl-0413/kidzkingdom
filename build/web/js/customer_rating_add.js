/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */


$(document).ready(function () {
    $('.go_back').click(function (event) {
        // Prevent the default action (e.g., following a link)
        event.preventDefault();

        var confirmCancel = confirm("Are you sure you want to exit to this page?");
        if(confirmCancel){
            window.location = "purchase_history.jsp";
        }else{
            return false;
        }
    });
    
    $('#images').change(function (event) {
        var files = event.target.files; // Get the selected files
        var existingImages = document.querySelectorAll('.cancelImg img'); // Get existing images
        var maxPhotos = 3; // Maximum number of photos allowed
        $('.image-display').empty(); // Clear the image display

        // Calculate the total number of files
        var totalFiles = files.length + existingImages.length;

        // Check if the total number of files exceeds the maximum allowed
        if (totalFiles <= maxPhotos) {
            // Iterate over the selected files, but limit to maxPhotos
            for (var i = 0; i < Math.min(files.length, maxPhotos); i++) {
                var file = files[i];
                var reader = new FileReader();
                // Read the file as a data URL
                reader.onload = function (e) {
                    var input = `<img class="imgFile" src="${e.target.result}" />`;
                    // Append the image to the image display
                    $('.image-display').append(input);
                };
                reader.readAsDataURL(file); // Read the file as a data URL
            }
        } else {
            // Alert the user if the maximum limit is exceeded
            alert("You can only update a maximum of 3 photos.");
            $('#images').val(''); // Clear the file input field
            $('.image-display').empty(); // Clear the image display
        }
    });


    $('.add_rating').submit(function (event) {
        event.preventDefault();
        console.log("Submit is called");
        var confirmAdd = confirm("Are you sure you want to add this review?");

        if ($('input[name="rating"]:checked').length === 0) {
            alert('Please put the star for product quality!');
            return;
        }

        var formData = new FormData();
        $(this).serializeArray().forEach(function (item) {
            formData.append(item.name, item.value);
        });

        var files = $('#images')[0].files;

        for (var i = 0; i < files.length; i++) {
            formData.append('images', files[i]);
        }

        if (confirmAdd) {
            $.ajax({
                url: 'MaintainRatingControl',
                type: 'POST',
                data: formData,
                processData: false,
                contentType: false,
                success: function (data) {
                    if (data.trim().length > 0) {
                        alert("Unable to add new rating");
                        var errors = data.split('\n');
                        $.each(errors, function (index, error) {
                            if (index < errors.length - 1) {
                                alert(error);
                            }
                        });
                    } else {
                        alert("Review added successfully!");
                        window.location = "customer_rating_his.jsp";
                    }
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            });
        } else {
            return false;
        }

    });

    $('.mod_rating').submit(function (event) {
        event.preventDefault();
        console.log("Submit is called");
        var confirmUpd = confirm("Are you sure you want to change this review?");

        if ($('input[name="rating"]:checked').length === 0) {
            alert('Please put the star for product quality!');
            return;
        }

        var formData = new FormData();
        $(this).serializeArray().forEach(function (item) {
            formData.append(item.name, item.value);
        });

        var files = $('#images')[0].files;

        for (var i = 0; i < files.length; i++) {
            formData.append('images', files[i]);
        }
        if (confirmUpd) {
            $.ajax({
                url: 'MaintainRatingControl',
                type: 'POST',
                data: formData,
                processData: false,
                contentType: false,
                success: function (data) {
                    if (data.trim().length > 0) {
                        alert("Unable to update rating");
                        var errors = data.split('\n');
                        $.each(errors, function (index, error) {
                            if (index < errors.length - 1) {
                                alert(error);
                            }
                        });
                    } else {
                        alert("Review updated successfully!");
                        window.location = "customer_rating_his.jsp";
                    }
                },
                error: function (xhr, status, error) {
                    console.error('Error', error);
                }
            });
        } else {
            return false;
        }
    });
});


