package com.dydabo.pos.inventory.actions;

import com.dydabo.blackboard.BlackBoard;
import com.dydabo.blackboard.BlackBoardAction;
import com.dydabo.blackbox.BlackBox;
import com.dydabo.blackbox.BlackBoxException;
import com.dydabo.pos.beans.Product;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class SearchInventory implements BlackBoardAction<List<Product>> {

    public static String ACTION_NAME = "searchinventory";

    private static final Logger logger = Logger.getLogger(SearchInventory.class.getName());

    @Override
    public List<Product> action(List<Product> products) {
        try {
            // Get blackboard
            BlackBox bb = BlackBoard.getBlackBoxInstance();
            logger.info(ACTION_NAME + " searching...");
            // perform search
            return bb.search(products);
        } catch (BlackBoxException | IOException ex) {
            Logger.getLogger(SearchInventory.class.getName()).log(Level.SEVERE, null, ex);
        }

        return Collections.EMPTY_LIST;
    }

    @Override
    public String getActionName() {
        return ACTION_NAME;
    }

}
