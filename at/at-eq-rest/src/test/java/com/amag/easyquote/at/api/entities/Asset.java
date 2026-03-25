package com.amag.easyquote.at.api.entities;


import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;

public class Asset extends  BasicEntity{

    public String vendor;
    public String serialNumber;
    public String productNumber;
    public String category;
    public String description;
    public String baseWarrantyStart;
    public String baseWarrantyEnd;
    public Boolean activeWarrantySameAsBase;
    public String activeWarrantyStart;
    public String activeWarrantyEnd;

    public String sku;
    public String productName;
    public String expiry;
    public String serviceLevel;
    public String serviceSku;
    public String listPrice;
    public String buyPrice;
    public String buyCurrency;
    public String margin;
    public String exchangeMargin;
    public String country;
    public String machineAddress;

    public Address address;
    public Asset(HashMap attributes) {
        this.entityType=BasicEntityTypeEnum.ASSET;
        initEntityFromMap(attributes,true);
    }


    @Override
    public Asset initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.vendor = (String)setParameter(attributes.get("vendor"),null,this.vendor, doReplace);
            this.serialNumber = (String)setParameter(attributes.get("serialNumber"),null,this.serialNumber, doReplace);
            this.productNumber = (String)setParameter(attributes.get("productNumber"),null,this.productNumber, doReplace);
            this.category = (String)setParameter(attributes.get("category"),null,this.category, doReplace);
            this.description = (String)setParameter(attributes.get("description"),null,this.description, doReplace);
            this.baseWarrantyStart = (String)setParameter(attributes.get("baseWarrantyStart"),null,this.baseWarrantyStart, doReplace);
            this.baseWarrantyEnd = (String)setParameter(attributes.get("baseWarrantyEnd"),null,this.baseWarrantyEnd, doReplace);
            this.activeWarrantySameAsBase = parseBooleanValue( attributes, doReplace );
            this.activeWarrantyStart = (String)setParameter(attributes.get("activeWarrantyStart"),null,this.activeWarrantyStart, doReplace);
            this.activeWarrantyEnd = (String)setParameter(attributes.get("activeWarrantyEnd"),null,this.activeWarrantyEnd, doReplace);
            this.address = new Address((HashMap)setParameter(attributes.get("address"),null,this.address, doReplace));

            this.sku = (String)setParameter(attributes.get("sku"),null,this.sku, doReplace);
            this.productName = (String)setParameter(attributes.get("productName"),null,this.productName, doReplace);
            this.expiry = (String)setParameter(attributes.get("expiry"),null,this.expiry, doReplace);
            this.serviceLevel = (String)setParameter(attributes.get("serviceLevel"),null,this.serviceLevel, doReplace);
            this.serviceSku = (String)setParameter(attributes.get("serviceSku"),null,this.serviceSku, doReplace);
            this.listPrice = (String)setParameter(attributes.get("listPrice"),null,this.listPrice, doReplace);
            this.buyPrice = (String)setParameter(attributes.get("buyPrice"),null,this.buyPrice, doReplace);
            this.buyCurrency = (String)setParameter(attributes.get("buyCurrency"),null,this.buyCurrency, doReplace);
            this.margin = (String)setParameter(attributes.get("margin"),null,this.margin, doReplace);
            this.exchangeMargin = (String)setParameter(attributes.get("exchangeMargin"),null,this.exchangeMargin, doReplace);
            this.country = (String)setParameter(attributes.get("country"),country,this.country, doReplace);
            this.machineAddress = (String)setParameter(attributes.get("machineAddress"),null,this.machineAddress, doReplace);

        }
        return this;
    }


    @Override
    public HashMap asMap() {
        HashMap<String, Object> result = new HashMap<>();
        try {
            if ((id != null) && (!id.equalsIgnoreCase(""))) {
                result.put("id", id);
            }
            result.put("vendor_id",  EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.VENDOR,vendor).get("id").toString());
           // result.put("machine_address_id",  EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.ADDRESS,machineAddress).get("id").toString());
            result.put("id", "27086aa8-9058-4840-92c7-0bbdf8d82aee");
            result.put("machine_address_id", "f561d505-5427-426d-9505-8a4aea9f99fb");
            result.put("serial_no", serialNumber);
            result.put("sku", sku);
            result.put("product_name", productName);
            result.put("expiry_date", expiry);
            result.put("service_level_description", serviceLevel);
            result.put("service_sku", serviceSku);
            result.put("original_price", listPrice);
            result.put("price", buyPrice);
            result.put("buy_price", buyPrice);
            result.put("buy_price_margin", margin);
            result.put("exchange_rate_margin", exchangeMargin);
            result.put("buy_currency_id",  EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.CURRENCY,buyCurrency).get("id").toString());
            result.put("country", country);
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to convert object  to map", t);
        }
        return result;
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
    
    private Boolean parseBooleanValue( HashMap p_attributes, Boolean p_doReplace ) {
      String l_paremater = (String) setParameter( p_attributes.get( "activeWarrantySameAsBase" ), null, this.activeWarrantySameAsBase, p_doReplace );
      return l_paremater == null
          ? null 
          : Boolean.valueOf( l_paremater );
    }
    
}