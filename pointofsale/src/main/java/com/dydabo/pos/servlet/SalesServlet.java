/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.pos.servlet;

import com.dydabo.pos.beans.SalesOrder;
import com.dydabo.pos.common.Utils;
import com.dydabo.pos.sales.managers.SalesManager;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/**
 * @author viswadas leher <vleher@gmail.com>
 */
public class SalesServlet extends HttpServlet {

    private static final Logger logger = Logger.getLogger(SalesServlet.class.getName());

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     *
     * @param request  servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        Map<String, String> queryMap = Utils.parseFullUrl(request);
        String action = queryMap.get("0");

        SalesManager manager = new SalesManager();

        switch (action) {
            case "createnew":
                SalesOrder salesOrder = manager.create();
                if (salesOrder != null) {
                    new Gson().toJson(salesOrder, response.getWriter());
                }
                break;
            case "search":
                String query = queryMap.get(Utils.POSTDATA);

                List<SalesOrder> salesOrderList = manager.get(query);
                if (salesOrderList != null) {
                    new Gson().toJson(salesOrderList, response.getWriter());
                }
                break;
            case "add":
            case "save":
                String salesOrderString = queryMap.get(Utils.POSTDATA);
                SalesOrder soToSave = new Gson().fromJson(salesOrderString, SalesOrder.class);

                soToSave = manager.totalAndSave(soToSave);

                if (soToSave != null) {
                    new Gson().toJson(soToSave, response.getWriter());
                }
                break;

            default:
                break;
        }

        response.getWriter().flush();
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">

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
        processRequest(request, response);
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
        processRequest(request, response);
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

}
