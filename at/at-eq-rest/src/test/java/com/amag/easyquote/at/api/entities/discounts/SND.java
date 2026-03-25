package com.amag.easyquote.at.api.entities.discounts;

import java.util.HashMap;

public class SND extends Discount {

    public SND() {
        this.entityType = BasicEntityTypeEnum.SND;
    }

    public SND(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.SND;
        initEntityFromMap(attributes, true);
    }

    public SND(String name) {
        this.entityType = BasicEntityTypeEnum.SND;
        this.name = name;
    }

}