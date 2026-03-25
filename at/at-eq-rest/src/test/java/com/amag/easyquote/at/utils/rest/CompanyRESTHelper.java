package com.amag.easyquote.at.utils.rest;

import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.entities.Company;
import com.amag.easyquote.at.api.steps.BaseSteps;
import io.restassured.RestAssured;
import io.restassured.config.EncoderConfig;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static io.restassured.RestAssured.given;

public class CompanyRESTHelper extends GenericRESTHelper {
    private static final Logger logger = LoggerFactory.getLogger(CompanyRESTHelper.class);
    static public void clearUnverifiedCompanyContacts(Company company) {

        logger.info("Clearing unverified ["+company.companyName+"] company contacts");
        if (company.addresses==null) {
            if (company.id!=null){
                company = new Company(EntityRESTHelper.userGetsEntityDetails(BasicEntity.BasicEntityTypeEnum.COMPANY, company.id));
            }else {
                company = new Company(EntityRESTHelper.getEntityDetailsByText(BasicEntity.BasicEntityTypeEnum.COMPANY, company.companyName));
            }
        }
        EntityRESTHelper.userGetsEntityDetails(BasicEntity.BasicEntityTypeEnum.COMPANY, company.id);
        for (Object contact: company.contacts){
            if (contact instanceof  HashMap){
                if (!((HashMap)contact).get("is_verified").toString().equalsIgnoreCase("true")){
                    CompanyRESTHelper.detachContactFromCompany(company.id, ((HashMap)contact).get("id").toString());
                }
            }
        }
    }

    static public ValidatableResponse userTriesToChangeCompanyOwner(String companyId,String ownerId, String authToken) {
        ValidatableResponse response =
                given().contentType(ContentType.JSON).header("Authorization", "Bearer " + authToken).body(
                        new HashMap<>(){{
                            put("sales_unit_id", BasicEntity.salesUnitId);
                            put("keep_original_owner_as_editor", true);
                            put("owner_id", ownerId);
                            put("transfer_linked_records_to_new_owner",false);
                        }}
                ).patch("/companies/"+companyId+"/ownership").then();
        return response;
    }

    static public void clearEmptyCompanyAddresses(Company company) {

        logger.info("Clearing unverified ["+company.companyName+"] company addresses");
        if (company.addresses==null) {
            if (company.id!=null){
                company = new Company(EntityRESTHelper.userGetsEntityDetails(BasicEntity.BasicEntityTypeEnum.COMPANY, company.id));
            }else {
                company = new Company(EntityRESTHelper.getEntityDetailsByText(BasicEntity.BasicEntityTypeEnum.COMPANY, company.companyName));
            }
        }


        List defaultAddresses=new ArrayList<>();
        for (Object address: company.addresses){
            if (address instanceof  HashMap){
                if (((HashMap)address).get("address_1")==null){
                    detachAddressFromCompany(company.id,((HashMap)address).get("id").toString());
                }
            }
        }
        company.addresses=defaultAddresses;
        EntityRESTHelper.userUpdatesEntity(company);
    }
    static public ValidatableResponse detachAddressFromCompany(String companyId,String addressId) {
        ValidatableResponse response = given().config(RestAssured.config().encoderConfig(EncoderConfig.encoderConfig().encodeContentTypeAs("multipart/form-data", ContentType.TEXT))).
                contentType(ContentType.URLENC).accept(ContentType.JSON).
                header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).
                patch("/companies/"+companyId+"/addresses/"+addressId).then();

        return response;
    }
    static public ValidatableResponse detachContactFromCompany(String companyId,String contactId) {
        ValidatableResponse response = given().config(RestAssured.config().encoderConfig(EncoderConfig.encoderConfig().encodeContentTypeAs("multipart/form-data", ContentType.TEXT))).
                contentType(ContentType.URLENC).accept(ContentType.JSON).
                header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).
                patch("/companies/"+companyId+"/contacts/"+contactId+"/detach").then();

        return response;
    }
}
