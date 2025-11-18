/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Chloe
 */
package controller;

import da.ProductDA;
import da.DiscountDA;
import da.UserStaffDA;
import domain.Cart;
import domain.Discount;
import domain.UserStaff;
import domain.Product;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import javax.servlet.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@MultipartConfig

public class MaintainCartControl extends HttpServlet {

    private ProductDA productDA;
    private Product productDet;
    private Discount discountDet;
    private DiscountDA discountDA;
    private UserStaffDA userStaffDA;
    private ArrayList<UserStaff> userList;
    private MaintainDiscountControl discCtrl;

    public MaintainCartControl() {
        productDA = new ProductDA();
        productDet = new Product();
        discountDA = new DiscountDA();
        discountDet = new Discount();
        userStaffDA = new UserStaffDA();
        userList = new ArrayList<>();
        userList = userStaffDA.getUserList();
        discCtrl = new MaintainDiscountControl();
    }

    private HttpSession getSession(HttpServletRequest request) {
        HttpSession session = request.getSession(true);

        if (session.getAttribute("cartSession") == null) {
            session.setAttribute("cartSession", new ArrayList<Cart>());
        }
        return session;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Logic to retrieve cart count
        int cartCount = getCartCount(request); //ethod to get cart count

        // Set content type and write cart count as plain text response
        response.setContentType("text/plain");
        response.getWriter().write(String.valueOf(cartCount));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        System.out.println("DoPost here action: " + action);

        if (action != null) {
            if (action.equalsIgnoreCase("addCart")) {
                String productID = request.getParameter("productID");
                String picName = request.getParameter("picName");
                double productPrice = Double.parseDouble(request.getParameter("productPrice"));
                int productQty = Integer.parseInt(request.getParameter("productQuantity"));

                addToCart(request, response, productID, picName, productPrice, productQty);
            } else if (action.equalsIgnoreCase("addProduct")) {
                String[] productID = request.getParameterValues("indexCart");
                String[] productQty = request.getParameterValues("quantityCart");
                if (productID != null && productQty != null && productID.length == productQty.length) {
                    for (int i = 0; i < productID.length; i++) {
                        String productId = productID[i];
                        int quantity = Integer.parseInt(productQty[i]);
                        System.out.println("Product ID: " + productId + ", Quantity: " + quantity);
                        updateCart(request, response, productId, quantity);
                    }
                }
            } else if (action.equalsIgnoreCase("deleteProduct")) {
                System.out.println("DoPost go into delete cart action");
                String productID = request.getParameter("indexCart");

                deleteCart(request, response, productID);
            } else if (action.equalsIgnoreCase("verifyUser")) {
                String username = request.getParameter("newUser");
                String password = request.getParameter("password");

                verifyUser(username, password, request, response);
            } else {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            }
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @SuppressWarnings("unchecked")
    public void addToCart(HttpServletRequest request, HttpServletResponse response, String productID, String picName, double productPrice, int productQty) throws ServletException, IOException {
        System.out.println("ADD TO CART IN CONTROL HERE");

        HttpSession session = getSession(request);
        List<Map<String, Object>> cart = (List<Map<String, Object>>) session.getAttribute("cartSession");
        boolean duplicateFound = false;
        String discountID = null;
        int deliverFee = 0;
        Double discPercent = 0.0;
        Double minSpend = 0.0;

        Map<String, Object> discountDetails = checkDiscounts(productID);

        if (discountDetails.containsKey("deliverFee")) {
            deliverFee = (int) discountDetails.get("deliverFee");
        }
        if (discountDetails.containsKey("discPercent")) {
            discPercent = (Double) discountDetails.get("discPercent");
        }
        if (discountDetails.containsKey("minSpend")) {
            minSpend = (Double) discountDetails.get("minSpend");
        }
        if (discountDetails.containsKey("discountID")) {
            discountID = (String) discountDetails.get("discountID");
        }

        if (cart != null) {
            for (Map<String, Object> item : cart) {
                if (Objects.equals(item.get("id"), productID)) {
                    duplicateFound = true;
                    int currentQuantity = (int) item.get("quantity");
                    item.put("quantity", currentQuantity + productQty);
                    System.out.println("EXIST ITEM ADDED TO CART" + "/" + productID + "/" + picName + "/" + productPrice + "/" + deliverFee + "/" + discPercent + "/" + minSpend + "/" + currentQuantity + productQty);
                    break;
                }
            }
        } else {
            cart = new ArrayList<>();
        }

        if (!duplicateFound) {
            Map<String, Object> newItem = new HashMap<>();
            newItem.put("id", productID);
            newItem.put("picName", picName);
            newItem.put("price", productPrice);
            newItem.put("quantity", productQty);
            newItem.put("discountID", discountID);
            newItem.put("freeDeliver", deliverFee);
            newItem.put("discountPercentage", discPercent);
            newItem.put("minSpend", minSpend);
            cart.add(newItem);
            System.out.println("ADDED TO CART" + "/" + productID + "/" + picName + "/" + productPrice + deliverFee + "/" + discPercent + "/" + minSpend + "/" + productQty);
        }

        // Update the cart items in session
        session.setAttribute("cartSession", cart);
        System.out.println("Cart Session Details:");
        for (Map<String, Object> item : cart) {
            if (item != null) {
                System.out.println("Product ID: " + item.get("id"));
                System.out.println("Picture Name: " + item.get("picName"));
                System.out.println("Price: " + item.get("price"));
                System.out.println("Quantity: " + item.get("quantity"));
                System.out.println("Discount ID: " + item.get("discountID"));
                System.out.println("Free Delivery: " + item.get("freeDeliver"));
                System.out.println("Discount Percent: " + item.get("discountPercentage"));
                System.out.println("Minimum Spend: " + item.get("minSpend"));
                System.out.println("--------------------");
            }
        }
    }

    public Map<String, Object> checkDiscounts(String productID) {
        System.out.println("GO INTO CHECK DISCOUNT");
        String discID = null;
        Boolean deliveryBool = false;
        LocalDate startDate = null;
        int discPercentage = 0;
        int deliverFee = 0;
        Double minSpend = 0.0;
        LocalDate endDate = null;
        Double discPercent = 0.0;

        Map<String, Object> discountInfo = new HashMap<>();
        //get multiple discount ID based on product ID
        ArrayList<String> getDiscID = discountDA.getBasedOnProductID(productID);
        if (!getDiscID.isEmpty()) {
            for (String discountID : getDiscID) { //loop the discount ID
                Discount discountDet = discountDA.getDiscountRecord(discountID); //get every discount ID details
                if (discountDet != null) {// Loop through each discount detail
                    LocalDate currentDate = LocalDate.now(); //get current date
                    startDate = discountDet.getStartDate(); // Get discount start date
                    endDate = discountDet.getEndDate();

                    if (!currentDate.isBefore(startDate) && !currentDate.isAfter(endDate)) {
                        System.out.println("Current date is within the specified range."); //current date in the discount date range
                        discountID = discountDet.getDiscID(); //get true or false for free delivery
                        deliveryBool = discountDet.getFreeDelivery(); //get true or false for free delivery
                        discPercentage = discountDet.getDiscPercentage(); //get discount percentage
                        minSpend = discountDet.getMinSpend(); //get min spend

                        if (deliveryBool == true) { //free delivery is true
                            discID = discountID;
                            deliverFee = 0; //delivery fee is 0
                            discPercent = discPercentage / 100.0;
                        } else {
                            discID = discountID;
                            deliverFee = 1; //indicate delivery fee not 0
                        }
                        break;
                    } else {
                        System.out.println("Current date is not within the specified range.");
                        discID = discountID;
                        deliverFee = 1; //indicate delivery fee not 0
                        discPercent = 0.0;
                    }
                }
            }
            discountInfo.put("discountID", discID);
            discountInfo.put("deliverFee", deliverFee);
            discountInfo.put("discPercentage", discPercentage);
            discountInfo.put("minSpend", minSpend);
            discountInfo.put("discPercent", discPercent);
        }
        System.out.println("Discount Check Details:");
        for (String key : discountInfo.keySet()) {
            Object value = discountInfo.get(key);
            System.out.println(key + ": " + value);
        }
        return discountInfo;
    }

    public void updateCart(HttpServletRequest request, HttpServletResponse response, String productID, int productQty) throws ServletException, IOException {
        System.out.println("UPDATE CART IN CONTROL HERE");
        System.out.println("ID passed in control is " + productID);
        System.out.println("Quantity passed in control is " + productQty);

        HttpSession session = getSession(request);

        if (productID != null && productQty > 0) {
            List<Map<String, Object>> cart = (List<Map<String, Object>>) session.getAttribute("cartSession");
            boolean foundProduct = false;

            if (cart != null) {
                for (Map<String, Object> item : cart) {
                    if (Objects.equals(item.get("id"), productID)) {
                        int currentQuantity = (int) item.get("quantity");
                        item.put("quantity", productQty);
                        System.out.println("Original quantity in control is " + currentQuantity);
                        System.out.println("After updated quantity is " + productQty);
                        foundProduct = true;
                        break;
                    }
                }
            } else {
                cart = new ArrayList<>();
            }

            if (foundProduct) {
                session.setAttribute("cartSession", cart);
                response.setStatus(200); // Cart item updated successfully
            } else {
                response.setStatus(400); // Cart item not found
            }
        }
    }

    public void deleteCart(HttpServletRequest request, HttpServletResponse response, String productID) throws ServletException, IOException {
        System.out.println("DELETE CART IN CONTROL HERE");

        HttpSession session = getSession(request);

        System.out.println(productID);

        if (productID != null) {
            List<Map<String, Object>> cart = (List<Map<String, Object>>) session.getAttribute("cartSession");
            boolean foundProduct = false;

            if (cart != null) {
                for (Map<String, Object> item : cart) {
                    if (Objects.equals(item.get("id"), productID)) {
                        cart.remove(item);
                        foundProduct = true;
                        break;
                    }
                }
            } else {
                cart = new ArrayList<>();
            }

            if (foundProduct) {
                session.setAttribute("cartSession", cart);
                response.setStatus(200); // Cart item updated successfully
            } else {
                response.setStatus(400); // Cart item not found
            }
        }
    }

    public void verifyUser(String username, String password, HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        System.out.println("VERIFY USER IN CONTROL HERE");

        System.out.println("Username" + username);
        System.out.println("Password" + password);

        HttpSession session = request.getSession();
        boolean isMatch = false;

        PasswordEncryption pe = new PasswordEncryption();
        String hashedPassword = pe.hashPassword(password);
        System.out.println(hashedPassword);

        for (UserStaff user : userList) {
            String unameLogin = user.getUsername();
            String userID = user.getUserID();
            String passLogin = user.getPassword();
            String position = user.getPosition();

            if ((unameLogin.equals(username)) && passLogin.equals(hashedPassword)) {
                System.out.println("Login successfully");
                isMatch = true;
                session.setAttribute("userID", userID);
                System.out.println("User to pass is " + userID);

                Cookie userCookie = new Cookie("UserID", userID);
                userCookie.setMaxAge(24 * 60 * 60); // Cookie expires in 1 day (optional)
                userCookie.setSecure(true); // Set secure flag for HTTPS
                userCookie.setHttpOnly(true); // Set HttpOnly flag for security
                userCookie.setPath("/"); // Set cookie path to "/"
                response.addCookie(userCookie);

                try {
                    if (position.equals("Customer")) {
                        response.getWriter().write("success");
                    } else if (position.equals("Staff")) {
                        response.getWriter().write("User not found");
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        if (!isMatch) {
            response.getWriter().write("User not found");
        }
    }

    private int getCartCount(HttpServletRequest request) throws ServletException, IOException {

        HttpSession session = request.getSession(false); // Do not create a new session if it doesn't exist
        if (session != null) {
            List<Map<String, Object>> cart = (List<Map<String, Object>>) session.getAttribute("cartSession");
            if (cart != null) {
                int totalQuantity = 0;
                for (Map<String, Object> item : cart) {
                    int quantity = (int) item.get("quantity");
                    totalQuantity += quantity;
                }
                return totalQuantity; // Return the size of the cart
            }
        }
        return 0; // Return 0 if cart is null or session doesn't exist

    }

}
