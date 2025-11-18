/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.*;
import java.util.*;
import java.time.*;
import java.time.format.*;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.*;
import javax.servlet.http.*;
import com.google.gson.*;

import da.DiscountDA;
import domain.Discount;
import domain.Product;
import domain.Pic;

import static java.lang.System.err;
import static java.lang.System.out;
import java.nio.file.*;

/**
 *
 * @author Yuki
 */

@MultipartConfig

public class MaintainDiscountControl extends HttpServlet {

    private DiscountDA discDA;
    private DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private MaintainProductControl prodCtrl;

    public MaintainDiscountControl() {
        prodCtrl = new MaintainProductControl();
        discDA = new DiscountDA();
    }

    public ArrayList<Discount> getAllDiscountRecord() {
        return discDA.getDiscList();
    }

    public ArrayList<Discount> getNowDiscount(){
        return discDA.getNowDiscout();
    }

    public Discount getDiscRecord(String id){
        return discDA.getDiscountRecord(id);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the
    // + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request  servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String content = request.getParameter("content");

        if(content.equalsIgnoreCase("searchDiscID")){
            searchDiscIDAction(request, response);
        } else if (content.equalsIgnoreCase("searchDiscDelivery")){
            searchDiscDeliveryAction(request, response);
        } else if (content.equalsIgnoreCase("deleteDisc")){
            deleteDiscAction(request, response);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    private void deleteDiscAction (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String discID = request.getParameter("discID");

        if(discDA.deleteDiscProd(discID)){
            if(discDA.deleteDisc(discID)){
                response.setStatus(HttpServletResponse.SC_OK);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().println("{}");
            }else {
                Gson gson = new Gson();
                String errMsg = gson.toJson(new ErrorObject("Sorry, unable to delete the discount"));
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().println(errMsg);
            }    
        } else {
            Gson gson = new Gson();
            String errMsg = gson.toJson(new ErrorObject("Sorry, unable to delete the discount"));
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println(errMsg);
        }
    }

    private void searchDiscDateAction (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String startDate = request.getParameter("startDate");
        String endDate = request.getParameter("endDate");
        String htmlCode = "";
        ArrayList<Discount> record = discDA.searchDiscDate(startDate, endDate);

        if(record.isEmpty()){
            htmlCode += "<tr>\n<td colspan='8'>Not Record Found</td>\n</tr>\n";
        } else {
            for(Discount disc: record){
                htmlCode += "<tr id='" + disc.getDiscID() + "' onclick='show(id);'>\n";
                htmlCode += "<td>" + disc.getDiscID() + "</td>\n";
                htmlCode += "<td><img class='discImg' src='../image/" + disc.getPic() + "' /></td>\n";
                htmlCode += "<td>" + disc.freeDeliveryStr() + "</td>\n";
                htmlCode += "<td>" + disc.getDiscPercentage() + "</td>\n";
                htmlCode += "<td>" + String.format("%.2f", disc.getMinSpend()) + "</td>\n";
                htmlCode += "<td>" + disc.dateStr(disc.getStartDate()) + "</td>\n";
                htmlCode += "<td>" + disc.dateStr(disc.getEndDate()) + "</td>\n";
                htmlCode += "<td>" + disc.getDiscProdList().size() + "</td>\n<tr>\n";
            }
        }
        String jsonString = new Gson().toJson(htmlCode);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(jsonString);
    }

    private void searchDiscDeliveryAction (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String opt = request.getParameter("freeDelivery");
        String htmlCode = "";
        ArrayList<Discount> record = discDA.searchDiscDelivery(opt);

        if(record.isEmpty()){
            htmlCode += "<tr>\n<td colspan='8'>Not Record Found</td>\n</tr>\n";
        } else {
            for(Discount disc: record){
                htmlCode += "<tr id='" + disc.getDiscID() + "' onclick='show(id);'>\n";
                htmlCode += "<td>" + disc.getDiscID() + "</td>\n";
                htmlCode += "<td><img class='discImg' src='../image/" + disc.getPic() + "' /></td>\n";
                htmlCode += "<td>" + disc.freeDeliveryStr() + "</td>\n";
                htmlCode += "<td>" + disc.getDiscPercentage() + "</td>\n";
                htmlCode += "<td>" + String.format("%.2f", disc.getMinSpend()) + "</td>\n";
                htmlCode += "<td>" + disc.dateStr(disc.getStartDate()) + "</td>\n";
                htmlCode += "<td>" + disc.dateStr(disc.getEndDate()) + "</td>\n";
                htmlCode += "<td>" + disc.getDiscProdList().size() + "</td>\n<tr>\n";
            }
        }
        String jsonString = new Gson().toJson(htmlCode);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(jsonString);
    }

    private void searchDiscIDAction (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String discID = request.getParameter("discID");
        String htmlCode = "";

        if(discID.equals("")){
            ArrayList<Discount> record = discDA.getDiscList();

            for(Discount disc: record){
                htmlCode += "<tr id='" + disc.getDiscID() + "' onclick='show(id);'>\n";
                htmlCode += "<td>" + disc.getDiscID() + "</td>\n";
                htmlCode += "<td><img class='discImg' src='../image/" + disc.getPic() + "' /></td>\n";
                htmlCode += "<td>" + disc.freeDeliveryStr() + "</td>\n";
                htmlCode += "<td>" + disc.getDiscPercentage() + "</td>\n";
                htmlCode += "<td>" + String.format("%.2f", disc.getMinSpend()) + "</td>\n";
                htmlCode += "<td>" + disc.dateStr(disc.getStartDate()) + "</td>\n";
                htmlCode += "<td>" + disc.dateStr(disc.getEndDate()) + "</td>\n";
                htmlCode += "<td>" + disc.getDiscProdList().size() + "</td>\n<tr>\n";
            }
        } else {
            Discount disc = discDA.getDiscountRecord(discID);
            if(disc != null) {
                htmlCode += "<tr id='" + disc.getDiscID() + "' onclick='show(id);'>\n";
                htmlCode += "<td>" + disc.getDiscID() + "</td>\n";
                htmlCode += "<td><img class='discImg' src='../image/" + disc.getPic() + "' /></td>\n";
                htmlCode += "<td>" + disc.freeDeliveryStr() + "</td>\n";
                htmlCode += "<td>" + disc.getDiscPercentage() + "</td>\n";
                htmlCode += "<td>" + String.format("%.2f", disc.getMinSpend()) + "</td>\n";
                htmlCode += "<td>" + disc.dateStr(disc.getStartDate()) + "</td>\n";
                htmlCode += "<td>" + disc.dateStr(disc.getEndDate()) + "</td>\n";
                htmlCode += "<td>" + disc.getDiscProdList().size() + "</td>\n<tr>\n";
            } else {
                htmlCode += "<tr>\n<td colspan='8'>Not Record Found</td>\n</tr>\n";
            }
        }

        String jsonString = new Gson().toJson(htmlCode);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(jsonString);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request  servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action.equalsIgnoreCase("selectProd")) {
            selectProdAction(request, response);
        } else if (action.equalsIgnoreCase("addDiscount")) {
            addDsicountAction(request, response);
        } else if (action.equalsIgnoreCase("searchDiscDate")){
            searchDiscDateAction(request, response);
        }  else if (action.equalsIgnoreCase("modifyPic")){
            modifyPicAction(request, response);
        } else if (action.equalsIgnoreCase("updateDisc")){
            updateDiscAction(request, response);
        } else if (action.equalsIgnoreCase("updateDiscProd")){
            updateDiscProdAction(request, response);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    private void updateDiscProdAction (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String[] discProd = request.getParameterValues("discProd");
        String discID = request.getParameter("discID");
        String picName = "", htmlCode = "", calStr;
        
        if(discDA.updateDiscProd(discProd, discID)){
            
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println("{}");
        } else {
            Gson gson = new Gson();
            String errMsg = gson.toJson(new ErrorObject("Sorry, unable to modify the discount product"));
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println(errMsg);
        }
    }

    private void updateDiscAction (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        ArrayList<String> error = discountValidation(request, response);

        if(error.isEmpty()){
            boolean freeDelivery = Boolean.parseBoolean(request.getParameter("deliveryFee"));
            int percentage = Integer.parseInt(request.getParameter("discPercentage"));
            double minSpend = Double.parseDouble(request.getParameter("minSpend"));
            LocalDate startDate = LocalDate.parse(request.getParameter("startDate"), dateFormat);
            LocalDate endDate = LocalDate.parse(request.getParameter("endDate"), dateFormat);
            String discID = request.getParameter("discID");

            Discount disc = discDA.getDiscountRecord(discID);
            disc.updateRecord(freeDelivery, percentage, minSpend, startDate, endDate);

            if(discDA.updateDisc(disc)){
                response.setStatus(HttpServletResponse.SC_OK);
            } else {
                response.setContentType("text/plain");
                PrintWriter out = response.getWriter();
                out.println("Sorry, unable to add new Discount Record");
                out.close();
            }
        } else {
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            for (String err : error) {
                out.println(err);
            }
            out.close();
        }
    }

    private void modifyPicAction (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        String discImg = "";
        String discID = request.getParameter("discID");
        Discount disc = discDA.getDiscountRecord(discID);
        
        if(disc != null){
            String realPath = getServletContext().getRealPath("");

            // go to image directory
            for (int i = 0; i < 2; i++) {
                File currentDirectory = new File(realPath);
                File parentDirectory = currentDirectory.getParentFile();
                realPath = parentDirectory.getAbsolutePath();
            }

            String uploadPath = realPath + "\\web\\image";

            // check the image forlder exist or not
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdir();
            }

            Collection<Part> parts = request.getParts();
            for (Part part : parts) {
                if (part.getName().startsWith("discImg")) { // pu the name for the parameter
                    String fileName = generateUniqueFileName(part); // generate unique file name
                    saveFile(part, uploadPath, fileName); // save the file into image file
                    discImg = fileName;                   
                }
            }

            if(discDA.updatePic(discID, discImg)){
                response.setStatus(HttpServletResponse.SC_OK);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().println("{}");
            } else {
                Gson gson = new Gson();
                String errMsg = gson.toJson(new ErrorObject("Sorry, unable to modify the promotion picture"));
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().println(errMsg);
            }
        } else {
            Gson gson = new Gson();
            String errMsg = gson.toJson(new ErrorObject("Sorry, unable to modify the promotion picture"));
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println(errMsg);
        }
    }

    private void addDsicountAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // get current folder directory
        String realPath = getServletContext().getRealPath("");

        // go to image directory
        for (int i = 0; i < 2; i++) {
            File currentDirectory = new File(realPath);
            File parentDirectory = currentDirectory.getParentFile();
            realPath = parentDirectory.getAbsolutePath();
        }

        String uploadPath = realPath + "\\web\\image";

        // check the image forlder exist or not
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdir();
        }

        ArrayList<String> error = discountValidation(request, response);
        ArrayList<Product> prodList = getDiscProd(request, response);

        if(prodList.isEmpty()){
            error.add("Discount Product cannot be empty. Please select discount product");
        }
        
        if(error.isEmpty()){
            boolean freeDelivery = Boolean.parseBoolean(request.getParameter("deliveryFee"));
            int percentage = Integer.parseInt(request.getParameter("discPercentage"));
            double minSpend = Double.parseDouble(request.getParameter("minSpend"));
            LocalDate startDate = LocalDate.parse(request.getParameter("startDate"), dateFormat);
            LocalDate endDate = LocalDate.parse(request.getParameter("endDate"), dateFormat);
            String discImg = "";
            Collection<Part> parts = request.getParts();
            for (Part part : parts) {
                if (part.getName().startsWith("discImg")) { // pu the name for the parameter
                    String fileName = generateUniqueFileName(part); // generate unique file name
                    saveFile(part, uploadPath, fileName); // save the file into image file
                    discImg = fileName;                   
                }
            }
            
            Discount disc = new Discount(freeDelivery, percentage, minSpend, startDate, endDate, discImg, prodList);
            if(!discDA.addNewDiscount(disc)){
                response.setContentType("text/plain");
                PrintWriter out = response.getWriter();
                out.println("Sorry, unable to add new Discount Record");
                out.close();
            } else {
                response.setStatus(HttpServletResponse.SC_OK);
            }
        } else {
            response.setContentType("text/plain");
            PrintWriter out = response.getWriter();
            for (String err : error) {
                out.println(err);
            }
            out.close();
        }
    }

