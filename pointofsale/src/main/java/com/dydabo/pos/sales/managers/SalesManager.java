package com.dydabo.pos.sales.managers;

import com.dydabo.blackboard.BlackBoard;
import com.dydabo.pos.beans.SalesOrder;
import com.dydabo.pos.managers.Manager;
import com.dydabo.pos.sales.actions.ComputeTotalSalesOrder;
import com.dydabo.pos.sales.actions.CreateSalesOrder;
import com.dydabo.pos.sales.actions.SaveSales;
import com.dydabo.pos.sales.actions.SearchSales;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

/**
 * @author viswadas leher
 */
public class SalesManager implements Manager<SalesOrder> {

    @Override
    public SalesOrder create() {
        BlackBoard.getInstance().registerAction(new CreateSalesOrder());
        List<String> actionNames = Arrays.asList(CreateSalesOrder.ACTION_NAME);
        return BlackBoard.getInstance().add(null, actionNames);
    }

    @Override
    public List<SalesOrder> get(String query) {
        BlackBoard.getInstance().registerAction(new SearchSales());
        List<SalesOrder> queryList = Arrays.asList(new SalesOrder(null));
        CompletableFuture<List<SalesOrder>> f = BlackBoard.getInstance().add(queryList, Arrays.asList(SearchSales.ACTION_NAME));

        try {
            return f.get();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public SalesOrder update(SalesOrder obj) {
        return null;
    }

    @Override
    public SalesOrder delete(SalesOrder obj) {
        return null;
    }


    public SalesOrder totalAndSave(SalesOrder soToSave) {
        BlackBoard.getInstance().registerAction(new SaveSales());
        BlackBoard.getInstance().registerAction(new ComputeTotalSalesOrder());

        List<String> actionNames = Arrays.asList(ComputeTotalSalesOrder.ACTION_NAME, SaveSales.ACTION_NAME);
        CompletableFuture<SalesOrder> future = BlackBoard.getInstance().add(soToSave, actionNames);
        try {
            return future.get();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        return null;
    }
}
