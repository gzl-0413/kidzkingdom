/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.*;
import java.io.*;
import java.util.regex.*;
import static java.lang.System.err;
import static java.lang.System.out;
import java.util.*;
import java.util.Locale.*;
import javax.servlet.*;
import javax.servlet.annotation.*;
import javax.servlet.http.*;
import org.apache.commons.fileupload.*;
import org.apache.commons.fileupload.disk.*;
import org.apache.commons.fileupload.servlet.*;
import org.apache.commons.io.IOUtils;
import java.nio.file.*;
import java.time.*;
import java.time.format.*;
import org.apache.commons.lang3.*;

//please import your all report class at here, don't import the report class
import da.CategorySalesReport;
import da.CustomerPurchaseReport;
import da.CustomerStateReport;
import da.SalesProductReport;

/**
 *
 * @author Yuki
 */

@MultipartConfig

public class ReportControl extends HttpServlet {

    private DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");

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
        HttpSession session = request.getSession();
        session.removeAttribute("type");
        session.removeAttribute("report");
        session.removeAttribute("custPurList");
        session.removeAttribute("ctgProdSales");
        session.removeAttribute("ctgSales");
        session.removeAttribute("prodSales");
        response.setStatus(HttpServletResponse.SC_OK);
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
        String type = request.getParameter("type");

