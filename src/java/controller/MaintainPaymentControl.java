/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.servlet.annotation.MultipartConfig;
import da.PaymentDA;
import domain.Payment;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@MultipartConfig

public class MaintainPaymentControl extends HttpServlet {

    private PaymentDA paymentDA;

    public MaintainPaymentControl() {
        paymentDA = new PaymentDA();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        System.out.println("DoPost here action: " + action);

        if (action != null) {
            if (action.equalsIgnoreCase("getAll")) {
                String userCookie = request.getParameter("userCookie");
            }
        } else {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    public ArrayList<Payment> getAllRecord() {
        return paymentDA.getPayList();
    }

}
