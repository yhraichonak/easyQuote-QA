package com.amag.easyquote.at.utils.rest;

import com.amag.easyquote.at.api.steps.BaseSteps;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class SalesUnitsRESTHelper extends GenericRESTHelper {
    private static final Logger logger = LoggerFactory.getLogger(SalesUnitsRESTHelper.class);

    static public ValidatableResponse getUnitsList() {
        logger.info("User gets sales units list.");
        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken(true)).
                        get("/sales-units/list").then();
        return response;
    }

    static public HashMap getSalesUnitByName(String unitName) {
        logger.info("User gets sales unit by name :" + unitName);
        ArrayList<HashMap> userAttributes = ((ArrayList)getUnitsList().extract().as(HashMap.class).get("data"));
        return userAttributes.stream().filter(it -> it.get("unit_name").toString().equalsIgnoreCase(unitName)).findFirst().orElse(null);
    }
}