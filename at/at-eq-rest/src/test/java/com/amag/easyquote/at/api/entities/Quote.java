package com.amag.easyquote.at.api.entities;

import java.util.HashMap;

public class Quote extends Opportunity {

    public Quote() {
        this.entityType=BasicEntityTypeEnum.QUOTE;
    }

    public Quote(HashMap attributes) {
        super(attributes);
        this.entityType = BasicEntityTypeEnum.QUOTE;
    }
}