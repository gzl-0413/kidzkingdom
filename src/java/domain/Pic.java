/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.util.*;
import java.util.regex.*;

/**
 *
 * @author Yuki
 */
public class Pic {
    
    private String picID, name;
    private boolean mainImg;
    private static int nextID = 1;

    public Pic(){
        this("", "", false);
    }

    public Pic(String id, String name, boolean mainImg){
        this.picID = id;
        this.name = name;  
        this.mainImg = mainImg;      
    }

    public Pic (String name, boolean mainImg){
        picID = "PIC" + String.format("%05d", nextID);
        this.name = name;
        this.mainImg = mainImg;
        nextID++;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setMainImg(boolean mainImg){
        this.mainImg = mainImg;
    }

    public String getPicID(){
        return picID;
    }

    public String getPicName(){
        return name;
    }

    public boolean getMainImg(){
        return mainImg;
    }

    public static void setNextID(String id) {
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(id);
        if (matcher.find()) {
            String matchedDigits = matcher.group();
            int num = Integer.parseInt(matchedDigits);
            nextID = ++num;
        }
    }

    public static void getNextID(String id) {
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(id);
        if (matcher.find()) {
            String matchedDigits = matcher.group();
            int num = Integer.parseInt(matchedDigits);
            nextID = num;            
        }
    }
}
