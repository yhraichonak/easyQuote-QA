package com.amag.easyquote.at.api.entities.discounts;

import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;

public class Discount extends BasicEntity {
    public enum DiscountTypeEnum {
        CUSTOM("custom","custom_discount","custom_discount"),
        PROMOTION("Promotion","prd","prdd","promotion"),
        SND("SN","snd","snddd","snd"),
        PREPAY("Pre-Pay","ppd","ppdd","prepay"),
        MULTIYEAR("Multi-Year","myd","mydd","multiyear");
        public String  val;
        public String  selector;
        public String [] rescueSelector;
        DiscountTypeEnum(String  targetValue, String cssSelector, String ... rescueSelectorVal) {
            val = targetValue;
            selector= cssSelector;
            rescueSelector= rescueSelectorVal;
        }
        public static Discount.DiscountTypeEnum getEnum(String value) {
            for (Discount.DiscountTypeEnum v : values()) {
                if  (v.toString().equalsIgnoreCase(value)|| v.val.equalsIgnoreCase(value))  return v;
            }
            throw new IllegalArgumentException();
        }
    }



    public String name;
    public String country;
    public String value;
    public String vendor;


    @Override
    public Discount initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.id = (String) setParameter(attributes.get("id"), null, this.id, doReplace);
            this.name = (String) setParameter(attributes.get("name"), null, this.name, doReplace);
            this.value = (String) setParameter(attributes.get("value"), null, this.value, doReplace);
            this.vendor = (String) setParameter(attributes.get("vendor"), null, this.vendor, doReplace);
            this.country = (String) setParameter(attributes.get("country"), null, this.country, doReplace);
        }
        return this;
    }

    @Override
    public String asJSONString() {
        String resultString;
        try {
            resultString = new ObjectMapper().writeValueAsString(asMap());
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to parse JSON", t);
        }
        return resultString;
    }

    @Override
    public HashMap asMap() {
        HashMap<String, Object> result = new HashMap<>();
        try {
            if ((id != null) && (!id.equalsIgnoreCase(""))) {
                result.put("id", id);
            }
            result.put("name", name);
            if ((value != null) && (!value.equalsIgnoreCase(""))) {
                result.put("value", value);
            }
            result.put("vendor_id",  EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.VENDOR,vendor).get("id"));
            result.put("country_id",  EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.COUNTRY,country).get("id"));

        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to convert object  to map", t);
        }
        return result;
    }
    @Override
    public String  getSearchField(){
        return this.name;
    }
}