    private ArrayList<Product> getDiscProd(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        String[] discProcIDList = (String[]) session.getAttribute("discProd");
        ArrayList<Product> prodList = new ArrayList<>();
        if(discProcIDList != null){
            for (String id : discProcIDList) {
                prodList.add(prodCtrl.getProductRecord(id));
            }
        }
        return prodList;
    }

    // get the uploaded file name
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
        String originalFileName = extractFileName(part);
        String fileExtension = originalFileName.substring(originalFileName.lastIndexOf('.'));
        return UUID.randomUUID().toString() + fileExtension;
    }

    private ArrayList<String> discountValidation(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<String> error = new ArrayList<>();        
            
        try {
            int percentage = Integer.parseInt(request.getParameter("discPercentage"));
        } catch (NumberFormatException ex) {
            error.add("Discount Percentage (%) must be integer value");
        }
        
        try {
            double minSpend = Double.parseDouble(request.getParameter("minSpend"));
        } catch (NumberFormatException ex) {
            error.add("Minimum Spend (RM) must be double value");
        }

        try{
            LocalDate startDate = LocalDate.parse(request.getParameter("startDate"), dateFormat);
            LocalDate endDate = LocalDate.parse(request.getParameter("endDate"), dateFormat);
        } catch (DateTimeException ex){
            error.add("Please enter a valid date for Discount Start Date and Discount End Date");
        }

        LocalDate startDate = LocalDate.parse(request.getParameter("startDate"), dateFormat);
        LocalDate endDate = LocalDate.parse(request.getParameter("endDate"), dateFormat);

        if(startDate.isBefore(LocalDate.now()) || startDate.isEqual(LocalDate.now())){
            error.add("Discount Start Date cannot same as or before today date");
        } 
        if (endDate.isBefore(startDate)){
            error.add("Discount End Date cannot before the Discount Start Date");
        } 
        
        return error;
    }

    private void selectProdAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String[] discProd = request.getParameterValues("discProd");
        String picName = "", htmlCode = "", calStr;
        HttpSession session = request.getSession();
        session.removeAttribute("discProd");
        session.setAttribute("discProd", discProd);
        response.setStatus(HttpServletResponse.SC_OK);

        htmlCode += "<table class='record-table' id='display-prod'>\n";
        htmlCode += "<thead>\n<tr>\n<th>Product ID</th>\n<th>Product Picture</th>\n";
        htmlCode += "<th style='width: 350px;'>Product Name</th>\n</tr>\n</thead>\n<tbody>\n";

        for(String prodID : discProd){
            Product prod = prodCtrl.getProductRecord(prodID);
            for(Pic pic : prod.getPicList()){
                if(pic.getMainImg()){
                    picName = pic.getPicName();
                }
            }
            htmlCode += "<tr>\n<td>" + prod.getProductID() + "</td>\n<td>";
            htmlCode += "<img class='prod-img' src='../image/" + picName + "' /></td>\n";
            htmlCode += "<td>" + prod.getProductName() + "</td>\n</tr>\n";
        }
        htmlCode += "</tbody>\n</table>";

        calStr = discProd.length + " Product(s) Selected";

        JsonObject jsonResponse = new JsonObject();
        jsonResponse.addProperty("prod", htmlCode);
        jsonResponse.addProperty("calStr", calStr);

        response.setContentType("application/json");
        response.getWriter().write(new Gson().toJson(jsonResponse));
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

    public Discount getDiscountRecordDet(String discountID){
        return discDA.getDiscountRecord(discountID);
    }
    
    public ArrayList<String> getDiscountList(String productID){
        return discDA.getBasedOnProductID(productID);
    }
}
