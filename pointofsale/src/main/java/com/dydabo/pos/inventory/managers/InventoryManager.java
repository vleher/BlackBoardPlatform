package com.dydabo.pos.inventory.managers;

import com.dydabo.blackboard.BlackBoard;
import com.dydabo.pos.beans.Product;
import com.dydabo.pos.inventory.actions.AddToInventory;
import com.dydabo.pos.inventory.actions.SearchInventory;
import com.dydabo.pos.managers.Manager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author viswadas leher
 */
public class InventoryManager implements Manager<Product> {
    private static final Logger logger = Logger.getLogger(InventoryManager.class.getName());
    private Random random = new Random();


    public Product create() {
        return null;
    }

    @Override
    public List<Product> get(String query) {
        List<Product> queryList = new ArrayList<>();
        if (query != null && !query.trim().isEmpty()) {
            // search id
            queryList.add(new Product(query));

            // search in name
            Product prodTwo = new Product(null);
            prodTwo.setName(query + ".*");
            queryList.add(prodTwo);

            // search in desc
            Product prodThree = new Product(null);
            prodThree.setDescription(query + ".*");
            queryList.add(prodThree);

        } else {
            queryList.add(new Product(null));
        }
        logger.log(Level.INFO, "Query List :{0}", queryList);
        // TODO : Add the action here...later to be moved somewhere else
        BlackBoard.getInstance().registerAction(new SearchInventory());

        List<String> actionNames = Arrays.asList(SearchInventory.ACTION_NAME);
        CompletableFuture<List> f = BlackBoard.getInstance().add(queryList, actionNames);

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
    public Product update(Product product) {
        // TODO : Add the action here...later to be moved somewhere else
        BlackBoard.getInstance().registerAction(new AddToInventory());

        List<String> actionNames = Arrays.asList(AddToInventory.ACTION_NAME);
        if (product.getId() == null) {
            // add a random id
            product.setId(random.nextInt(100000) + "");
        }

        CompletableFuture<Product> af = BlackBoard.getInstance().add(product, actionNames);
        try {
            return af.get();
        } catch (InterruptedException | ExecutionException e) {
            logger.warning(e.getMessage());
        }

        return null;
    }

    @Override
    public Product delete(Product obj) {
        return null;
    }


}
