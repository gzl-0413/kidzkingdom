/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/*import com.sun.xml.rpc.processor.modeler.j2ee.xml.string;*/
import java.io.File;
import java.io.IOException;
import java.util.Properties;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServlet;

/**
 *
 * @author USER
 */
public class SendEmail extends HttpServlet {
    
    public String getPTO() {
        Random rnd = new Random();
        int number = rnd.nextInt(999999);
        return String.format("%06d", number);
    }
    
    public boolean sendEmail(String email, String otp, String realPath, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        boolean test = false;
        System.out.println("Preparing to send email.");
        Properties properties = new Properties();

        properties.put("mail.smtp.ssl.trust", "*");
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");

        String myAccountEmail = "kidzkingdom26@gmail.com";
        String password = "nlzb nzat kvlf vrgr";

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(myAccountEmail, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(myAccountEmail));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(email));
            message.setSubject("User Email Verification - One-Time Password");
            MimeMultipart multipart = new MimeMultipart("related");
            BodyPart messageBodyPart = new MimeBodyPart();

            String htmlContent = "<html><head>"
                    + "<style>"
                    + "body { font-family: Arial, sans-serif; color: black;}"
                    + "p {font-size:16px;}"
                    + ".container { max-width: 600px; margin: 0 auto; padding: 20px;}"
                    + ".header { background-color: #f8f8f8; padding: 20px; text-align: center;}"
                    + ".logo { max-width: 100px; height: auto;}"
                    + ".title { color: #333; font-size: 25px;}"
                    + ".content { background-color: #ffffff; padding: 30px; border-radius: 10px;}"
                    + ".otp { background-color: #f0f0f0; padding: 10px; text-align: center; font-size: 24px;}"
                    + "</style>"
                    + "</head>"
                    + "<body>"
                    + "<div class='container'>"
                    + "<div class='header'>"
                    + "<img class='logo' src='cid:image' alt='Logo'>"
                    + "<h1 class='title'>User Email Verification - One-Time Password</h1>"
                    + "</div>"
                    + "<div class='content'>"
                    + "<p>Dear User,</p>"
                    + "<p>Your One-Time Password (OTP) for email verification is:</p>"
                    + "<div class='otp'>" + otp + "</div>"
                    + "<p>Please use this OTP to verify your email address. Note that this OTP is only valid for 5 minutes.</p>"
                    + "</div>"
                    + "</div>"
                    + "</body></html>";

            messageBodyPart.setContent(htmlContent, "text/html");
            multipart.addBodyPart(messageBodyPart);

            messageBodyPart = new MimeBodyPart();

            String getLogoPath = realPath + "\\web\\image\\logo.png";
            System.out.println("getLogoPath:" + getLogoPath);
            
            DataSource fds = new FileDataSource(getLogoPath);
            
            messageBodyPart.setDataHandler(new DataHandler(fds));
            messageBodyPart.setHeader("Content-ID", "<image>");

            multipart.addBodyPart(messageBodyPart);

            message.setContent(multipart);

            Transport.send(message);
            test = true;
            System.out.println("Message sent successfully");
        } catch (MessagingException ex) {
            System.out.println(ex);
            Logger.getLogger(MaintainUserStaffControl.class.getName()).log(Level.SEVERE, null, ex);
        }
        return test;
    }
}
