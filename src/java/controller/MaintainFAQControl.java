/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import domain.FAQ;
import da.FAQ_DA;

/**
 *
 * @author User
 */
@MultipartConfig

public class MaintainFAQControl extends HttpServlet {

    private FAQ_DA dbFAQ = new FAQ_DA();
    private FAQ faq;

    public FAQ[] allFAQ() {
        try {
            return dbFAQ.displayAllFAQ();
        } catch (Exception e) {
            // Log or handle the exception
            e.printStackTrace();
            return null;
        }
    }

    public FAQ[] getFAQ(String keyword) {
        try {
            return dbFAQ.getFAQ(keyword);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public int totalCountFAQ() {
        try {
            return dbFAQ.countRecord();
        } catch (Exception e) {
            // Log or handle the exception
            e.printStackTrace();
            return -1; // Return an error code or handle accordingly
        }
    }

    public FAQ getDetail(String id) {
        try {
            return dbFAQ.getFAQDetail(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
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
            out.println("<title>Servlet MaintainFAQControl</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet MaintainFAQControl at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    public void init() throws ServletException {
        try {
            // Initialize the FAQ_DA object
            dbFAQ = new FAQ_DA();
        } catch (Exception e) {
            // Log or handle the exception
            e.printStackTrace();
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
        init();
        delFAQ(request, response);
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

        if (action.equalsIgnoreCase("add")) {
            addFAQ(request, response);
        } else if (action.equalsIgnoreCase("update")) {
            updateFAQ(request, response);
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

    protected void updateFAQ(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String question = request.getParameter("ques"); // Get the updated question from request
        String answer = request.getParameter("ans"); // Get the updated answer from request
        String id = request.getParameter("id"); // Get the FAQ id from request

        System.out.println("ID: " + id + ", Question: " + question + ", Answer: " + answer);
        dbFAQ.updateFAQ(id, question, answer); // Call a method to update the FAQ in the database
    }

    protected void addFAQ(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String question = request.getParameter("question");
        String answer = request.getParameter("answer");
        
        FAQ newfaq = new FAQ(question, answer);
        //jx here
        dbFAQ.insertFAQ(newfaq);
    }

    protected void delFAQ(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String id = request.getParameter("id");
        dbFAQ.deleteFAQ(id);
    }
}
