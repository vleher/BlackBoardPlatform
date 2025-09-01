package com.dydabo.pos.beans;

import com.dydabo.blackbox.BlackBoxable;
import com.google.gson.Gson;
import java.util.HashMap;

/**
 * @author viswadas leher
 */
public class Product implements BlackBoxable {

    private String id;

    private String name;
    private String description;
    private Double cost;
    private Double price;

    private HashMap<String, String> custom = new HashMap<>();

    public Product(String id) {
        this.id = id;
    }

    @Override
    public String getBBJson() {
        return new Gson().toJson(this);
    }

    @Override
    public String getBBRowKey() {
        return "PR" + getId();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" + "id=" + id + ", name=" + name + ", description=" + description + ", cost=" + cost + ", price=" + price + '}';
    }

}
