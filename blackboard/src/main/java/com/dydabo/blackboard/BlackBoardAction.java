package com.dydabo.blackboard;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public interface BlackBoardAction<T> {

    static String ACTION_NAME = "NO_ACTION";

    T action(T object);

    String getActionName();
}
