package com.amag.easyquote.at.utils.rest;

import com.amag.easyquote.at.api.steps.BaseSteps;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class AppointmentsRESTHelper extends GenericRESTHelper {
    private static final Logger logger = LoggerFactory.getLogger(AppointmentsRESTHelper.class);

    static public ValidatableResponse createOpportunityAppointment(HashMap taskAttributes) {
        logger.info("User creates appointment. " + taskAttributes.toString());
        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).body(taskAttributes).
                        post("/appointments").then();
        return response;
    }
}