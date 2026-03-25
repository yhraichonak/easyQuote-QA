package com.amag.easyquote.at.api.entities;


import com.amag.easyquote.at.utils.rest.SalesUnitsRESTHelper;
import com.google.gson.Gson;

import java.util.HashMap;

public class BasicEntity {

    public String id;
    public BasicEntityTypeEnum entityType;
    public static String salesUnitId= SalesUnitsRESTHelper.getSalesUnitByName("Worldwide").get("id").toString();
    public enum BasicEntityTypeEnum {
        COUNTRY("countries"),
        TASK("tasks"),
        APPOINTMENT("appointments"),
        NOTE("notes"),
        ATTACHMENT("attachment"),
        CURRENCY("currencies"),
        SUPPLIER("suppliers"),
        VENDOR("vendors"),
        ADDRESS("addresses"),
        ASSET("assets"),
        CONTACT("contacts"),
        CUSTOMER("external-companies"),
        WW_QUOTE("ww-quotes"),
        QUOTE("quotes/drafted"),
        OPPORTUNITY("opportunities"),
        COMPANY("companies"),
        PROMOTION("discounts/promotions"),
        SND("discounts/snd"),
        MULTIYEAR("discounts/multi_year"),
        PREPAY("discounts/pre_pay"), 
        MARGIN("margins");
        public String multiVal;

        BasicEntityTypeEnum(String val) {
            multiVal = val;
        }
        public static BasicEntityTypeEnum getEnum(String value) {
            for (BasicEntityTypeEnum v : values()) {
                if    ( v.toString().equalsIgnoreCase(value) ||
                        ((v.multiVal != null) && v.multiVal.equalsIgnoreCase(value.replace(" ", ""))))
                    return v;
            }
            throw new IllegalArgumentException();
        }
    }

    public BasicEntity() {
    }

    public  BasicEntity withId(String id){
        this.id=id;
        return this;
    }
    public  BasicEntity withType(BasicEntityTypeEnum entityType){
        this.entityType=entityType;
        return this;
    }
    public String  getSearchField(){
        return this.id;
    }
    public Object setParameter(Object targetValue, Object defaultReplaceValue, Object defaultUpdate, Boolean doReplace){
        Object result;
        if (targetValue==null){
            if (doReplace)result=defaultReplaceValue;
            else result=defaultUpdate;
        }else{
            result=targetValue;
        }
        return result;
    }

    public BasicEntity updateEntity(HashMap attributes, Boolean forcibly) {
        initEntityFromMap(attributes,false,forcibly);
        return this;
    }


    public BasicEntity updateEntity(HashMap attributes) {
        initEntityFromMap(attributes,false);
        return this;
    }
    public BasicEntity initEntityFromMap(HashMap attributes, Boolean doReplace) {
        return initEntityFromMap(attributes,doReplace,false);
    }
    public BasicEntity initEntityFromMap(HashMap attributes, Boolean doReplace, Boolean forcibly) {
        if (attributes!=null) {
          //TODO: PLace common initialization logic here
        }
        return this;
    }

    public String getEntityAttributeFromMap(HashMap attributes, String ... attributeKeys) {
      for (String attributeKey:attributeKeys){
          if (attributes.get(attributeKey)!=null){
              return attributes.get(attributeKey).toString();
          }
      }
        return null;
    }

    @Override
    public Object clone() {
        Object result;
        try {
            result = super.clone();
        } catch (Throwable t) {
            throw new RuntimeException("Unable to clone object", t);
        }
        return result;
    }
    public String asJSONString() {
        HashMap<String, Object> result = new HashMap<>();
        if ((id!=null)&&(!id.equalsIgnoreCase(""))) {
            result.put("id", id);
        }
        return new Gson().toJson(result);
    }
    public HashMap asMap() {
        HashMap<String, Object> result = new HashMap<>();
        if ((id!=null)&&(!id.equalsIgnoreCase(""))) {
            result.put("id", id);
        }
        return result;
    }
}
