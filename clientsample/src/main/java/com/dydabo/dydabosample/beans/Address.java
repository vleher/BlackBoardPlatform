/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.dydabosample.beans;

import com.dydabo.blackbox.BlackBoxable;
import com.google.gson.Gson;

import java.util.UUID;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class Address implements BlackBoxable {

    private String streetAddress;
    private String cityName;
    private String stateName;
    private String countryName;
    private String zipCode;

    public String getStreetAddress() {
        return streetAddress;
    }

    public void setStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getStateName() {
        return stateName;
    }

    public void setStateName(String stateName) {
        this.stateName = stateName;
    }

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    @Override
    public String getBBRowKey() {
        if (getStreetAddress() != null) {
            UUID uniqueId = UUID.nameUUIDFromBytes((getStreetAddress() + getCityName() + getStateName()).getBytes());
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
        return "Address{" + "streetAddress=" + streetAddress + ", cityName=" + cityName + ", stateName=" +
                stateName + ", countryName=" + countryName + ", zipCode=" + zipCode + '}';
    }

}
