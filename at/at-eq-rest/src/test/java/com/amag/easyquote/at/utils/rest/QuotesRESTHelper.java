package com.amag.easyquote.at.utils.rest;

import com.amag.easyquote.at.api.entities.Asset;
import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.steps.BaseSteps;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import static io.restassured.RestAssured.given;

public class QuotesRESTHelper extends GenericRESTHelper {
    private static final Logger logger = LoggerFactory.getLogger(QuotesRESTHelper.class);
    static public ValidatableResponse userGetsQuotes(String quotesType) {
        logger.info("Getting all quotes "+quotesType);
        return userTriesToGetQuotes(quotesType, BaseSteps.getDefaultUserToken());
    }

    static public ValidatableResponse userTriesToGetQuotes(String quotesType, String authToken) {

        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        queryParam("per_page", 500).
                        header("Authorization", "Bearer " + authToken).
                        get("ww-quotes/" + quotesType).then();
        return response;
    }


    static public ValidatableResponse userTriesToChangeQuoteOwner(String quoteId,String ownerId, String authToken) {
        ValidatableResponse response =
                given().contentType(ContentType.JSON).header("Authorization", "Bearer " + authToken).body(
                        new HashMap<>(){{
                            put("sales_unit_id", BasicEntity.salesUnitId);
                            put("keep_original_owner_as_editor", true);
                            put("owner_id", ownerId);
                            put("version_ownership", false);
                            put("transfer_linked_records_to_new_owner",false);
                        }}
                ).patch("/ww-quotes/"+quoteId+"/ownership").then();
        return response;
    }

    static public ValidatableResponse userUndoQuoteSubmission(String quoteId) {
        logger.info("Unsubmit quote "+quoteId);
        return tryUndoSubmission(quoteId, BaseSteps.getDefaultUserToken());
    }
    static public ValidatableResponse tryUndoSubmission(String quoteId, String authToken) {

        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        patch("ww-quotes/" + quoteId+"/unravel").then();
        return response;
    }


    static public HashMap userCreatesQuotes(String opportunityId, String contractType) {
        logger.info("Creating quote for opportunity "+opportunityId+" and contract type "+contractType);
        ValidatableResponse response=userTriesToCreateQuotes(opportunityId, contractType, BaseSteps.getDefaultUserToken());
        response.assertThat().statusCode(201);
        return response.extract().as(HashMap.class);
    }
    static public ValidatableResponse userTriesToCreateQuotes(String opportunityId,String contractType, String authToken) {

        ValidatableResponse response =
                given().log().all().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        body("{\"opportunity_id\":\""+opportunityId+"\",\"contract_type\":\""+contractType+"\"}").
                        post("ww-quotes").then();
        return response;
    }
    static public ValidatableResponse userAddsAssetToTheQuote(String quoteId,  List<Asset> assets) {
        logger.info("Adding assets to  quotes "+ quoteId+" "+assets.stream().map(it->it.asJSONString()).collect(Collectors.joining()));
        return userTriesToAddAssetToTheQuote(quoteId, assets, BaseSteps.getDefaultUserToken());
    }
    static public ValidatableResponse userTriesToAddAssetToTheQuote(String quoteId, List<Asset> assets, String authToken) {

        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        body("{\"stage\": \"Contacts\",\"assets\":["+ assets.stream().map(it->it.asJSONString()).collect(Collectors.joining(","))+"]}").
                        patch("ww-quotes/"+quoteId+"/assets").then();
        return response;
    }
}
