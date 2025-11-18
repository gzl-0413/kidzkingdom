/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.awt.*;
import static java.lang.System.out;
import java.util.*;
import javax.servlet.http.Cookie;
import javax.servlet.annotation.*;
import javax.servlet.http.*;
import java.nio.file.*;

import da.PicRating_DA;
import da.Rating_DA;
import domain.PicRating;
import domain.Rating;
import domain.UserStaff;
import domain.Product;
import domain.Order;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author User
 */
@MultipartConfig

public class MaintainRatingControl extends HttpServlet {

    private Rating_DA ratingDA = new Rating_DA();
    private PicRating_DA picRatingDA = new PicRating_DA();
    private Rating rating = new Rating();

    public Map<String, Map<Double, Integer>> ratingProductDashBoard(){
        return ratingDA.ratingProductDashBoard();
    }
    
    public Map.Entry<String, Map<Double, Integer>> findLowestRatingProduct(Map<String, Map<Double, Integer>> allrating){
        return ratingDA.findLowestRatingProduct(allrating);
    }
    
    public Map.Entry<String, Map<Double, Integer>> findHighestRatingProduct(Map<String, Map<Double, Integer>> allrating){
        return ratingDA.findHighestRatingProduct(allrating);
    }
    
    public boolean validRating(String orderID, String productID){
        return ratingDA.validRating(orderID, productID);
    }
    public int countRating() {
        return ratingDA.countRatingDashBoard();
    }

    public Map<Integer, Integer> retrieveAllRatings() {
        return ratingDA.retrieveAllRatings();
    }

    public double overallAvg() {
        return ratingDA.overallAvg();
    }

    public Rating[] getAllRecord() {
        return ratingDA.displayAllRating();
    }

    public Rating[] getRecordBasedUserID(String id) {
        return ratingDA.ratingBasedOnUserID(id);
    }

    public Rating getRecordBasedRatingID(String id) {
        return ratingDA.ratingBasedOnRatingID(id);
    }

    public boolean checkDateTime(LocalDateTime dateTime) {
        return rating.checkDateTime(dateTime);
    }

    public void delPicRecord(String id) {
        picRatingDA.delPicRating(id);
    }

    public PicRating[] getPicRating(String ratingID) {
        return picRatingDA.disPicBasedOnRatingID(ratingID);
    }

    public Rating[] searchRatingByRange(int star, String startDate, String endDate) {
        return ratingDA.searchRating(star, startDate, endDate);
    }

    public Rating[] searchRate(int star) {
        return ratingDA.searchRate(star);
    }

    public Rating[] searchDate(String startDate, String endDate) {
        return ratingDA.searchDate(startDate, endDate);
    }

    public Rating[] searchEndDate(String endDate) {
        return ratingDA.searchEndDate(endDate);
    }

    public Rating[] searchStartDate(String startDate) {
        return ratingDA.searchStartDate(startDate);
    }

    public Rating[] searchRateEndDate(int rate, String endDate) {
        return ratingDA.searchRateEndDate(rate, endDate);
    }

    public Rating[] searchRateStartDate(int rate, String startDate) {
        return ratingDA.searchRateStartDate(rate, startDate);
    }

    public Rating[] getRatingBasedOnProductID(String productID) {
        return ratingDA.ratingBasedOnProductID(productID);
    }

    public double getAverageRating(String productID) {
        Rating[] rating = ratingDA.ratingBasedOnProductID(productID);
        double avg = 5.0;
        double total = 0.0;
        if (rating != null && rating.length > 0) {
            for (int i = 0; i < rating.length; i++) {
                total += rating[i].getRate();
            }
            avg = (double) total / rating.length;
        }
        return avg;
    }

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet test_Control</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet test_Control at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println(request.getParameter("id"));
        String id = request.getParameter("id");
        ratingDA.deleteRating(id);
        picRatingDA.deleteRating(id);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("actions");

