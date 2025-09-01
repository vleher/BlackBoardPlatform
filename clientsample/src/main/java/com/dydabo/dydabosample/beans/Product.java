/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.dydabosample.beans;

import com.dydabo.blackbox.BlackBoxable;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class Product implements BlackBoxable {

    private Integer productId;
    private String productName;
    private String productDesc;
    private String productTitle;
    private List<User> sellers = new ArrayList<>();
    private Double price;
    private String condition;
    private String imageURL;
    private Map<String, Double> customPrices = new HashMap<>();

    public Product() {

    }

    public Map<String, Double> getCustomPrices() {
        return customPrices;
    }

    public void setCustomPrices(Map<String, Double> customPrices) {
        this.customPrices = customPrices;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDesc() {
        return productDesc;
    }

    public void setProductDesc(String productDesc) {
        this.productDesc = productDesc;
    }

    public String getProductTitle() {
        return productTitle;
    }

    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }

    public List<User> getSellers() {
        return sellers;
    }

    public void setSellers(List<User> sellers) {
        this.sellers = sellers;
    }

    public void addSeller(User seller) {
        getSellers().add(seller);
    }

    public void addCustomPrices(String key, Double price) {
        getCustomPrices().put(key, price);
    }

    @Override
    public String getBBRowKey() {
        if (getProductName() != null) {
            UUID uniqueId = UUID.nameUUIDFromBytes(getProductName().getBytes());
            return uniqueId.toString();
        }
        return null;
    }

    @Override
    public String getBBJson() {
        return new Gson().toJson(this);
    }

    @Override
    public String toString() {
        return "Product{" + "productId=" + productId + ", productName=" + productName + ", productDesc=" + productDesc +
                ", productTitle=" + productTitle + ", sellers=" + sellers + ", price=" + price + ", condition=" + condition +
                ", imageURL=" + imageURL + '}';
    }

}
