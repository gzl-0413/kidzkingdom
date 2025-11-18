/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.*;
import java.io.*;

import static java.lang.System.err;
import static java.lang.System.out;
import java.util.*;
import java.util.Locale.*;

import javax.servlet.annotation.*;
import javax.servlet.http.*;
import org.apache.commons.fileupload.*;
import org.apache.commons.fileupload.disk.*;
import org.apache.commons.fileupload.servlet.*;
import org.apache.commons.io.IOUtils;
import java.nio.file.*;
import org.apache.commons.lang3.*;

import da.ProductDA;
import domain.Category;
import domain.Product;
import domain.Pic;
import domain.Discount;

/**
 *
 * @author Yuki
 */
@WebServlet(urlPatterns = {"/customer/searchProduct"})
@MultipartConfig

public class MaintainProductControl extends HttpServlet {

    private ProductDA productDA;
    private MaintainDiscountControl discCrtl;
    private int maxLength;

    public MaintainProductControl() {
        productDA = new ProductDA();
    }

    public ArrayList<Category> getAllRecord() {
        return productDA.getCategoryList();
    }

    public Product getProductRecord(String id) {
        return productDA.getProductRecord(id);
    }

    public Category getCategoryRecordFromID(String id) {
        return productDA.getCategoryRecordFromID(id);
    }

