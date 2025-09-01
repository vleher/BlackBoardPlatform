/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.pos.servlet;

import com.dydabo.pos.beans.Product;
import com.dydabo.pos.common.Utils;
import com.dydabo.pos.inventory.managers.InventoryManager;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.logging.Logger;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class InventoryServlet extends HttpServlet {

    private static final Logger logger = Logger.getLogger(InventoryServlet.class.getName());

    private Random random = new Random();

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     *
     * @param request  servlet request
     * @param response servlet response
     *
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException      if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        logger.info(request.getPathInfo());
        response.setContentType("application/json");
        Map<String, String> queryMap = Utils.parseFullUrl(request);
        String action = queryMap.get("0");

        InventoryManager manager = new InventoryManager();

        switch (action) {
            case "search":
                String query = queryMap.get(Utils.POSTDATA);

                List<Product> searchResults = manager.get(query);
                if (searchResults != null)
                    new Gson().toJson(searchResults, response.getWriter());

                break;
            case "add":
                String prodData = queryMap.get(Utils.POSTDATA);
                Product prod = new Gson().fromJson(prodData, Product.class);

                manager.update(prod);
                break;
            default:
                break;
        }
        logger.info("Servlet returning..");
        response.getWriter().flush();
    }

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request  servlet request
     * @param response servlet response
     *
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
     *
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
        return "Manage Inventory";
    }

}
