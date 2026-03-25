package com.amag.easyquote.at.utils.rest;

import com.amag.easyquote.at.api.steps.BaseSteps;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class UsersRESTHelper extends GenericRESTHelper {
    private static final Logger logger = LoggerFactory.getLogger(UsersRESTHelper.class);

    static public ValidatableResponse getUsersList() {
        logger.info("User gets users list task.");
        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).
                        get("/users/list").then();
        return response;
    }

    static public HashMap getUserByEmail(String targetEmail) {
        logger.info("User gets user by email :" + targetEmail);
        ArrayList<HashMap> userAttributes = getUsersList().extract().as(ArrayList.class);
        return userAttributes.stream().filter(it -> it.get("email").toString().equalsIgnoreCase(targetEmail)).findFirst().orElse(null);
    }
}