    public Category getCategoryRecordFromProduct(String id) {
        return productDA.getCategoryRecordFromProduct(id);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the
    // + sign on the left to edit the code.">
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
        String content = request.getParameter("content");

        if (content.equalsIgnoreCase("category")) {
            getCategoryRequest(request, response);
        } else if (content.equalsIgnoreCase("prodSearch")) {
            prodSearchAction(request, response);
        } else if (content.equalsIgnoreCase("deleteProd")) {
            deleteProdAction(request, response);
        } else if (content.equalsIgnoreCase("searchProdID")) {
            searchProdIDAction(request, response);
        } else if (content.equalsIgnoreCase("searchDiscProdID")) {
            searchDiscProdIDAction(request, response);
        } else if (content.equalsIgnoreCase("searchCtgID")) {
            searchCtgIDAction(request, response);
        } else if (content.equalsIgnoreCase("deleteCtg")) {
            deleteCtgAction(request, response);
        } else if (content.equalsIgnoreCase("discProdSearch")) {
            discProdSearchAction(request, response);
        } else if (content.equalsIgnoreCase("searchFromIDName")) {
            searchFromIDNameAction(request, response);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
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
        String action = request.getParameter("action");

        if (action.equalsIgnoreCase("addCategory")) {
            addCategoryAction(request, response);
        } else if (action.equalsIgnoreCase("addProduct")) {
            addProductAction(request, response);
        } else if (action.equalsIgnoreCase("search")) {
            searchFunction(request, response);
        } else if (action.equalsIgnoreCase("updateProd")) {
            updateProdAction(request, response);
        } else if (action.equalsIgnoreCase("modifyPic")) {
            modifyPicAction(request, response);
        } else if (action.equalsIgnoreCase("updateCtg")) {
            updateCtgAction(request, response);
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    private void searchFromIDNameAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String search = request.getParameter("search");
        discCrtl = new MaintainDiscountControl();
        maxLength = 85;
        ArrayList<Discount> discList;
        String htmlCode = "", picName = "";
        boolean nowDisc;
        ArrayList<Product> record = productDA.searchFromIDName(search);

        if (record.isEmpty()) {
            htmlCode += "<div id='empty-list'>\n";
            htmlCode += "<b >Sorry, Not Product Found </b> <br/>\n</div>\n";
        } else {
            for (Product prod : record) {
                String displayStr = StringUtils.abbreviate(prod.getProductName(), maxLength);
                for (Pic pic : prod.getPicList()) {
                    if (pic.getMainImg()) {
                        picName = pic.getPicName();
                    }
                }
                htmlCode += "<div class='card' id='" + prod.getProductID() + "' onclick='selected(id);'>\n";
                htmlCode += "<img src='../image/" + picName + "' class='card-img-top' alt='" + prod.getProductName()
                        + "'/>\n";
                htmlCode += "<div class='card-body'>\n";
                htmlCode += "<h2 class='card-title'>" + displayStr;
                if (prod.getProductName().length() > maxLength) {
                    htmlCode += "...";
                }
                htmlCode += "</h2>\n";

                discList = discCrtl.getNowDiscount();
                if (!discList.isEmpty()) {
                    for (Discount disc : discCrtl.getNowDiscount()) {
                        nowDisc = false;
                        for (Product discProd : disc.getDiscProdList()) {
                            if (discProd.getProductID().equals(prod.getProductID())) {
                                double discPrice = prod.getPrice() * (double) disc.getDiscPercentage() / 100.0;
                                htmlCode += "<span class='orgPrice'>RM " + String.format("%.2f", prod.getPrice())
                                        + "</span>\n";
                                htmlCode += "<p class='card-text' id='discount'>RM "
                                        + String.format("%.2f", prod.getPrice() - discPrice) + "</p>\n";
                                nowDisc = true;
                            }
                        }
                        if (!nowDisc) {
                            htmlCode += "<p class='card-text'>RM " + String.format("%.2f", prod.getPrice()) + "</p>\n";
                        }
                    }
                } else {
                    htmlCode += "<p class='card-text'>RM " + String.format("%.2f", prod.getPrice()) + "</p>\n";
                }
                htmlCode += "</div>\n</div>\n";
            }
        }
        response.getWriter().write(htmlCode);
    }

    private void searchDiscProdIDAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String discID = request.getParameter("discID");
        String prodID = request.getParameter("prodID");
        Product product = productDA.getProductRecord(prodID);
        String htmlCode = "", picName = "";

        if (!product.getProductID().equals("")) {
            for (Pic pic : product.getPicList()) {
                if (pic.getMainImg()) {
                    picName = pic.getPicName();
                }
            }
            htmlCode += "<tr onclick='tickCheckBox(this)'>\n<td>\n";
            if (!discID.equals("")) {
                boolean found = false;
                discCrtl = new MaintainDiscountControl();
                Discount disc = discCrtl.getDiscRecord(discID);
                for (Product discProd : disc.getDiscProdList()) {
                    if (discProd.getProductID().equals(product.getProductID())) {
                        htmlCode += "<input type='checkbox' class='discProd' nama='discProd' id='" + product.getProductID() + "' value='" + product.getProductID() + "' checked />\n";
                        found = true;
                    }
                }
                if (!found) {
                    htmlCode += "<input type='checkbox' class='discProd' nama='discProd' id='" + product.getProductID() + "' value='" + product.getProductID() + "' />\n";
                }
            } else {
                htmlCode += "<input type='checkbox' class='discProd' nama='discProd' id='" + product.getProductID() + "' value='" + product.getProductID() + "' />\n";
            }
            htmlCode += "</td>\n<td>" + product.getProductID() + "</td>\n";
            htmlCode += "<td>" + product.getProductName() + "</td>\n";
            htmlCode += "<td><img class='prod-img' src='../image/" + picName + "' alt='" + product.getProductName() + "' /></td>\n";
            htmlCode += "<td>" + String.format("%.2f", product.getPrice()) + "</td>\n";
            htmlCode += "<td>" + product.ageGroupStr(product.getAgeGroup()) + "</td>\n</tr>\n";
        } else if (prodID.equals("")) {
            ArrayList<Product> record = productDA.getAllProduct();

            for (Product prod : record) {
                for (Pic pic : prod.getPicList()) {
                    if (pic.getMainImg()) {
                        picName = pic.getPicName();
                    }
                }
                htmlCode += "<tr onclick='tickCheckBox(this)'>\n<td>\n";
                if (!discID.equals("")) {
                    boolean found = false;
                    discCrtl = new MaintainDiscountControl();
                    Discount disc = discCrtl.getDiscRecord(discID);
                    for (Product discProd : disc.getDiscProdList()) {
                        if (discProd.getProductID().equals(prod.getProductID())) {
                            htmlCode += "<input type='checkbox' class='discProd' nama='discProd' id='" + prod.getProductID() + "' value='" + prod.getProductID() + "' checked />\n";
                            found = true;
                        }
                    }
                    if (!found) {
                        htmlCode += "<input type='checkbox' class='discProd' nama='discProd' id='" + prod.getProductID() + "' value='" + prod.getProductID() + "' />\n";
                    }
                } else {
                    htmlCode += "<input type='checkbox' class='discProd' nama='discProd' id='" + prod.getProductID() + "' value='" + prod.getProductID() + "' />\n";
                }
                htmlCode += "</td>\n<td>" + prod.getProductID() + "</td>\n";
                htmlCode += "<td>" + prod.getProductName() + "</td>\n";
                htmlCode += "<td><img class='prod-img' src='../image/" + picName + "' alt='" + prod.getProductName() + "' /></td>\n";
                htmlCode += "<td>" + String.format("%.2f", prod.getPrice()) + "</td>\n";
                htmlCode += "<td>" + prod.ageGroupStr(prod.getAgeGroup()) + "</td>\n</tr>\n";
            }
        } else {
            htmlCode += "<tr>\n<td colspan='6'>Not Product Found</td>\n</tr>\n";
        }

        String jsonString = new Gson().toJson(htmlCode);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(jsonString);
    }

    private void discProdSearchAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String ctgID = request.getParameter("category");
        String ageGroup = request.getParameter("ageGroup");
        String price = request.getParameter("price");
        String discID = request.getParameter("discID");
        String htmlCode = "", picName = "";
        ArrayList<Product> record = new ArrayList<>();

        if (ctgID.equals("*") && ageGroup.equals("*") && price.equals("*")) {
            record = productDA.getAllProduct();
        } else {
            record = productDA.searchProduct(ctgID, ageGroup, price);
        }

        if (!record.isEmpty()) {
            for (Product prod : record) {
                for (Pic pic : prod.getPicList()) {
                    if (pic.getMainImg()) {
                        picName = pic.getPicName();
                    }
                }
                htmlCode += "<tr onclick='tickCheckBox(this)'>\n<td>\n";
                if (!discID.equals("")) {
                    boolean found = false;
                    discCrtl = new MaintainDiscountControl();
                    Discount disc = discCrtl.getDiscRecord(discID);
                    for (Product discProd : disc.getDiscProdList()) {
                        if (discProd.getProductID().equals(prod.getProductID())) {
                            htmlCode += "<input type='checkbox' class='discProd' nama='discProd' id='" + prod.getProductID() + "' value='" + prod.getProductID() + "' checked />\n";
                            found = true;
                        }
                    }
                    if (!found) {
                        htmlCode += "<input type='checkbox' class='discProd' nama='discProd' id='" + prod.getProductID() + "' value='" + prod.getProductID() + "' />\n";
                    }
                } else {
                    htmlCode += "<input type='checkbox' class='discProd' nama='discProd' id='" + prod.getProductID() + "' value='" + prod.getProductID() + "' />\n";
                }
                htmlCode += "</td>\n<td>" + prod.getProductID() + "</td>\n";
                htmlCode += "<td>" + prod.getProductName() + "</td>\n";
                htmlCode += "<td><img class='prod-img' src='../image/" + picName + "' alt='" + prod.getProductName() + "' /></td>\n";
                htmlCode += "<td>" + String.format("%.2f", prod.getPrice()) + "</td>\n";
                htmlCode += "<td>" + prod.ageGroupStr(prod.getAgeGroup()) + "</td>\n</tr>\n";
            }
        } else {
            htmlCode += "<tr>\n<td colspan='6'>Not Product Found</td>\n</tr>\n";
        }

        String jsonString = new Gson().toJson(htmlCode);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(jsonString);
    }