        if (action.equalsIgnoreCase("add")) {
            addRating(request, response);
        } else if (action.equalsIgnoreCase("update")) {
            updateRating(request, response);
        } else if (action.equalsIgnoreCase("updateReply")) {
            updateReply(request, response);
        } else if (action.equalsIgnoreCase("del")) {
            delReply(request, response);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

    private void addRating(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // get current folder directory
            //In "build" folder
            String realPath = getServletContext().getRealPath("");
            out.println(realPath);
            // go to image directory
            //it like cd../..
            // go to webtesting 
            for (int i = 0; i < 2; i++) {
                File currentDirectory = new File(realPath);
                out.println(currentDirectory);
                File parentDirectory = currentDirectory.getParentFile();
                realPath = parentDirectory.getAbsolutePath();
            }

            //go to web/images
            String uploadPath = realPath + "\\web\\image";
            System.out.print(uploadPath);
            // check the image forlder exist or not
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdir();
            }

            // save the pic with unique name and store the image file name in array
            ArrayList<PicRating> imageFileNames = new ArrayList<>();
            Collection<Part> parts = request.getParts();
            int i = 0;
            int star = Integer.parseInt(request.getParameter("rating"));
            String comment = null;
            if (request.getParameter("comment") != null) {
                comment = request.getParameter("comment");
            }
            String userId = null;
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals("UserID")) {
                        userId = cookie.getValue();
                        break;
                    }
                }
            }
            String prodId = request.getParameter("prodID");
            String orderId = request.getParameter("oid");
            UserStaff mem = new UserStaff(userId);
            Product prod = new Product(prodId);
            Order od = new Order(orderId);
            //Order order = new Order(orderId);
            Rating newRating = new Rating(comment, star, mem, prod, od);
            ratingDA.insertRating(newRating);
            if (parts != null) {
                for (Part part : parts) {
                    if (part.getName().startsWith("images")) {
                        String fileName = generateUniqueFileName(part);
                        saveFile(part, uploadPath, fileName);
                        PicRating picRating = new PicRating(fileName, newRating.getRatingID());
                        imageFileNames.add(picRating);
                    }
                    i++;

                    for (PicRating img : imageFileNames) {
                        picRatingDA.addNewPic(img);
                    }
                    response.setStatus(HttpServletResponse.SC_OK);
                }
            }
        } catch (HeadlessException ex) {

        }
    }

    private void updateRating(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // get current folder directory
            //In "build" folder
            String realPath = getServletContext().getRealPath("");
            out.println(realPath);
            // go to image directory
            //it like cd../..
            // go to webtesting 
            for (int i = 0; i < 2; i++) {
                File currentDirectory = new File(realPath);
                out.println(currentDirectory);
                File parentDirectory = currentDirectory.getParentFile();
                realPath = parentDirectory.getAbsolutePath();
            }

            //go to web/images
            String uploadPath = realPath + "\\web\\image";
            System.out.print(uploadPath);
            // check the image forlder exist or not
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdir();
            }

            // save the pic with unique name and store the image file name in array
            ArrayList<PicRating> imageFileNames = new ArrayList<>();
            Collection<Part> parts = request.getParts();
            String id = request.getParameter("ratingid");
            int i = 0;
            int star = Integer.parseInt(request.getParameter("rating"));
            String reply = getRecordBasedRatingID(id).getReply();
            String comment = request.getParameter("comment");
            if (request.getParameter("reply") != null) {
                reply = request.getParameter("reply");
            }
            Rating newRating = new Rating(id, comment, reply, star);
            ratingDA.updateRating(newRating);
            if (parts != null) {
                for (Part part : parts) {
                    if (part.getName().startsWith("images")) {
                        String fileName = generateUniqueFileName(part);
                        saveFile(part, uploadPath, fileName);
                        PicRating picRating = new PicRating(fileName, newRating.getRatingID());
                        imageFileNames.add(picRating);
                    }
                    i++;

                    for (PicRating img : imageFileNames) {
                        picRatingDA.addNewPic(img);
                    }
                    response.setStatus(HttpServletResponse.SC_OK);
                }
            }
        } catch (HeadlessException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void updateReply(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        try {
            String reply = request.getParameter("reply");
            String id = request.getParameter("ratingid");
            ratingDA.updateReply(reply, id);
            out.print("success");
        } catch (Exception ex) {
            out.print("Error updating reply: " + ex.getMessage());
        }
    }

    private void delReply(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/plain");
        PrintWriter out = response.getWriter();
        try {
            String id = request.getParameter("ratingid");
            if (id != null && !id.isEmpty()) { // Check if id is not null or empty
                ratingDA.updateReply(null, id); // Assuming null represents the deletion
                out.print("success");
            } else {
                out.print("Error: ratingid parameter is missing or empty");
            }
        } catch (Exception ex) {
            // Log the exception instead of printing the message directly to the response
            ex.printStackTrace(); // Or use a proper logging framework
            out.print("Error updating reply: " + ex.getMessage());
        } finally {
            out.flush(); // Ensure all data is sent to the client
            out.close(); // Close the PrintWriter
        }
    }

// get the uploaded file original name
    private String extractFileName(Part part) {
        String contentDisposition = part.getHeader("content-disposition");
        String[] tokens = contentDisposition.split(";");
        for (String token : tokens) {
            if (token.trim().startsWith("filename")) {
                return token.substring(token.indexOf('=') + 1).trim().replace("\"", "");
            }
        }
        return "";
    }

    // save the image into file
    private void saveFile(Part part, String filePath, String fileName) throws IOException {
        try (InputStream inputStream = part.getInputStream()) {
            Files.copy(inputStream, Paths.get(filePath, fileName), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    // generate the unique file name to avoid duplicate
    private String generateUniqueFileName(Part part) {
        //call the function extractFileName()
        String originalFileName = extractFileName(part);
        String fileExtension = originalFileName.substring(originalFileName.lastIndexOf('.'));
        return UUID.randomUUID().toString() + fileExtension;
    }

    private LocalDateTime convertStringToLocalDateTime(String dateTimeString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.parse(dateTimeString, formatter);
    }
}
