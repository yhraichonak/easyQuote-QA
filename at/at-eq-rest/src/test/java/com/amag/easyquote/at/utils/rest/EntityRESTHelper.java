package com.amag.easyquote.at.utils.rest;

import com.amag.easyquote.at.api.entities.BasicEntity;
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
import java.util.Map;
import java.util.stream.Collectors;

import static io.restassured.RestAssured.given;

public class EntityRESTHelper {
    private static final Logger logger = LoggerFactory.getLogger(EntityRESTHelper.class);

    static public ValidatableResponse deleteEntity(BasicEntity entity) {
        logger.info("Deleting " + entity.entityType + " with id " + entity.id);
        return userTriesToDeleteEntity(entity, BaseSteps.getDefaultUserToken());
    }

    static public ValidatableResponse userTriesToDeleteEntity(BasicEntity entity, String authToken) {

        ValidatableResponse response =
                given().
                        //log().all().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        delete("/" + entity.entityType.multiVal + "/" + entity.id).then();
        //.log().all();
        return response;
    }
    static public ValidatableResponse updateEntity(BasicEntity.BasicEntityTypeEnum entityType, String entityId, HashMap entityAttributes) {
        logger.info("Updating "+entityType+ " with id "+entityId);
        return userTriesToUpdateEntity(entityType,entityId, entityAttributes, BaseSteps.getDefaultUserToken());
    }

    static public ValidatableResponse userTriesToUpdateEntity(BasicEntity.BasicEntityTypeEnum entityType,String entityId, HashMap entityAttributes, String authToken) {

        ValidatableResponse response =
                given().
                        //log().all().
                                contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        body(entityAttributes).
                        patch("/" + entityType.multiVal + "/" + entityId).then();
        //.log().all();
        return response;
    }


    static public ValidatableResponse createEntity(BasicEntity entity) {
        return createEntity(entity, false);
    }

    static public ValidatableResponse createEntity(BasicEntity entity, Boolean isMultipart) {
        logger.info("Creating "+entity.entityType+ " entity "+entity.asJSONString());
        return isMultipart?userTriesToCreateEntityMultipart(entity, BaseSteps.getDefaultUserToken()):userTriesToCreateEntity(entity, BaseSteps.getDefaultUserToken());
    }

    static public ValidatableResponse userTriesToCreateEntity(BasicEntity entity, String authToken) {

        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        body(entity.asJSONString()).
                        post("/" + entity.entityType.multiVal ).then();
        return response;
    }

    static public ValidatableResponse userTriesToCreateEntityMultipart(BasicEntity entity, String authToken) {

        ValidatableResponse response =
                given().
                        contentType("multipart/form-data").
                        accept("application/json, text/plain, */*").
                        header("Authorization", "Bearer " + authToken).
                        queryParams(entity.asMap()).
                        post("/" + entity.entityType.multiVal ).then();
        return response;
    }

    static public ValidatableResponse userTriesToGetEntities(BasicEntity.BasicEntityTypeEnum entityType, String searchValue, String authToken) {

        String relativeUrl = "/" + entityType.multiVal;
        if (entityType == BasicEntity.BasicEntityTypeEnum.CURRENCY) {
            relativeUrl = "/data" + relativeUrl;
        }
        ValidatableResponse response = ((searchValue == null) || searchValue.isEmpty()) ?
                given().
                        contentType(ContentType.JSON).
                        queryParam("per_page", 500).
                        header("Authorization", "Bearer " + authToken).
                        get(relativeUrl).then().log().ifError() :
                given().
                        contentType(ContentType.JSON).
                        queryParam("search", searchValue).
                        queryParam("per_page", 500).
                        header("Authorization", "Bearer " + authToken).
                        get(relativeUrl).then();
        return response;
    }

    static public ValidatableResponse userTriesToGetEntityDetails(BasicEntity.BasicEntityTypeEnum entityType, String id, String authToken) {
        ValidatableResponse response =given(). contentType(ContentType.JSON).header("Authorization", "Bearer " + authToken).get("/" +
                ((entityType == BasicEntity.BasicEntityTypeEnum.CUSTOMER)? BasicEntity.BasicEntityTypeEnum.COMPANY.multiVal: entityType.multiVal) + "/" + id).then();
        return response;
    }

