package com.amag.easyquote.at.api.entities;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;

public class Contact extends  BasicEntity{
    public String contactType;
    public String jobTitle;
    public String firstName;
    public String lastName;
    public String phone;
    public String mobile;
    public String email;
    public String verified;
    public String idDefault;
    public Contact() {
        this.entityType=BasicEntityTypeEnum.CONTACT;
    }
    public Contact(HashMap attributes) {
        this.entityType=BasicEntityTypeEnum.CONTACT;
        initEntityFromMap(attributes,true);
    }
    @Override
    public Contact initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.jobTitle = (String)setParameter(getEntityAttributeFromMap(attributes,"jobTitle","Job Title"),null,this.jobTitle, doReplace);
            this.contactType = (String)setParameter(getEntityAttributeFromMap(attributes,"contactType","Type"),null,this.jobTitle, doReplace);
            this.firstName = (String)setParameter(getEntityAttributeFromMap(attributes,"firstName","First Name"),null,this.firstName, doReplace);
            this.lastName = (String)setParameter(getEntityAttributeFromMap(attributes,"lastName","Last Name"),null,this.lastName, doReplace);
            this.phone = (String)setParameter(getEntityAttributeFromMap(attributes,"phone","Phone"),null,this.phone, doReplace);
            this.mobile = (String)setParameter(getEntityAttributeFromMap(attributes,"mobile","Mobile"),null,this.mobile, doReplace);
            this.email = (String)setParameter(getEntityAttributeFromMap(attributes,"email","Email"),null,this.email, doReplace);
            this.verified = (String) setParameter(getEntityAttributeFromMap(attributes,"verified","Verified"),null,this.verified, doReplace);
            this.idDefault = (String) setParameter(getEntityAttributeFromMap(attributes,"default","Default"),null,this.idDefault, doReplace);

        }
        return this;
    }
    @Override
    public String  getSearchField(){
        return this.email;
    }

    public  Contact withEmail(String email){
        this.email=email;
        return this;
    }
    @Override
    public String asJSONString() {
        String resultString;
        HashMap<String, Object> result = new HashMap<>();
        try {
            if ((id != null) && (!id.equalsIgnoreCase(""))) {
                result.put("id", id);
            }
            result.put("contact_type",contactType );
            result.put("first_name", firstName);
            result.put("last_name", lastName);
            result.put("email", email);
            result.put("is_verified",verified);
            result.put("is_default", idDefault);
            result.put("sales_unit_id", salesUnitId);
            resultString = new ObjectMapper().writeValueAsString(result);
        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to parse JSON", t);
        }
        return resultString;
    }
}