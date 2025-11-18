/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

    // Import the functions you need from the SDKs you need
    import { initializeApp } from "https://www.gstatic.com/firebasejs/10.11.1/firebase-app.js";
    import { getAuth, GoogleAuthProvider, signInWithPopup } from "https://www.gstatic.com/firebasejs/10.11.1/firebase-auth.js";

    // Your web app's Firebase configuration
    const firebaseConfig = {
      apiKey: "AIzaSyBZAE0G4q8Mp1U4-rr7GC0dvppVfIccIvQ",
      authDomain: "kidzkingdom-45169.firebaseapp.com",
      projectId: "kidzkingdom-45169",
      storageBucket: "kidzkingdom-45169.appspot.com",
      messagingSenderId: "983502587994",
      appId: "1:983502587994:web:997d60686178a134a27063"
    };

    // Initialize Firebase
    const app = initializeApp(firebaseConfig);
    const auth = getAuth(app);
    auth.languageCode = 'en';
    const provider = new GoogleAuthProvider();

    const googleLogin = document.getElementById("google-login-btn");
    googleLogin.addEventListener("click", function() {
      signInWithPopup(auth, provider)
        .then((result) => {
          let user = result.user;
          console.log(user);
      
          // Fill the hidden form fields with user data
          document.getElementById("userName").value = user.displayName;
          document.getElementById("userEmail").value = user.email;
          document.getElementById("userProfilePicture").value = user.photoURL;

          // Submit the form
          document.getElementById("google-login-form").submit();
        })
        .catch(error => {
          console.error("Sign-in with Google failed:", error);
          // Handle the error accordingly, e.g., show a message to the user
        });
    });