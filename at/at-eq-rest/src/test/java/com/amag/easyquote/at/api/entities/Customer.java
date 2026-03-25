package com.amag.easyquote.at.api.entities;


import java.util.HashMap;

public class Customer extends  Company{

    public Customer() {
    }
    public Customer(HashMap attributes) {
        this.entityType=BasicEntityTypeEnum.CUSTOMER;
        initEntityFromMap(attributes,true);
    }
    public Customer(String customerName) {
        this.entityType=BasicEntityTypeEnum.CUSTOMER;
      this.companyName=customerName;
    }
}