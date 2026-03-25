package com.amag.easyquote.at.utils.rest;

import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.entities.Opportunity;
import com.amag.easyquote.at.api.steps.BaseSteps;
import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

import static io.restassured.RestAssured.given;

public class OpportunityRESTHelper extends GenericRESTHelper {
    private static final Logger logger = LoggerFactory.getLogger(OpportunityRESTHelper.class);
    static public ValidatableResponse lostOpportunity(Opportunity opportunity) {
        logger.info("Loosing opportunity "+opportunity.id);
        return userTriesToLostOpportunity(opportunity, BaseSteps.getDefaultUserToken());
    }

    static public ValidatableResponse userTriesToLostOpportunity(Opportunity opportunity, String authToken) {

        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        patch("/opportunities/" + opportunity.id + "/lost").then();
        return response;
    }

    static public ValidatableResponse userChangesOpportunityStage(Opportunity opportunity, String stage) {
        String stageId= getOpportunityStages(stage).stream().filter(it->it.get("stage_name").toString().equalsIgnoreCase(stage)).findFirst().get().get("stage_id").toString();
        return userTriesToChangeOpportunityStage(opportunity,stageId ,BaseSteps.getDefaultUserToken(true));
    }

    static public ValidatableResponse userTriesToChangeOpportunityStage(Opportunity opportunity, String stageId,  String authToken) {
        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).body(   new HashMap<>(){{
                            put("stage_id", stageId);
                            put("order_in_stage", 0);
                        }}).patch("/opportunities/" + opportunity.id + "/stage").then();
        return response;
    }


    static public List<HashMap> getOpportunityStages(String stageName) {

          List<HashMap> stages=      given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken(true))
                        .get("pipelines/default/stage-opportunity").then().extract().as(List.class);

        return stages;
    }

    static public ArrayList<HashMap> userUploadOpportunity(File pipelinerDataFile) {
        logger.info("Uploading opportunity from file "+pipelinerDataFile.getAbsolutePath());
        ValidatableResponse response=userTriesToUploadOpportunity(pipelinerDataFile, BaseSteps.getDefaultUserToken(true));
        response.assertThat().statusCode(201);
        return (ArrayList<HashMap>)response.extract().as(HashMap.class).get("opportunities");
    }
    static public ValidatableResponse userTriesToUploadOpportunity(File pipelinerDataFile, String authToken) {

        ValidatableResponse response =
                given().
                        //log().all().
                        contentType("multipart/form-data").
                        header("Authorization", "Bearer " + authToken).
                        multiPart("opportunities_file", pipelinerDataFile).
                        post("/opportunities/upload ").then();
                        //.log().all();
        return response;
    }

    static public ValidatableResponse userTriesToChangeOpportunityOwner(String opportunityId,String ownerId, String authToken) {
        ValidatableResponse response =
                given().contentType(ContentType.JSON).header("Authorization", "Bearer " + authToken).body(
                               new HashMap<>(){{
                                   put("sales_unit_id", BasicEntity.salesUnitId);
                                   put("keep_original_owner_as_editor", true);
                                   put("owner_id", ownerId);
                                   put("transfer_linked_records_to_new_owner",false);
                               }}
                        ).patch("/opportunities/"+opportunityId+"/ownership").then();
        return response;
    }
    static public ArrayList<HashMap> userUploadsOpportunity(File pipelinerDataFile, File accountDataFile,File contactDataFile) {

        ValidatableResponse response =null;
                if ((accountDataFile==null)&&(contactDataFile==null)) {
                    response = given().contentType("multipart/form-data").
                            header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).
                            multiPart("opportunities_file", pipelinerDataFile).
                            post("/opportunities/upload ").then();
                }else if ((accountDataFile!=null)&&(contactDataFile==null))
                {
                    response = given().contentType("multipart/form-data").
                            header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).
                            multiPart("opportunities_file", pipelinerDataFile).
                            multiPart("accounts_data_file", accountDataFile).
                            post("/opportunities/upload ").then();
                }else if ((accountDataFile!=null)&&(contactDataFile!=null))
                {
                    response = given().contentType("multipart/form-data").
                            header("Authorization", "Bearer " + BaseSteps.getDefaultUserToken()).
                            multiPart("opportunities_file", pipelinerDataFile).
                            multiPart("accounts_data_file", accountDataFile).
                            multiPart("account_contacts_file", contactDataFile).
                            post("/opportunities/upload ").then();
                }
        return  (ArrayList<HashMap>)response.extract().as(HashMap.class).get("opportunities");
    }

    static public ValidatableResponse userSaveOpportunities(List<String> opportunitiesIds) {
        logger.info("Saving opportunities "+opportunitiesIds.stream().collect(Collectors.joining()));
        ValidatableResponse response= userTriesToSaveOpportunities(opportunitiesIds, BaseSteps.getDefaultUserToken(true));
        response.assertThat().statusCode(204);
        return response;
    }

    static public ValidatableResponse userTriesToSaveOpportunities(List<String> opportunitiesIds, String authToken) {

        ValidatableResponse response =
                given().
                        contentType(ContentType.JSON).
                        header("Authorization", "Bearer " + authToken).
                        body("{\"opportunities\":["+opportunitiesIds.stream().map(it->"\""+it+"\"").collect(Collectors.joining(","))+"]}").
                        patch("/opportunities/save").then();
        return response;
    }
}
