package com.amag.easyquote.at.api.entities;

import java.util.HashMap;

public class WWQuote extends Opportunity {

    public WWQuote() {
        this.entityType=BasicEntityTypeEnum.WW_QUOTE;
    }

    public WWQuote(HashMap attributes) {
        super(attributes);
        this.entityType = BasicEntityTypeEnum.WW_QUOTE;
    }
}