package com.amag.easyquote.at.utils.rest;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.RestAssured.given;

public class NotificationsRESTHelper extends GenericRESTHelper {
    private static final Logger logger = LoggerFactory.getLogger(NotificationsRESTHelper.class);

    static public ValidatableResponse markAllAsRead(String authToken) {
        logger.info("Marking all notifications as read.");
        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        put("/notifications").then();
        return response;
    }

    static public ValidatableResponse deleteAll(String authToken) {
        logger.info("Deleting all notifications.");
        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        delete("/notifications").then();
        return response;
    }
}