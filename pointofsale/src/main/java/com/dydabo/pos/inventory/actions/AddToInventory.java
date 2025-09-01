/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.pos.inventory.actions;

import com.dydabo.blackboard.BlackBoard;
import com.dydabo.blackboard.BlackBoardAction;
import com.dydabo.blackbox.BlackBox;
import com.dydabo.blackbox.BlackBoxException;
import com.dydabo.pos.beans.Product;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class AddToInventory implements BlackBoardAction<Product> {

    private static final Logger logger = Logger.getLogger(AddToInventory.class.getName());

    public static String ACTION_NAME = "addproducts";

    @Override
    public Product action(Product product) {
        try {
            BlackBox bb = BlackBoard.getBlackBoxInstance();
            logger.finer("Update product :"+product);
            bb.update(product);
        } catch (IOException ex) {
            logger.log(Level.SEVERE, null, ex);
        } catch (BlackBoxException ex) {
            logger.log(Level.SEVERE, null, ex);
        }

        return product;
    }

    @Override
    public String getActionName() {
        return ACTION_NAME;
    }

}
