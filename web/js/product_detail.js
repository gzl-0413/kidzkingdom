/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

$(document).ready(function () {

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

    function checkMainImg() {
        // Get the source of the main image
        var mainSrc = $('#main-img img').attr('src');

        // Loop through each image in the image bar
        $('.img-bar img').each(function () {
            // Get the source of the current image in the image bar
            var barSrc = $(this).attr('src');

            // If the source of the main image matches the source of the current image in the image bar
            if (mainSrc === barSrc) {
                // Add the 'active' class to the current image in the image bar
                $(this).addClass('active');
            }
        });
    }

    checkMainImg();

    // Function to scroll thumbnails container to the left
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

    $('.img-bar img').click(function () {
        // Remove active class from all images
        $('.img-bar img').removeClass('active');

        // Add active class to the clicked image
        $(this).addClass('active');

        // Get the source of the clicked image
        var newSrc = $(this).attr('src');

        // Set the source of the main image to the clicked image's source
        $('#main-img img').attr('src', newSrc);
    });
    
});

function setTitle(prodName) {
    document.title = prodName;
}

function add() {
    var qty = $('#quantity').val();
    console.log(qty);
    qty = parseInt(qty) + 1;
    $('#quantity').val(qty);
    $('#productQuantity').val(qty);
}

function minus() {
    var qty = $('#quantity').val();

    if (qty == 1) {
        alert("The quantity number cannot least than 1");
    }
    else {
        qty = parseInt(qty) - 1;
    }

    $('#quantity').val(qty);
    $('#productQuantity').val(qty);
}
