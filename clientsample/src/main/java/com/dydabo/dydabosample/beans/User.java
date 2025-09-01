/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dydabo.dydabosample.beans;

import com.dydabo.blackbox.BlackBoxable;
import com.google.gson.Gson;
import java.util.Map;
import java.util.UUID;
import org.apache.hadoop.hbase.util.Bytes;

/**
 *
 * @author viswadas leher <vleher@gmail.com>
 */
public class User implements BlackBoxable {

    private String name;
    private Map<String, Address> addresses;
    private String emailAddress;

    public User(String name, String emailAddress) {
        this.name = name;
        this.emailAddress = emailAddress;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, Address> getAddresses() {
        return addresses;
    }

    public void setAddresses(Map<String, Address> addresses) {
        this.addresses = addresses;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public String getBBRowKey() {
        if (getEmailAddress() != null) {
            UUID uniqueId = UUID.nameUUIDFromBytes(Bytes.toBytes(getEmailAddress()));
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
        return "User{" + "name=" + name + ", addresses=" + addresses + ", emailAddress=" + emailAddress + '}';
    }

}
