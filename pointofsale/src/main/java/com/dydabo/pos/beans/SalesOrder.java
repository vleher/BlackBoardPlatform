package com.dydabo.pos.beans;

import com.dydabo.blackbox.BlackBoxable;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

/**
 * @author viswadas leher
 */
public class SalesOrder implements BlackBoxable {

    private String id;
    private List<Product> items = new ArrayList<>();
    private Double total;

    public SalesOrder(String id) {
        this.id = id;
    }

    @Override
    public String getBBJson() {
        return new Gson().toJson(this);
    }

    @Override
    public String getBBRowKey() {
        return "SO" + getId();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Product> getItems() {
        return items;
    }

    public boolean addItem(Product p) {
        return items.add(p);
    }

    public boolean removeItem(Product p) {
        return items.remove(p);
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "SalesOrder{" +
                "id='" + id + '\'' +
                ", items=" + items +
                ", total=" + total +
                '}';
    }
}
