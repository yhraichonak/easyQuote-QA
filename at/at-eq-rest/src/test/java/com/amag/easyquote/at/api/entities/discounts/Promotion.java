package com.amag.easyquote.at.api.entities.discounts;

import java.util.HashMap;

public class Promotion extends Discount {

    public String minimum_limit;

    public Promotion() {
        this.entityType = BasicEntityTypeEnum.PROMOTION;
    }

    public Promotion(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.PROMOTION;
        initEntityFromMap(attributes, true);
    }

    public Promotion(String name) {
        this.entityType = BasicEntityTypeEnum.PROMOTION;
        this.name = name;
    }

    @Override
    public Promotion initEntityFromMap(HashMap attributes, Boolean doReplace) {
        super.initEntityFromMap(attributes,doReplace);
        this.minimum_limit = (String) setParameter(attributes.get("minimum_limit"), null, this.minimum_limit, doReplace);
        return this;
    }

    @Override
    public HashMap asMap() {
        HashMap result;
        try {
            result = super.asMap();
            result.put("minimum_limit", minimum_limit);
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to convert object  to map", t);
        }
        return result;
    }
}