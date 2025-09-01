/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.pos.sales.actions;

import com.dydabo.blackboard.BlackBoard;
import com.dydabo.blackboard.BlackBoardAction;
import com.dydabo.blackbox.BlackBoxException;
import com.dydabo.pos.beans.SalesOrder;
import java.io.IOException;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class CreateSalesOrder implements BlackBoardAction<SalesOrder> {

    public static String ACTION_NAME = "createsalesorder";

    @Override
    public SalesOrder action(SalesOrder object) {
        SalesOrder sale = new SalesOrder("SO" + new Random().nextInt(1000));

        try {
            BlackBoard.getBlackBoxInstance().update(sale);
        } catch (IOException | BlackBoxException ex) {
            Logger.getLogger(CreateSalesOrder.class.getName()).log(Level.SEVERE, null, ex);
        }

        return sale;
    }

    @Override
    public String getActionName() {
        return ACTION_NAME;
    }

}
