function toggleEdit() {
    var displayElements = document.querySelectorAll('.userInfo, #original-Propicture');
    var hiddenInputs = document.querySelectorAll('input[type="text"], input[type="email"], label');
    var saveChangesBtn = document.getElementById('saveChangesBtn');
    var modifyBtn = document.getElementById('modifyBtn');
    var changePassBtn = document.getElementById('changePassBtn');
    var cancelChange = document.getElementById('cancelBtn');

    for (var i = 0; i < displayElements.length; i++) {
        displayElements[i].style.display = 'none';
    }

    for (var i = 0; i < hiddenInputs.length; i++) {
        hiddenInputs[i].style.display = 'block';
    }

    if (saveChangesBtn) {
        saveChangesBtn.style.display = 'block';
    }

    if (modifyBtn) {
        modifyBtn.style.display = 'none';
    }

    if (changePassBtn) {
        changePassBtn.style.display = 'none';
    }
    
    if (cancelChange) {
        cancelChange.style.display = 'block';
    }
}


function displaySelectedImage(event) {
    var selectedImage = event.target.files[0];
    var imgElement = document.querySelector('.profile-picture img');

    var reader = new FileReader();
    reader.onload = function() {
        imgElement.src = reader.result;
    }
    reader.readAsDataURL(selectedImage);
}

function closeModal() {
    var modalOverlay = document.querySelector('.modal-overlay');
    modalOverlay.style.display = 'none';
}
    
function confirmModification() {
    if (confirm("Are you sure you want to modify your profile?")) {
        // If user confirms, submit the form
        document.getElementById("saveChangesBtn").form.submit();
    } else {
        return false;
    }
}

function confirmCancel() {
    if (confirm("Are you sure to cancel your changes?")) {
        window.location.href = "staff_profile.jsp";
    } else {
        return false;
    }
}

function confirmCancelCust() {
    if (confirm("Are you sure to cancel your changes?")) {
        window.location.href = "customer_profile.jsp";
    } else {
        return false;
    }
}