package com.amag.easyquote.at.api.entities;

import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.hu.Ha;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Company extends  BasicEntity{

    public String companyName;
    public String type;
    public String vendor="Cisco";
    public List<Vendor> vendors;
    public String vendorsString;
    public String emailAddress;
    public String taxType;
    public String vatNumber;
    public String category;
    public String phone;
    public String website;
    public String source;
    public String logo;

    public List<Address> addresses;
    public List<Contact> contacts;
    public String addressesString;
    public String contactsString;
    public Company() {
        this.entityType=BasicEntityTypeEnum.COMPANY;
    }
    public Company(HashMap attributes) {
        this.entityType=BasicEntityTypeEnum.COMPANY;
        initEntityFromMap(attributes,true);
    }
    public Company(String name) {
        this.entityType=BasicEntityTypeEnum.COMPANY;
      this.companyName=name;
    }

    @Override
    public Company initEntityFromMap(HashMap attributes, Boolean doReplace) {
        if (attributes != null) {
            super.initEntityFromMap(attributes, doReplace);
            this.id = (String) setParameter(attributes.get("id"), null, this.id, doReplace);
            this.type = (String) setParameter(attributes.get("type"), null, this.type, doReplace);
            this.companyName = (String) setParameter(attributes.get("name"), null, this.companyName, doReplace);
            this.category = (String) setParameter(attributes.get("category"), null, this.category, doReplace);
            this.taxType = (String) setParameter(attributes.get("vat_type"), null, this.taxType, doReplace);
            this.vatNumber = (String) setParameter(attributes.get("vat"), null, this.vatNumber, doReplace);
            this.emailAddress = (String) setParameter(attributes.get("email"), null, this.emailAddress, doReplace);
            this.source = (String) setParameter(attributes.get("source"), null, this.source, doReplace);
            this.vendor = (String)setParameter(attributes.get("vendor"), null, this.vendor, doReplace);
            this.phone = (String)setParameter(attributes.get("phone"), null, this.phone, doReplace);
            this.website = (String)setParameter(attributes.get("website"), null, this.website, doReplace);
            if (attributes.get("vendors") instanceof ArrayList){
                this.vendors=(ArrayList)attributes.get("vendors");
            }else {
                this.vendorsString = (String)setParameter(attributes.get("vendors"), null, this.vendorsString, doReplace);
            }
            if (attributes.get("addresses") instanceof ArrayList){
                this.addresses=(ArrayList)attributes.get("addresses");
            }else {
                this.addressesString = (String)setParameter(attributes.get("addresses"), null, this.addressesString, doReplace);
            }
            if (attributes.get("contacts") instanceof ArrayList){
                this.contacts=(ArrayList)attributes.get("contacts");
            }else {
                this.contactsString = (String)setParameter(attributes.get("contacts"), null, this.contactsString, doReplace);
            }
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
            result.put("name", companyName);
            result.put("type", type);
            result.put("category", category);
            result.put("vat", vatNumber);
            result.put("vat_type", taxType);
            result.put("email", emailAddress);
            result.put("source", source);
            result.put("phone", phone);
            result.put("website", website);
            result.put("sales_unit_id", salesUnitId);

            if ((vendor != null) && (!vendor.equalsIgnoreCase(""))) {
                result.put("vendors[]",  EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.VENDOR,vendor).get("id"));
            }
            if ((contactsString != null) && (!contactsString.equalsIgnoreCase(""))) {
                for (int i=0; i<contactsString.split(",").length; i++){
                    result.put("contacts["+i+"][id]",
                            EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.CONTACT,contactsString.split(",")[i]).get("id").toString());
                }
            }else{
                if (contacts!=null) {
                    for (Object contact : contacts) {
                        result.put("contacts[" + contacts.indexOf(contact) + "][id]",
                                (contact instanceof HashMap) ? ((HashMap) contact).get("id").toString() : ((Contact) contact).id);
                        result.put("contacts[" + contacts.indexOf(contact) + "][is_default]",
                                (contact instanceof HashMap) ? ((HashMap) contact).get("is_default").toString() : ((Contact) contact).idDefault);

                        //result.put("contacts[" + contacts.indexOf(contact) + "][is_default]",false);
                    }
                }
            }
            if ((addressesString != null) && (!addressesString.equalsIgnoreCase(""))) {
                for (int i=0; i<addressesString.split(",").length; i++){
                    result.put("addresses["+i+"][id]",
                            EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.ADDRESS,addressesString.split(",")[i]).get("id").toString());

                }
            }else{
                if (addresses!=null) {
                    for (Object address : addresses) {
                        result.put("addresses[" + addresses.indexOf(address) + "][id]",
                                (address instanceof HashMap) ? ((HashMap) address).get("id").toString() : ((Address) address).id);
                        result.put("addresses[" + addresses.indexOf(address) + "][is_default]",
                                (address instanceof HashMap) ? ((HashMap) address).get("is_default").toString() : ((Address) address).isDefault);

                    }
                }
            }
//            if ((vendorsString != null) && (!vendorsString.equalsIgnoreCase(""))) {
//                for (int i=0; i<vendorsString.split(",").length; i++){
//                    result.put("vendors["+i+"][id]",
//                            EntityRESTHelper.getEntityByText(BasicEntityTypeEnum.VENDOR,vendorsString.split(",")[i]).get("id").toString());
//                }
//            }else{
//                if (vendors!=null) {
//                    for (Object vendor : vendors) {
//                        result.put("vendors[" + vendors.indexOf(vendor) + "][id]",
//                                (vendor instanceof HashMap) ? ((HashMap) vendor).get("id").toString() : ((Vendor) vendor).id);
//                    }
//                }
//            }

        } catch (Throwable t) {
            throw new AssertionError("There is an error during the attempt to convert object  to map", t);
        }
        return result;
    }
    @Override
    public String  getSearchField(){
        return this.companyName;
    }

    public Company  addContact(Contact contact){
        this.contacts.add(contact);
        return this;
    }

    public Company  addAddress(Address address){
        this.addresses.add(address);
        return this;
    }
}