    static public HashMap userGetsEntityDetails(BasicEntity.BasicEntityTypeEnum entityType, String id) {
        ValidatableResponse response =given(). contentType(ContentType.JSON).header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).get("/" +
                ((entityType == BasicEntity.BasicEntityTypeEnum.CUSTOMER)? BasicEntity.BasicEntityTypeEnum.COMPANY.multiVal: entityType.multiVal) + "/" + id).then();
        return response.extract().as(HashMap.class);
    }
    static public ValidatableResponse userSyncsEntity(BasicEntity entity) {
        return userTriesToSyncEntity(entity, BaseSteps.getCurrentUser().authToken);
    }
    static public ValidatableResponse userSyncsEntity(String type, String id) {
        return userTriesToSyncEntity(type, id, BaseSteps.getDefaultUserToken());
    }
    static public ValidatableResponse userTriesToSyncEntity(BasicEntity entity, String authToken) {
        return userTriesToSyncEntity(entity.entityType.name(),entity.id,authToken);
    }

    static public ValidatableResponse userTriesToSyncEntity(String entityTypeStr, String id,  String authToken) {

        ValidatableResponse response = given().
                contentType(ContentType.JSON).
                accept("application/json, text/plain, */*").
                header("Authorization", "Bearer " + authToken).
                body("{\"model\":{\"id\":\""+id+"\",\"type\":\""+ entityTypeStr.substring(0, 1).toUpperCase() + entityTypeStr.substring(1) +"\"}}").
                patch("/pipeliner/sync-model" ).then();
        return response;
    }

    static public ValidatableResponse userTriesToUpdateEntityWithMultipart(BasicEntity entity, String authToken) {

        ValidatableResponse response =given().config(RestAssured.config().encoderConfig(EncoderConfig.encoderConfig().encodeContentTypeAs("multipart/form-data", ContentType.TEXT))).
                contentType("multipart/form-data").
                header("Authorization", "Bearer " + authToken).
                queryParams(entity.asMap()).
                patch("/" + ((entity.entityType == BasicEntity.BasicEntityTypeEnum.CUSTOMER)?BasicEntity.BasicEntityTypeEnum.COMPANY.multiVal: entity.entityType.multiVal) + "/" + entity.id).then();
        return response;
    }

    static public ValidatableResponse userTriesToUpdateEntityWithForm(BasicEntity entity, String authToken) {
        Map entityMap = entity.asMap();
        entityMap.put("_method", "PATCH");
        ValidatableResponse response = given().config(RestAssured.config().encoderConfig(EncoderConfig.encoderConfig().encodeContentTypeAs("multipart/form-data", ContentType.TEXT))).
                contentType(ContentType.URLENC).accept(ContentType.JSON).
                header("Authorization", "Bearer " + authToken).
                formParams(entityMap).
                //TODO: Get rid of hard-coded vendor id
                        formParam("vendors[]", "4a04ca21-ae11-491b-8ae7-4e107e104204").
                        post("/" + ((entity.entityType == BasicEntity.BasicEntityTypeEnum.CUSTOMER) ? BasicEntity.BasicEntityTypeEnum.COMPANY.multiVal : entity.entityType.multiVal) + "/" + entity.id).then();
        if (response.extract().statusCode() == 500) {
            throw new AssertionError("Error occurs on attempt to update entity: " + entityMap);
        }
        return response;
    }

    static public ValidatableResponse userUpdatesEntity(BasicEntity entity) {
        return userTriesToUpdateEntityWithForm(entity, BaseSteps.getDefaultUserToken());
    }

    static public List<HashMap> getEntitiesByText(BasicEntity.BasicEntityTypeEnum entityType, String searchValue) {
       logger.info("Getting "+entityType+ " entities by text ["+searchValue+"]");
       ValidatableResponse response= userTriesToGetEntities(entityType, null, BaseSteps.getDefaultUserToken());
        List<HashMap> matchingEntries;
       if (response.extract().as(Object.class) instanceof HashMap) {
           matchingEntries =
                   ((List<HashMap>) response.extract().as(HashMap.class).get("data"))
                     .stream().filter(it->it.toString().contains(searchValue)).collect(Collectors.toList());
       }else{
           matchingEntries= (List<HashMap>)response.extract().as(ArrayList.class)
                   .stream().filter(it->it.toString().contains(searchValue)).collect(Collectors.toList());
       }
        return matchingEntries;
    }
    static public List<HashMap> getEntities(BasicEntity.BasicEntityTypeEnum entityType) {
        logger.info("Getting all "+entityType+ " entities");
        List<HashMap> matchingEntries =
                (List<HashMap>) userTriesToGetEntities(entityType, null, BaseSteps.getDefaultUserToken())
                        .extract().as(HashMap.class).get("data");
        return matchingEntries;
    }
    static public HashMap getEntityByText(BasicEntity.BasicEntityTypeEnum entityType,String searchValue) {
        return getEntitiesByText(entityType,searchValue).get(0);
    }
    static public String getEntityIdByText(BasicEntity.BasicEntityTypeEnum entityType,String searchValue) {
        return getEntitiesByText(entityType,searchValue).get(0).get("id").toString();
    }
    static public HashMap getEntityDetailsByText(BasicEntity.BasicEntityTypeEnum entityType,String searchValue) {
        logger.info("Finding entity "+entityType+" details by text "+searchValue);
          return userTriesToGetEntityDetails(
                  entityType,
                  getEntityByText(entityType, searchValue).get("id").toString(),BaseSteps.getDefaultUserToken()).extract().as(HashMap.class);

    }

}
