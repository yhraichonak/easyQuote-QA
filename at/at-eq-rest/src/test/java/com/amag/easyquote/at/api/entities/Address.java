package com.amag.easyquote.at.api.entities;


import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;

public class Address extends BasicEntity {

    public String type;
    public String address1;
    public String address2;
    public String city;
    public String state;
    public String zip;
    public String country;
    public Boolean isDefault;

    public Address() {
    }


    @Override
    public Address initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.type = (String) setParameter(attributes.get("type"), null, this.type, doReplace);
            this.address1 = (String) setParameter(attributes.get("address1"), null, this.address1, doReplace);
            this.address2 = (String) setParameter(attributes.get("address2"), null, this.address2, doReplace);
            this.city = (String) setParameter(attributes.get("city"), null, this.city, doReplace);
            this.state = (String) setParameter(attributes.get("state"), null, this.state, doReplace);
            this.zip = (String) setParameter(attributes.get("zip"), null, this.zip, doReplace);
            this.country = (String) setParameter(attributes.get("country"), null, this.country, doReplace);
            this.isDefault = Boolean.parseBoolean((String)setParameter(attributes.get("is_default"), null, this.zip, doReplace));
        }
        return this;
    }
    public Address(HashMap attributes) {
        this.entityType = BasicEntityTypeEnum.ADDRESS;
        initEntityFromMap(attributes,true);
    }
    @Override
    public String asJSONString() {
        String resultString;
        HashMap<String, Object> result = new HashMap<>();
        try {
            if ((id != null) && (!id.equalsIgnoreCase(""))) {
                result.put("id", id);
            }
            result.put("address_1", address1);
            result.put("address_2", address2);
            result.put("address_type", type);
            result.put("city", city);
            result.put("country_id", EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.COUNTRY,country).get("id").toString());
            result.put("is_default", isDefault);
            result.put("post_code", zip);
            result.put("state", state);
            resultString = new ObjectMapper().writeValueAsString(result);
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to parse JSON", t);
        }
        return resultString;
    }

    @Override
    public String  getSearchField(){
        return this.address1;
    }
}