package com.amag.easyquote.at.utils.rest;

import com.amag.easyquote.at.api.steps.BaseSteps;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import static io.restassured.RestAssured.given;

public class RescueQuotesRESTHelper extends GenericRESTHelper {
    private static final Logger logger = LoggerFactory.getLogger(RescueQuotesRESTHelper.class);


    static public ValidatableResponse getRescueQuotesCustomers() {
        ValidatableResponse response =
                given().log().all().
                        header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).
                        contentType(ContentType.JSON).
                        get("/quotes/customers").then();
        return response;
    }
    static public ValidatableResponse userTriesToCreateRescueQuoteCustomer(
            String intCompanyId,
            String name,
            String vendorId,
            String vatTaxNumber,
            String email,
            String validUntilDate,
            String supportStartDate,
            String supportEndDate,
            String serviceLevel,
            List<String> addressesIds,
            List<String> contactIds) {
        ValidatableResponse response =
                given().log().all().
                        header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).
                        contentType(ContentType.JSON).
                        body("{" +
                                "\"int_company_id\":\""+intCompanyId+"\"," +
                                "\"customer_name\":\""+name+"\"," +
                                "\"vendors\":["+vendorId+"]," +
                                "\"addresses\":"+addressesIds.toString()+"," +
                                "\"contacts\":"+contactIds.toString()+"," +
                                "\"quotation_valid_until\":\""+validUntilDate+"\"," +
                                "\"support_start_date\":\""+supportStartDate+"\"," +
                                "\"support_end_date\":\""+supportEndDate+"\"," +
                                "\"email\":\""+email+"\"," +
                                "\"service_levels\":[{\"service _evel\":\""+serviceLevel+"\"}]," +
                                "\"vat\":\""+vatTaxNumber+"\"" +
                                " }").
                        post("/quotes/customers").then();
        return response;
    }
}
