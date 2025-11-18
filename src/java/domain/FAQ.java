/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author User
 */
public class FAQ {

    private String faqID;
    private String question;
    private String answer;

    // Default constructor
    public FAQ() {
    }

    // Parameterized constructor
    public FAQ(String faqID, String question, String answer) {
        this.faqID = faqID;
        this.question = question;
        this.answer = answer;
    }
    
    public FAQ(String question, String answer) {
        //jx here
        faqID = null;
        this.question = question;
        this.answer = answer;
    }

    // Getter for FAQ ID
    public String getFAQID() {
        return faqID;
    }

    // Getter for question
    public String getQuestion() {
        return question;
    }

    // Getter for answer
    public String getAnswer() {
        return answer;
    }

    // Setter for FAQ ID
    public void setFAQID(String faqID) {
        this.faqID = faqID;
    }

    // Setter for question
    public void setQuestion(String question) {
        this.question = question;
    }

    // Setter for answer
    public void setAnswer(String answer) {
        this.answer = answer;
    }

    // Override toString() method to provide a string representation of the FAQ object
    @Override
    public String toString() {
        return String.format("%s %s %s", faqID, question, answer);
    }
}
