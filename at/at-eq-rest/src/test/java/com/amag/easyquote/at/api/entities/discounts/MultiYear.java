package com.amag.easyquote.at.api.entities.discounts;

import io.cucumber.java.hu.Ha;

import java.util.HashMap;

public class MultiYear extends Discount {

    public HashMap durations;

    public MultiYear() {
        this.entityType = BasicEntityTypeEnum.MULTIYEAR;
    }

    public MultiYear(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.MULTIYEAR;
        initEntityFromMap(attributes, true);
    }

    public MultiYear(String name) {
        this.entityType = BasicEntityTypeEnum.MULTIYEAR;
        this.name = name;
    }

    @Override
    public MultiYear initEntityFromMap(HashMap attributes, Boolean doReplace) {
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