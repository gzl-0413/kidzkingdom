/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author USER
 */
public class GoogleUserDataDTO {
    private String userName;
    private String userEmail;
    private String userProfilePicture;

    // Constructors, getters, and setters
    // Constructors
    public GoogleUserDataDTO() {
    }

    public GoogleUserDataDTO(String userName, String userEmail, String userProfilePicture) {
        this.userName = userName;
        this.userEmail = userEmail;
        this.userProfilePicture = userProfilePicture;
    }

    // Getters and setters
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserProfilePicture() {
        return userProfilePicture;
    }

    public void setUserProfilePicture(String userProfilePicture) {
        this.userProfilePicture = userProfilePicture;
    }
}
