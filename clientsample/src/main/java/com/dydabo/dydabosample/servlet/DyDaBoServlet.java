/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.dydabosample.servlet;

import com.dydabo.blackbox.BlackBox;
import com.dydabo.blackbox.BlackBoxException;
import com.dydabo.blackbox.BlackBoxFactory;
import com.dydabo.dydabosample.beans.Product;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author viswadas leher <vleher@gmail.com>
 */
public class DyDaBoServlet extends HttpServlet {

    private static final Logger logger = Logger.getLogger(DyDaBoServlet.class.getName());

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
        info("In Get " + request.getPathInfo());
        String[] pathInfo = request.getPathInfo().split("/");
        String action = "";
        String field = "";
        String value = "";
        String endValue = null;
        int i = 0;
        for (String str : pathInfo) {
            switch (i) {
                case 1:
                    action = str;
                    break;
                case 2:
                    field = str;
                    break;
                case 3:
                    value = str;
                    break;
                case 4:
                    endValue = str;
                    break;
            }
            i++;
        }

        // Set response content type to JSON
        response.setContentType("application/json");
        BlackBox bBox = BlackBoxFactory.getDatabase(BlackBoxFactory.REDIS);
        try {
            info("Start Query....:" + action + " :" + field + " :" + value);
            switch (action) {
                case "get":
                    List<Product> prodList = bBox.search(new Product());
                    new Gson().toJson(prodList, response.getWriter());
                    break;
                case "search":
                    Product p = new Product();
                    if ("productName".equalsIgnoreCase(field)) {
                        p.setProductName(value + ".*");
                        List<Product> nameList = bBox.search(p);
                        logger.info(nameList.toString());
                        new Gson().toJson(nameList, response.getWriter());
                    } else if ("price".equalsIgnoreCase(field)) {
                        p.setPrice(Double.valueOf(value));
                        Product endProd = new Product();
                        if (endValue != null) {
                            endProd.setPrice(Double.valueOf(endValue));
                        }
                        List<Product> priceList = bBox.search(p, endProd);
                        logger.info(priceList.toString());
                        new Gson().toJson(priceList, response.getWriter());
                    }

                    break;

            }

        } catch (BlackBoxException ex) {
            logger.log(Level.SEVERE, null, ex);
        }

        response.getWriter().flush();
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
        String[] pathInfo = request.getPathInfo().split("/");

        response.setContentType("text/html;charset=UTF-8");
        // Get the post data which is a JSON
        StringBuilder sb = new StringBuilder();

        BufferedReader buffReader = request.getReader();
        if (buffReader != null) {
            String nextLine = buffReader.readLine();
            while (nextLine != null) {
                sb.append(nextLine);
                nextLine = buffReader.readLine();
            }
        }

        info("Complete JSON:" + sb.toString());

        Gson gson = new Gson();

        try {
            Product product = gson.fromJson(sb.toString(), Product.class);
            info("Parsed ..." + product);
            if (product.getProductId() == null) {
                info("generate uuid");
                UUID uniqueId = UUID.nameUUIDFromBytes(product.getProductName().getBytes());
                info("UUID is :" + uniqueId + " HC:" + uniqueId.hashCode());
                product.setProductId(Math.abs(uniqueId.hashCode()));
            }
            info("Saving ..." + product);

            BlackBox bBox = BlackBoxFactory.getDatabase(BlackBoxFactory.REDIS);
            String action = pathInfo[pathInfo.length - 1];
            if ("add".equalsIgnoreCase(action)) {
                bBox.insert(product);
            } else if ("update".equalsIgnoreCase(action)) {
                bBox.update(product);
            }
        } catch (BlackBoxException ex) {
            logger.log(Level.SEVERE, null, ex);
        } catch (JsonSyntaxException jexp) {
            logger.severe(jexp.getMessage());
        }

    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "DyDaBo Default Servlet to Add and Get Products";
    }

    private void info(String msg) {
        Logger.getLogger("Servlet").log(Level.INFO, msg);
    }

}
