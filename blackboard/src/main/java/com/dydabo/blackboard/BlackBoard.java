package com.dydabo.blackboard;

import com.dydabo.blackbox.BlackBox;
import com.dydabo.blackbox.BlackBoxFactory;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.logging.Logger;

/**
 * @author viswadas leher
 */
public class BlackBoard {

    private static final Logger logger = Logger.getLogger(BlackBoard.class.getName());

    private static BlackBox blackBox;
    private static BlackBoard thisInstance;

    private HashMap objects = new HashMap();
    private HashMap<String, BlackBoardAction> actions = new HashMap<>();
    private HashMap<String, BlackBoardWorkFlow> workFlows = new HashMap<>();

    private BlackBoard() {
    }

    public static BlackBoard getInstance() {
        // TODO : make this thread safe
        if (thisInstance == null) {
            thisInstance = new BlackBoard();
        }

        return thisInstance;
    }

    public static BlackBox getBlackBoxInstance() throws IOException {
        // TODO : make database configurable
        if (blackBox == null) {
            blackBox = BlackBoxFactory.getDatabase(BlackBoxFactory.HBASE);
        }

        return blackBox;
    }

    public Object add(Object obj, List<String> actionNames) {
        logger.info("Adding Object " + obj);
        CompletableFuture f = CompletableFuture.supplyAsync(() -> {
            logger.info("Starting actions...." + actionNames);
            Object result = obj;
            for (String action : actionNames) {
                BlackBoardAction currentAction = actions.get(action);
                logger.info("Executing action " + currentAction);
                if (currentAction != null) {
                    result = currentAction.action(obj);
                    logger.info("Executed "+action+ " :"+result);
                }
            }
            logger.info(" Return Obj " + result);
            return result;
        });

        try {
            return f.get();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
        return obj;
    }

    public void registerAction(BlackBoardAction action) {
        // TODO : get implementation class and then spin off instances
        actions.put(action.getActionName(), action);
    }

    public void registerWorkFlow(BlackBoardWorkFlow workFlow) {
        workFlows.put(workFlow.getName(), workFlow);
    }

}
