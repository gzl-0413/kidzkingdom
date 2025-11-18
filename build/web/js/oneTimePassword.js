window.onload = function() {
    var inputs = document.querySelectorAll('.otp-input');
    var resendLinkText = document.querySelector('.resend-link-text');
    var resendLink = document.querySelector('.resend-link');
    var countdownTimer;
    var countdownMinutes = 5;
    var countdownSeconds = 0;
    var countdownDisplay = document.querySelector('.countdown-display');

    function updateTimer() {
        if (countdownSeconds === 0) {
            if (countdownMinutes === 0) {
                clearInterval(countdownTimer);
                resendLink.style.display = 'block';
                resendLinkText.style.display = 'block';
                return;
            } else {
                countdownMinutes--;
                countdownSeconds = 59;
            }
        } else {
            countdownSeconds--;
        }
        countdownDisplay.innerHTML = countdownMinutes + ':' + (countdownSeconds < 10 ? '0' : '') + countdownSeconds;
    }

    var urlParams = new URLSearchParams(window.location.search);
    var remainingTime = urlParams.get('remainingTime');
    var error = urlParams.get('error');
    
    if (error && error === '1') {
        countdownMinutes = 0;
        countdownSeconds = 0;
    } else if (remainingTime) {
        var remainingSeconds = Math.floor(remainingTime / 1000);
        countdownMinutes = Math.floor(remainingSeconds / 60);
        countdownSeconds = remainingSeconds % 60;
    } else {
        countdownMinutes = 5;
        countdownSeconds = 0;
    }

    countdownDisplay.innerHTML = countdownMinutes + ':' + (countdownSeconds < 10 ? '0' : '') + countdownSeconds;
    countdownTimer = setInterval(updateTimer, 1000);

    for (var i = 0; i < inputs.length - 1; i++) {
        inputs[i].addEventListener('input', function() {
            if (this.value.length === 1) {
                this.nextElementSibling.focus();
            }
        });
    }

    inputs[inputs.length - 1].addEventListener('input', function() {
        if (this.value.length === 1) {
            this.blur();
        }
    });
};

function confirmCancelCust() {
    if (confirm("Are you sure to cancel verify OTP?")) {
        window.location.href = "customer_login.jsp";
    } else {
        return false;
    }
}

function confirmCancelStaff() {
    if (confirm("Are you sure to cancel verify OTP?")) {
        window.location.href = "staff_login.jsp";
    } else {
        return false;
    }
}
