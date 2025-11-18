/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */

  // Import the functions you need from the SDKs you need
  import { initializeApp } from "https://www.gstatic.com/firebasejs/10.11.1/firebase-app.js";
  import { getAuth, GoogleAuthProvider, onAuthStateChanged } from "https://www.gstatic.com/firebasejs/10.11.1/firebase-auth.js";

  // Your web app's Firebase configuration
  const firebaseConfig = {
    apiKey: "AIzaSyBZAE0G4q8Mp1U4-rr7GC0dvppVfIccIvQ",
    authDomain: "kidzkingdom-45169.firebaseapp.com",
    projectId: "kidzkingdom-45169",
    storageBucket: "kidzkingdom-45169.appspot.com",
    messagingSenderId: "983502587994",
    appId: "1:983502587994:web:997d60686178a134a27063"
  };

  const app = initializeApp(firebaseConfig);
  const auth = getAuth(app);
  const user = auth.currentUser;

  function updateUserProfile(user) {
      const userName = user.displayName;
      const userEmail = user.email;
      const userProfilePicture = user.photoURL;
      console.log(userProfilePicture);
      
      document.getElementById("userName").textContent = userName;
      document.getElementById("userEmail").textContent = userEmail;
      document.getElementById("userProfilePicture").src = userProfilePicture;
  }
  
  onAuthStateChanged(auth, (user) => {
      if (user) {
          updateUserProfile(user);
          const uid = user.uid;
          return uid;
      }
  });