        if(type.equalsIgnoreCase("productSales")){
            salesProductReport(request, response);
        } else if(type.equalsIgnoreCase("categorySales")){
            categorySalesReport(request, response);
        } else if (type.equalsIgnoreCase("customerRegis")) {
            customerPurchaseReport(request, response);
        } else if (type.equalsIgnoreCase("countrySales")){
            customerStateReport(request, response);
        } else {
            RequestDispatcher dispatcher = request.getRequestDispatcher("report_error.jsp");
            dispatcher.forward(request, response);
        }
    }

    private void categorySalesReport (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        ArrayList<String> error = reportValidation(request, response);

        if(!error.isEmpty()){
            Gson gson = new Gson();
            JsonObject jsonResponse = new JsonObject();

            jsonResponse.addProperty("error", true);
            jsonResponse.add("errMsg", gson.toJsonTree(error));
            response.setContentType("application/json");
            // response.setCharacterEncoding("UTF-8");
            response.getWriter().write(jsonResponse.toString());
        } else {
            String type = request.getParameter("type");
            String name = request.getParameter("name");
            String title = request.getParameter("title");
            String startDate = request.getParameter("startDate");
            String endDate = request.getParameter("endDate");
            CategorySalesReport report = new CategorySalesReport(name, title, startDate, endDate);

            // write the code to generate the report content
            HttpSession session = request.getSession();
            session.removeAttribute("report");
            session.removeAttribute("type");
            session.setAttribute("report", report);
            session.setAttribute("type", type);
            response.sendRedirect("report.jsp");
        }
    }

    private ArrayList<String> reportValidation (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        ArrayList<String> error = new ArrayList<>();
        String name = request.getParameter("name");
        String title = request.getParameter("title");
        String reportPattern = "[a-zA-Z0-9 ]+$";
        String namePattern = "[a-zA-Z ]+$";
        String period = request.getParameter("period");

        if(title.equalsIgnoreCase(null) || title.equalsIgnoreCase("") || title.isEmpty()){
            error.add("Please enter the report title");
        } else if (!title.matches(reportPattern)){
            error.add("Invalid report title. Report title is not support any special character");
        }

        if(name.equalsIgnoreCase(null) || name.equalsIgnoreCase("") || name.isEmpty()) {
            error.add("Please enter your name at Generate By field");
        } else if (!name.matches(namePattern)){
            error.add("Invalid input in Generate By field. Please enter your name at Generate By field");
        }

        try{
            LocalDate startDate = LocalDate.parse(request.getParameter("startDate"), dateFormat);
            LocalDate endDate = LocalDate.parse(request.getParameter("endDate"), dateFormat);
        } catch (DateTimeException ex){
            error.add("Please enter a valid date for Report Start Date and Report End Date");
        }

        LocalDate startDate = LocalDate.parse(request.getParameter("startDate"), dateFormat);
        LocalDate endDate = LocalDate.parse(request.getParameter("endDate"), dateFormat);

        if(startDate == null || endDate == null || startDate.equals("") || endDate.equals("")){
            error.add("Report Start Date and End Date cannot be empty");
        }
        if(startDate.isAfter(LocalDate.now()) || startDate.isEqual(LocalDate.now())){
            error.add("Report Start Date cannot same as or after today date");
        } 
        if (endDate.isBefore(startDate)){
            error.add("Reoprt End Date cannot before the Report Start Date");
        }
        if(endDate.isAfter(LocalDate.now())){
            error.add("Report End Date cannot after today date");
        }
        if (period.equalsIgnoreCase("daily")){
            if(!(startDate.getYear() == endDate.getYear() && startDate.getMonth() == endDate.getMonth())){
                error.add("Daily report cannot more than one month");
            }
        } 
        return error;
    }

    private void customerPurchaseReport (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ArrayList<String> error = reportValidation(request, response);

        if(!error.isEmpty()){
            Gson gson = new Gson();
            JsonObject jsonResponse = new JsonObject();

            jsonResponse.addProperty("error", true);
            jsonResponse.add("errMsg", gson.toJsonTree(error));
            response.setContentType("application/json");
            // response.setCharacterEncoding("UTF-8");
            response.getWriter().write(jsonResponse.toString());
        } else {
            String type = request.getParameter("type");
            String name = request.getParameter("name");
            String title = request.getParameter("title");
            String startDate = request.getParameter("startDate");
            String endDate = request.getParameter("endDate");
            CustomerPurchaseReport report = new CustomerPurchaseReport(name, title, startDate, endDate);

            // write the code to generate the report content
            HttpSession session = request.getSession();
            session.removeAttribute("report");
            session.removeAttribute("type");
            session.setAttribute("report", report);
            session.setAttribute("type", type);
            response.sendRedirect("report.jsp");
        }
    }
    
    private void salesProductReport (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        ArrayList<String> error = reportValidation(request, response);

        if(!error.isEmpty()){
            Gson gson = new Gson();
            JsonObject jsonResponse = new JsonObject();

            jsonResponse.addProperty("error", true);
            jsonResponse.add("errMsg", gson.toJsonTree(error));
            response.setContentType("application/json");
            // response.setCharacterEncoding("UTF-8");
            response.getWriter().write(jsonResponse.toString());
        } else {
            String type = request.getParameter("type");
            String name = request.getParameter("name");
            String title = request.getParameter("title");
            String startDate = request.getParameter("startDate");
            String endDate = request.getParameter("endDate");
            SalesProductReport report = new SalesProductReport(name, title, startDate, endDate);

            // write the code to generate the report content
            HttpSession session = request.getSession();
            session.removeAttribute("report");
            session.removeAttribute("type");
            session.setAttribute("report", report);
            session.setAttribute("type", type);
            response.sendRedirect("report.jsp");
        }
    }

    private void customerStateReport (HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        ArrayList<String> error = reportValidation(request, response);

        if(!error.isEmpty()){
            Gson gson = new Gson();
            JsonObject jsonResponse = new JsonObject();

            jsonResponse.addProperty("error", true);
            jsonResponse.add("errMsg", gson.toJsonTree(error));
            response.setContentType("application/json");
            // response.setCharacterEncoding("UTF-8");
            response.getWriter().write(jsonResponse.toString());
        } else {
            String type = request.getParameter("type");
            String name = request.getParameter("name");
            String title = request.getParameter("title");
            String startDate = request.getParameter("startDate");
            String endDate = request.getParameter("endDate");
            CustomerStateReport report = new CustomerStateReport(name, title, startDate, endDate);

            // write the code to generate the report content
            HttpSession session = request.getSession();
            session.removeAttribute("report");
            session.removeAttribute("type");
            session.setAttribute("report", report);
            session.setAttribute("type", type);
            try{
                response.sendRedirect("report.jsp");
            } catch (Exception ex){
                ex.printStackTrace();
            }
        }
    }
    
}
