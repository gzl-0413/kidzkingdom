/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.time.*;
import java.time.format.*;
import javax.servlet.http.*;

/**
 *
 * @author Yuki
 */
public class Report implements ReportInterface {
    private String name, title;
    private LocalDate startDate, endDate;
    private LocalDateTime generateDateTime; 
    private DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Report(){
        this("", "", LocalDate.now(), LocalDate.now());
    }

    public Report(String name, String title, String startDate, String endDate){
        this.name = name;
        this.title = title;
        this.startDate = LocalDate.parse(startDate, dateFormat);
        this.endDate = LocalDate.parse(endDate, dateFormat);
        this.generateDateTime = LocalDateTime.now();
    }

    public Report(String name, String title, LocalDate starDate, LocalDate endDate){
        this.name = name;
        this.title = title;
        this.startDate = starDate;
        this.endDate = endDate;
        this.generateDateTime = LocalDateTime.now();
    }

    public void setName(String name){
        this.name = name;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public void setStartDate(String startDate){
        this.startDate = LocalDate.parse(startDate, dateFormat);
    }

    public void setStartDate(LocalDate starDate){
        this.startDate = starDate;
    }

    public void setEndDate(String endDate){
        this.endDate = LocalDate.parse(endDate, dateFormat);
    }

    public void setEndDate(LocalDate endDate){
        this.endDate = endDate;
    }

    public String getName(){
        return name;
    }
    
    public String getTitle(){
        return title;
    }

    public LocalDate getStartDate(){
        return startDate;
    }

    public LocalDate getEndDate(){
        return endDate;
    }

    public LocalDateTime getGenerateDateTime(){
        return generateDateTime;
    }

    public void generateReport(HttpSession session){}
}