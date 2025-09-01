package com.dydabo.pos.managers;

import java.util.List;

/**
 * @author viswadas leher
 */
public interface Manager<T> {

    T create();

    List<T> get(String query);

    T update(T obj);

    T delete(T obj);

}
