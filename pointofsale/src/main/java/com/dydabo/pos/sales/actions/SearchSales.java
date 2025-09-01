package com.dydabo.pos.sales.actions;

import com.dydabo.blackboard.BlackBoard;
import com.dydabo.blackboard.BlackBoardAction;
import com.dydabo.blackbox.BlackBoxException;
import com.dydabo.pos.beans.SalesOrder;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

/**
 * @author viswadas leher
 */
public class SearchSales implements BlackBoardAction<List<SalesOrder>> {

    public static String ACTION_NAME = "searchsales";

    @Override
    public List<SalesOrder> action(List<SalesOrder> salesQuery) {
        try {
            return BlackBoard.getBlackBoxInstance().search(salesQuery);
        } catch (BlackBoxException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return Collections.EMPTY_LIST;
    }

    @Override
    public String getActionName() {
        return ACTION_NAME;
    }
}
