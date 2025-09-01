package com.dydabo.pos.sales.actions;

import com.dydabo.blackboard.BlackBoard;
import com.dydabo.blackboard.BlackBoardAction;
import com.dydabo.blackbox.BlackBoxException;
import com.dydabo.pos.beans.SalesOrder;

import java.io.IOException;

/**
 * @author viswadas leher
 */
public class SaveSales implements BlackBoardAction<SalesOrder> {

    public static String ACTION_NAME = "savesales";

    @Override
    public SalesOrder action(SalesOrder salesOrder) {
        try {
            BlackBoard.getBlackBoxInstance().update(salesOrder);
        } catch (BlackBoxException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return salesOrder;
    }

    @Override
    public String getActionName() {
        return ACTION_NAME;
    }
}
