package com.amag.easyquote.at.utils.rest;

import com.amag.easyquote.at.api.entities.User;
import com.amag.easyquote.at.api.steps.BaseSteps;
import com.amag.easyquote.at.utils.PropertiesHelper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;

import static io.restassured.RestAssured.given;

public class GenericRESTHelper  {
    static {
        RestAssured.baseURI = PropertiesHelper.getPropValue(PropertiesHelper.BASE_API_URL_PROP_NAME);
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        RestAssured.useRelaxedHTTPSValidation();
    }

    static public ValidatableResponse userTriesToLogin(String email, String password) {
        ValidatableResponse response =
                given().log().all().
                        contentType(ContentType.JSON).
                        body("{\"email\":\""+email+"\", \"password\":\""+password+"\" }").
                        post("/auth/signin").then();
        return response;
    }

    static public ValidatableResponse userLogsOut() {
        ValidatableResponse response =
                given().header("Authorization", "Bearer " + BaseSteps.defaultUser.get().authToken).get("/auth/logout").then();
        return response;
    }

    static public ValidatableResponse userTriesToLogin(User user) {
        return userTriesToLogin(user.email, user.password);
    }

    }