    private void deleteCtgAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String ctgID = request.getParameter("ctgID");

        if (productDA.deleteCtg(ctgID)) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println("{}");
        } else {
            Gson gson = new Gson();
            String errMsg = gson.toJson(new ErrorObject("Sorry, unable to delete the category"));
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println(errMsg);
        }
    }

    private void updateCtgAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String ctgID = request.getParameter("ctgID");
        String ctgName = request.getParameter("ctgName");
        String action = request.getParameter("action");

        String error = nameValidation(ctgName, "category", action);

        if (error.equals("")) {
            Category ctg = productDA.getCategoryRecordFromID(ctgID);
            if (ctg == null) {
                Gson gson = new Gson();
                String errMsg = gson.toJson(new ErrorObject("Sorry, unable to modify the category"));
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().println(errMsg);
            } else {
                ctg.setCategoryName(ctgName);
                if (productDA.updateCtg(ctg)) {
                    response.setStatus(HttpServletResponse.SC_OK);
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().println("{}");
                } else {
                    Gson gson = new Gson();
                    String errMsg = gson.toJson(new ErrorObject("Sorry, unable to modify the category"));
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().println(errMsg);
                }
            }
        } else {
            Gson gson = new Gson();
            String errMsg = gson.toJson(new ErrorObject(error));
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println(errMsg);
        }
    }

    private void searchCtgIDAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String ctgID = request.getParameter("ctgID");
        String htmlCode = "";
        ArrayList<Category> record = productDA.searchCtgIDName(ctgID);

        if (!record.isEmpty()) {
            for (Category ctg : record) {
                htmlCode += "<tr id='" + ctg.getCategoryID() + "' onclick='show(id);'>\n";
                htmlCode += "<td>" + ctg.getCategoryID() + "</td>\n";
                htmlCode += "<td>" + ctg.getCategoryName() + "</td>\n";
                htmlCode += "<td>" + ctg.getProductList().size() + "</td>\n</tr>\n";
            }
        } else {
            htmlCode += "<tr>\n<td colspan='3'>Not Record Found</td>\n</tr>\n";
        }

        String jsonString = new Gson().toJson(htmlCode);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(jsonString);
    }

    private void searchProdIDAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String prodID = request.getParameter("prodID");
        ArrayList<Product> record = productDA.searchFromIDName(prodID);
        String htmlCode = "", picName = "";
        maxLength = 70;

        if (!record.isEmpty()) {
            for (Product prod : record) {
                String displayStr = StringUtils.abbreviate(prod.getProductName(), maxLength);
                for (Pic pic : prod.getPicList()) {
                    if (pic.getMainImg()) {
                        picName = pic.getPicName();
                    }
                }
                htmlCode += "<div class='card' id='" + prod.getProductID() + "' onclick='selected(id);'>\n";
                htmlCode += "<img src='../image/" + picName + "' class='card-img-top' alt='" + prod.getProductName()
                        + "'/>\n";
                htmlCode += "<div class='card-body'>\n";
                htmlCode += "<h2 class='card-title'>" + prod.getProductID() + "</h2>\n";
                htmlCode += "<p class='card-content'>" + displayStr;
                if (prod.getProductName().length() > maxLength) {
                    htmlCode += "...";
                }
                htmlCode += "</p>\n";
                htmlCode += "</div>\n</div>\n";
            }
        } else {
            htmlCode += "<br/> <b id='empty-list'>\n";
            htmlCode += "Sorry, Not Product Found</b> <br/>\n";
        }

        String jsonString = new Gson().toJson(htmlCode);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(jsonString);
    }

    private void modifyPicAction(HttpServletRequest request, HttpServletResponse response)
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

        String prodID = request.getParameter("prodID");
        ArrayList<Pic> imageFileNames = new ArrayList<>();
        Collection<Part> parts = request.getParts();
        for (Part part : parts) {
            if (part.getName().startsWith("mainImg")) { // pu the name for the parameter
                String fileName = generateUniqueFileName(part); // generate unique file name
                saveFile(part, uploadPath, fileName); // save the file into image file
                imageFileNames.add(new Pic(fileName, true)); // add the image file name into array
            }
            if (part.getName().startsWith("images")) {
                String fileName = generateUniqueFileName(part);
                saveFile(part, uploadPath, fileName);
                imageFileNames.add(new Pic(fileName, false));
            }
        }

        Product prod = productDA.getProductRecord(prodID);
        ArrayList<Pic> picList = prod.getPicList();
        int num = 0, i = 0;

        if (picList.size() >= imageFileNames.size()) {
            Iterator<Pic> iterator = picList.iterator();
            while (iterator.hasNext()) {
                Pic pic = iterator.next();
                if (i >= imageFileNames.size()) {
                    if (productDA.deleteOnePic(pic.getPicID())) {
                        iterator.remove();
                        i++;
                    } else {
                        response.setContentType("text/plain");
                        response.setCharacterEncoding("UTF-8");
                        response.getWriter().write("Error: Sorry, unable to add the product picture");
                    }
                } else {
                    pic.setName(imageFileNames.get(i).getPicName());
                    pic.setMainImg(imageFileNames.get(i).getMainImg());
                    i++;
                }
            }

            prod.setPic(picList);
            Pic.setNextID(imageFileNames.get(0).getPicID());

            for (Pic img : picList) {
                if (!productDA.updateProdPic(prodID, img)) {
                    Gson gson = new Gson();
                    String errMsg = gson.toJson(new ErrorObject("Sorry, unable to modify the product picture"));
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().println(errMsg);
                }
            }
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            String lastID = "";
            ArrayList<Pic> newPic = new ArrayList<>();
            for (Pic pic : picList) {
                picList.get(i).setName(imageFileNames.get(i).getPicName());
                picList.get(i).setMainImg(imageFileNames.get(i).getMainImg());
                i++;
            }

            for (Pic img : picList) {
                if (!productDA.updateProdPic(prodID, img)) {
                    Gson gson = new Gson();
                    String errMsg = gson.toJson(new ErrorObject("Sorry, unable to modify the product picture"));
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().println(errMsg);
                }
            }

            for (Pic img : imageFileNames) {
                if (i < imageFileNames.size()) {
                    Pic pic = new Pic(imageFileNames.get(num).getPicID(), imageFileNames.get(i).getPicName(),
                            imageFileNames.get(i).getMainImg());
                    newPic.add(pic);
                    num++;
                    i++;
                    lastID = pic.getPicID();
                }
            }

            for (Pic img : newPic) {
                if (!productDA.addNewPic(img, prodID)) {
                    Gson gson = new Gson();
                    String errMsg = gson.toJson(new ErrorObject("Sorry, unable to modify the product picture"));
                    response.setContentType("application/json");
                    response.setCharacterEncoding("UTF-8");
                    response.getWriter().println(errMsg);
                }
            }

            picList.addAll(newPic);
            prod.setPic(picList);
            Pic.setNextID(lastID);
            response.setStatus(HttpServletResponse.SC_OK);
        }
    }

    private void deleteProdAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String prodID = request.getParameter("prodID");
        String ctgID = request.getParameter("ctgID");

        if (productDA.deleteProduct(prodID, ctgID)) {
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println("{}");
        } else {
            Gson gson = new Gson();
            String errMsg = gson.toJson(new ErrorObject("Sorry, unable to delete the product"));
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println(errMsg);
        }
    }

    private void updateProdAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ArrayList<String> error = productValidation(request, response);

        if (error.isEmpty()) {
            String productName = request.getParameter("productName");
            String productDesc = request.getParameter("productDescription");
            String categoryID = request.getParameter("category");
            String price = request.getParameter("price");
            String stock = request.getParameter("stock");
            String ageGroup = request.getParameter("ageGroup");
            String prodID = request.getParameter("prodID");
            String oldCtg = request.getParameter("oldCtg");
            Product prod = new Product(prodID, productName, productDesc, price, stock, ageGroup);

            if (productDA.updateProduct(prod, categoryID, oldCtg)) {
                response.setStatus(HttpServletResponse.SC_OK);
            } else {
                Gson gson = new Gson();
                String errMsg = gson.toJson(new ErrorObject("Sorry, unable to modify the product"));
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().println(errMsg);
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

    private void prodSearchAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String ctgID = request.getParameter("category");
        String ageGroup = request.getParameter("ageGroup");
        String price = request.getParameter("price");
        String htmlCode = "", picName = "";
        ArrayList<Product> record = new ArrayList<>();
        maxLength = 70;

        if (ctgID.equals("*") && ageGroup.equals("*") && price.equals("*")) {
            record = productDA.getAllProduct();
        } else {
            record = productDA.searchProduct(ctgID, ageGroup, price);
        }

        if (!record.isEmpty()) {
            for (Product prod : record) {
                String displayStr = StringUtils.abbreviate(prod.getProductName(), maxLength);
                for (Pic pic : prod.getPicList()) {
                    if (pic.getMainImg()) {
                        picName = pic.getPicName();
                    }
                }
                htmlCode += "<div class='card' id='" + prod.getProductID() + "' onclick='selected(id);'>\n";
                htmlCode += "<img src='../image/" + picName + "' class='card-img-top' alt='" + prod.getProductName()
                        + "'/>\n";
                htmlCode += "<div class='card-body'>\n";
                htmlCode += "<h2 class='card-title'>" + prod.getProductID() + "</h2>\n";
                htmlCode += "<p class='card-content'>" + displayStr;
                if (prod.getProductName().length() > maxLength) {
                    htmlCode += "...";
                }
                htmlCode += "</p>\n";
                htmlCode += "</div>\n</div>\n";
            }
        } else {
            htmlCode += "<br/> <b id='empty-list'>\n";
            htmlCode += "Sorry, Not Product Found</b> <br/>\n";
        }

        String jsonString = new Gson().toJson(htmlCode);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(jsonString);
    }

    private void searchFunction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        discCrtl = new MaintainDiscountControl();
        maxLength = 85;
        ArrayList<Discount> discList;
        String[] ctgSelect = request.getParameterValues("category");
        String[] ageSelect = request.getParameterValues("ageGroup");
        String[] priceSelect = request.getParameterValues("price");

        ArrayList<Product> record = new ArrayList<>();
        boolean nowDisc;
        Set<String> uniqueProductIds = new HashSet<>();
        String htmlCode = "", picName = "", priceStr = "", ctgStr, ageStr;

        if (ctgSelect[0].equals("") && ageSelect[0].equals("") && priceSelect[0].equals("")) {
            htmlCode += "<div id='empty-list'>\n";
            htmlCode += "<b >Sorry, Not Product Found </b> <br/>\n</div>\n";
        } else {
            if (ctgSelect[0].equals("*") && ageSelect[0].equals("*") && priceSelect[0].equals("*")) {
                record = productDA.getAllProduct();
            } else {
                record.addAll(productDA.searchCategoryAgePrice(ctgSelect, ageSelect, priceSelect));
            }

            for (Product prod : record) {
                String displayStr = StringUtils.abbreviate(prod.getProductName(), maxLength);
                for (Pic pic : prod.getPicList()) {
                    if (pic.getMainImg()) {
                        picName = pic.getPicName();
                    }
                }
                htmlCode += "<div class='card' id='" + prod.getProductID() + "' onclick='selected(id);'>\n";
                htmlCode += "<img src='../image/" + picName + "' class='card-img-top' alt='" + prod.getProductName()
                        + "'/>\n";
                htmlCode += "<div class='card-body'>\n";
                htmlCode += "<h2 class='card-title'>" + displayStr;
                if (prod.getProductName().length() > maxLength) {
                    htmlCode += "...";
                }
                htmlCode += "</h2>\n";

                discList = discCrtl.getNowDiscount();
                if (!discList.isEmpty()) {
                    for (Discount disc : discCrtl.getNowDiscount()) {
                        nowDisc = false;
                        for (Product discProd : disc.getDiscProdList()) {
                            if (discProd.getProductID().equals(prod.getProductID())) {
                                double discPrice = prod.getPrice() * (double) disc.getDiscPercentage() / 100.0;
                                htmlCode += "<span class='orgPrice'>RM " + String.format("%.2f", prod.getPrice())
                                        + "</span>\n";
                                htmlCode += "<p class='card-text' id='discount'>RM "
                                        + String.format("%.2f", prod.getPrice() - discPrice) + "</p>\n";
                                nowDisc = true;
                            }
                        }
                        if (!nowDisc) {
                            htmlCode += "<p class='card-text'>RM " + String.format("%.2f", prod.getPrice()) + "</p>\n";
                        }
                    }
                } else {
                    htmlCode += "<p class='card-text'>RM " + String.format("%.2f", prod.getPrice()) + "</p>\n";
                }
                htmlCode += "</div>\n</div>\n";
            }
        }

        response.getWriter().write(htmlCode);
    }

    private void addProductAction(HttpServletRequest request, HttpServletResponse response)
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

        ArrayList<String> error = productValidation(request, response);

        if (error.isEmpty()) {
            String productName = request.getParameter("productName");
            String productDesc = request.getParameter("productDescription");
            String categoryID = request.getParameter("category");
            Double price = Double.parseDouble(request.getParameter("price"));
            int stock = Integer.parseInt(request.getParameter("stock"));
            int ageGroup = Integer.parseInt(request.getParameter("ageGroup"));

            // save the pic with unique name and store the image file name in array
            ArrayList<Pic> imageFileNames = new ArrayList<>();
            Collection<Part> parts = request.getParts();
            for (Part part : parts) {
                if (part.getName().startsWith("mainImg")) { // pu the name for the parameter
                    String fileName = generateUniqueFileName(part); // generate unique file name
                    saveFile(part, uploadPath, fileName); // save the file into image file
                    imageFileNames.add(new Pic(fileName, true)); // add the image file name into array
                }
                if (part.getName().startsWith("images")) {
                    String fileName = generateUniqueFileName(part);
                    saveFile(part, uploadPath, fileName);
                    imageFileNames.add(new Pic(fileName, false));
                }
            }

            Product prod = new Product(productName, productDesc, price, stock, ageGroup, imageFileNames);
            if (productDA.addNewProduct(prod, categoryID)) {
                for (Pic img : imageFileNames) {
                    if (!productDA.addNewPic(img, prod.getProductID())) {
                        response.setContentType("text/plain");
                        PrintWriter out = response.getWriter();
                        out.println("Sorry, unable to add new product picture");
                        out.close();
                    }
                }
                response.setStatus(HttpServletResponse.SC_OK);
            } else {
                response.setContentType("text/plain");
                PrintWriter out = response.getWriter();
                out.println("Sorry, unable to add the New Product");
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

    private ArrayList<String> productValidation(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<String> error = new ArrayList<>();
        String productName = request.getParameter("productName");
        String productDesc = request.getParameter("productDescription");
        String categoryID = request.getParameter("category");
        String action = request.getParameter("action");

        String err = nameValidation(productName, "product", action);
        if (!err.equals("")) {
            error.add(err);
        }

        if (productDesc.length() > 32700) {
            error.add("Product Description is too long. Please make it shorter");
        }

        boolean exist = false;
        for (Category ctg : productDA.getCategoryList()) {
            if (ctg.getCategoryID().equals(categoryID)) {
                exist = true;
            }
        }

        if (exist == false) {
            error.add("Unable to find the Category");
        }

        try {
            Double price = Double.parseDouble(request.getParameter("price"));
        } catch (NumberFormatException ex) {
            error.add("Product Price must be double value");
        }

        try {
            int stock = Integer.parseInt(request.getParameter("stock"));
        } catch (NumberFormatException ex) {
            error.add("Balance in Stock must be integer value");
        }

        try {
            int ageGroup = Integer.parseInt(request.getParameter("ageGroup"));
            if (ageGroup < 1 || ageGroup > 4) {
                error.add("Invalid value in Age Group");
            }
        } catch (NumberFormatException ex) {
            error.add("Invalid value in Age Group");
        }

        return error;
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

    private void addCategoryAction(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String categoryName = request.getParameter("newCategory");
        String action = request.getParameter("action");
        String error = nameValidation(categoryName, "category", action);

        if (error.equals("")) {
            if (productDA.addNewCategory(categoryName)) {
                response.setStatus(HttpServletResponse.SC_OK);
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().println("{}");
            } else {
                Gson gson = new Gson();
                String errMsg = gson.toJson(new ErrorObject("Sorry, unable to add new category"));
                response.setContentType("application/json");
                response.setCharacterEncoding("UTF-8");
                response.getWriter().println(errMsg);
            }

        } else {
            Gson gson = new Gson();
            String errMsg = gson.toJson(new ErrorObject(error));
            response.setContentType("application/json");
            response.setCharacterEncoding("UTF-8");
            response.getWriter().println(errMsg);
        }
    }

    private String nameValidation(String name, String type, String action) {
        String existName, error;
        String ctgPattern = "^C\\d.*";
        String prodPattern = "^P\\d.*";

        if (type.equalsIgnoreCase("category")) {
            if (name.equalsIgnoreCase(null) || name.equalsIgnoreCase("") || name.isEmpty()) {
                error = "Category Name cannot be empty. Please entry a New Category Name";
                return error;
            } else if (name.matches(ctgPattern)) {
                error = "Category Name cannot be start with 'C' followed by a digit. Please try another Category Name";
                return error;
            } else if (name.length() > 100) {
                error = "Category Name is too long. Please make it shorter";
                return error;
            } else {
                for (Category ctg : productDA.getCategoryList()) {
                    existName = ctg.getCategoryName();
                    if (existName.equalsIgnoreCase(name)) {
                        error = "Category Name already exist. Please change another Category Name";
                        return error;
                    }
                }
            }
        } else if (type.equalsIgnoreCase("product")) {
            if (name.equalsIgnoreCase(null) || name.equalsIgnoreCase("") || name.isEmpty()) {
                error = "Product Name cannot be empty. Please entry a New Product Name";
                return error;
            } else if (name.matches(prodPattern)) {
                error = "Product Name cannot be start with 'P' followed by a digit. Please try another Product Name";
                return error;
            } else if (name.length() > 500) {
                error = "Product Name is too long. Please make it shorter";
                return error;
            } else {
                if (!action.equalsIgnoreCase("updateProd")) {
                    for (Category ctg : productDA.getCategoryList()) {
                        if (ctg.getProductList() != null) {
                            for (Product prod : ctg.getProductList()) {
                                existName = prod.getProductName();
                                if (existName.equalsIgnoreCase(name)) {
                                    error = "Product name already exist. Please change another Product Name";
                                    return error;
                                }
                            }
                        }
                    }
                }
            }
        }
        return "";
    }

    private void getCategoryRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Gson gson = new Gson();
        String json = gson.toJson(getAllRecord());

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();
        out.print(json);
        out.flush();
    }
    
    public List<Object[]> getPastThirtyProductSales(){
        return productDA.getPastProductSales();
    }
}

class ErrorObject {

    private String error;

    public ErrorObject(String error) {
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }
}
