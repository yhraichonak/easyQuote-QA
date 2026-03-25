package com.amag.easyquote.at.api.entities;


import java.util.HashMap;

public class Supplier extends  BasicEntity {

    public String country;
    public String supplier;
    public String contactName;
    public String emailAddress;

    public Supplier() {
        this.entityType = BasicEntityTypeEnum.SUPPLIER;
    }

    public Supplier(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.SUPPLIER;
        initEntityFromMap(attributes, true);
    }

    @Override
    public Supplier initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.country = (String) setParameter(getEntityAttributeFromMap(attributes, "Country"), null, this.country, doReplace);
            this.supplier = (String) setParameter(getEntityAttributeFromMap(attributes, "Supplier"), null, this.supplier, doReplace);
            this.contactName = (String) setParameter(getEntityAttributeFromMap(attributes, "Contact Name"), null, this.contactName, doReplace);
            this.emailAddress = (String) setParameter(getEntityAttributeFromMap(attributes, "Email Address"), null, this.emailAddress, doReplace);
        }
        return this;
    }

    @Override
    public String  getSearchField(){
        return this.emailAddress;
    }

}