package com.dydabo.pos.sales.actions;

import com.dydabo.blackboard.BlackBoardAction;
import com.dydabo.pos.beans.Product;
import com.dydabo.pos.beans.SalesOrder;

/**
 * @author viswadas leher
 */
public class ComputeTotalSalesOrder implements BlackBoardAction<SalesOrder> {

    public static String ACTION_NAME = "computetotal";

    @Override
    public SalesOrder action(SalesOrder salesOrder) {
        Double sum = 0.0;

        for (Product item:salesOrder.getItems()) {
            sum += item.getPrice();
        }

        salesOrder.setTotal(sum);
        return salesOrder;
    }

    @Override
    public String getActionName() {
        return ACTION_NAME;
    }
}
