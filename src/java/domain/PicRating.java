/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author User
 */

public class PicRating {

    private String picRID;
    private String picName;
    private String rID;

    public PicRating() {

    }

    public PicRating(String picRID) {
        this.picRID = picRID;
    }

    public PicRating(String picName, String rID) {
        picRID = null;
        this.picName = picName;
        this.rID = rID;
    }

    public PicRating(String picRID, String picName, String rID) {
        this.picRID = picRID;
        this.picName = picName;
        this.rID = rID;
    }

    public void setPicID(String picRID) {
        this.picRID = picRID;
    }
    
    public void setPicName(String picName) {
        this.picName = picName;
    }

    public String getPicRID() {
        return picRID;
    }

    public String getPicName() {
        return picName;
    }

    public String getRID() {
        return rID;
    }
    
    //jx here I remove newID()
}
