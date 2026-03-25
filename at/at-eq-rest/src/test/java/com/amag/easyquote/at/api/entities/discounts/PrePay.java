package com.amag.easyquote.at.api.entities.discounts;

import java.util.HashMap;

public class PrePay extends Discount {

    public HashMap durations;

    public PrePay() {
        this.entityType = BasicEntityTypeEnum.PREPAY;
    }

    public PrePay(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.PREPAY;
        initEntityFromMap(attributes, true);
    }

    public PrePay(String name) {
        this.entityType = BasicEntityTypeEnum.PREPAY;
        this.name = name;
    }
    @Override
    public PrePay initEntityFromMap(HashMap attributes, Boolean doReplace) {
        super.initEntityFromMap(attributes,doReplace);
        this.durations = (HashMap) setParameter(attributes.get("durations"), null, this.durations, doReplace);
        return this;
    }

    @Override
    public HashMap asMap() {
        HashMap result;
        try {
            result = super.asMap();
            result.put("durations", durations);
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to convert object  to map", t);
        }
        return result;
    }
}