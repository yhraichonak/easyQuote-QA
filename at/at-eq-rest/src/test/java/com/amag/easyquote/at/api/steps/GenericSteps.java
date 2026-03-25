package com.amag.easyquote.at.api.steps;

import com.amag.easyquote.at.api.entities.*;
import com.amag.easyquote.at.api.entities.discounts.MultiYear;
import com.amag.easyquote.at.api.entities.discounts.PrePay;
import com.amag.easyquote.at.api.entities.discounts.Promotion;
import com.amag.easyquote.at.api.entities.discounts.SND;
import com.amag.easyquote.at.utils.ExcelHelper;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.rest.EntityRESTHelper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.ValidatableResponse;
import org.hamcrest.MatcherAssert;
import org.hamcrest.io.FileMatchers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

public class GenericSteps extends BaseSteps {
    private static final Logger logger = LoggerFactory.getLogger(GenericSteps.class);

    @Given("^Utility info: description=(.*)")
    public void utility_info_storage(String utilInfoStr) {
    }

    @Given("^Wait for (\\d)+ seconds$")
    public void wait_for_n_seconds(String timeout) {
        waitForTimeout(Integer.parseInt(timeout));
    }

    @Given("^Artificial fail")
    public void artificial_fail() {
        throw new AssertionError("Artificial fail");
    }

    @When("^User prepares (opportunity|) xlsx-file '(.*)'$")
    public void prepareXLSCFile(String itemType, String filePath) {
        String opportunityName = "at_opportunity_" + System.currentTimeMillis();
        File sourceFile = FileHelper.getResourceFile("testdata/" + filePath);
        ExcelHelper.replaceStringInFile(sourceFile, new File(sourceFile.getName().replace(".xlsx", "") + "_updated.xlsx"),
                "[OPPORTUNITY_NAME]", opportunityName);
    }

    @When("^The contact is added to (company|customer) '(.*)'$")
    public void addTheContactToCustomer(String entityType, String name ) {
       Contact currentContact=getCurrentContact();
       if (entityType.equalsIgnoreCase("company")) {
           Company companyObject = new Company().initEntityFromMap(
                   EntityRESTHelper.getEntityDetailsByText(BasicEntity.BasicEntityTypeEnum.getEnum(entityType), processParameter(name)),false);
           companyObject.addContact(currentContact);
           EntityRESTHelper.userUpdatesEntity(companyObject);
           addCurrentEntity(companyObject);
       }else{
           Customer customerObject = new Customer(EntityRESTHelper.getEntityDetailsByText(BasicEntity.BasicEntityTypeEnum.getEnum(entityType), processParameter(name)));
           customerObject.addContact(currentContact);
           EntityRESTHelper.userUpdatesEntity(customerObject);
           addCurrentEntity(customerObject);
       }
    }


    @Then("^verify that downloaded file equals to \"(.*)\" file")
    public void verifyDownloadedFile(String targetFilename) {
        File expectedFile = FileHelper.getResourceFile(targetFilename);
        File actualFile = getCurrentDownload();
        try {
            MatcherAssert.assertThat(actualFile, FileMatchers.aFileWithSize(Files.size(expectedFile.toPath())));
        } catch (Throwable t) {
            throw new AssertionError("Unable to get size of downloaded file ", t);
        }
    }

    @When("^The address is added to (company|customer) '(.*)'$")
    public void addTheAddressToCustomer(String entityType, String name ) {
        Address currentAddress=getCurrentAddress();
        if (entityType.equalsIgnoreCase("company")) {
            Company companyObject = new Company(EntityRESTHelper.getEntityDetailsByText(BasicEntity.BasicEntityTypeEnum.getEnum(entityType), processParameter(name)));
            companyObject.addAddress(currentAddress);
            EntityRESTHelper.userUpdatesEntity(companyObject);
            addCurrentEntity(companyObject);
        }else{
            Customer customerObject = new Customer(EntityRESTHelper.getEntityDetailsByText(BasicEntity.BasicEntityTypeEnum.getEnum(entityType), processParameter(name)));
            customerObject.addAddress(currentAddress);
            EntityRESTHelper.userUpdatesEntity(customerObject);
            addCurrentEntity(customerObject);
        }
    }

    @When("^The (promotion|snd promotion|prepay promotion|multi-year promotion) has been configured(| ignoring existing)$")
    public void tryToCreatePromotionEntity(String itemType, String mode, String entityAtttributesMap) {
        BasicEntity.BasicEntityTypeEnum entityType;
        if (itemType.equalsIgnoreCase("promotion")) entityType = BasicEntity.BasicEntityTypeEnum.PROMOTION;
        else if (itemType.contains("snd")) entityType = BasicEntity.BasicEntityTypeEnum.SND;
        else if (itemType.contains("prepay")) entityType = BasicEntity.BasicEntityTypeEnum.PREPAY;
        else if (itemType.contains("multi-year ")) entityType = BasicEntity.BasicEntityTypeEnum.MULTIYEAR;
        else throw new RuntimeException("Unknown promotion specified " + itemType);
        tryToCreateEntity(entityType.multiVal, mode, entityAtttributesMap);
    }


    @When("^The (address|contact) has been configured(| ignoring existing)$")
    public static void tryToCreateEntity(String itemType, String mode, String entityAtttributesMap) {
        BasicEntity.BasicEntityTypeEnum entityType = BasicEntity.BasicEntityTypeEnum.getEnum(itemType);
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(entityAtttributesMap));
        BasicEntity targetEntity;
        switch (entityType) {
            case ADDRESS:targetEntity = new Address(parameterMap);break;
            case CONTACT:targetEntity = new Contact(parameterMap);break;
            case ASSET: targetEntity = new Asset(parameterMap); break;
            case PROMOTION: targetEntity = new Promotion(parameterMap); break;
            case SND: targetEntity = new SND(parameterMap); break;
            case MULTIYEAR: targetEntity = new MultiYear(parameterMap); break;
            case PREPAY: targetEntity = new PrePay(parameterMap); break;
            default: throw new RuntimeException("Unsupported object type tried to be created." + entityType);
        }
        List<HashMap> existingItems = EntityRESTHelper.getEntitiesByText(entityType, targetEntity.getSearchField());
        if (existingItems.isEmpty() || (!existingItems.isEmpty() && !mode.contains("ignoring"))) {
            ValidatableResponse response = EntityRESTHelper.createEntity(targetEntity, entityType== BasicEntity.BasicEntityTypeEnum.COMPANY);
            if ((response.extract().statusCode() == 200) || (response.extract().statusCode() == 201)) {
                currentResponse.set(response);
                addCurrentEntity(targetEntity.withId(response.extract().as(HashMap.class).get("id").toString()));
            } else {
                throw new AssertionError("Error occurred on attempt to create entity " + targetEntity.entityType + " with attributes " + targetEntity.asJSONString());
            }
        } else {
            HashMap existingItemAttributes = existingItems.get(0);
            addCurrentEntity(targetEntity.withId(existingItemAttributes.get("id").toString()));
        }
    }


    @When("^(address|contact|company|opportunity|ww_quote) with text '(.*)' absent on system$")
    public GenericSteps clearEntities(String itemType, String itemText) {
        BasicEntity.BasicEntityTypeEnum entityType = BasicEntity.BasicEntityTypeEnum.getEnum(itemType);
        List<HashMap> existingItems = EntityRESTHelper.getEntities(entityType);
        for (HashMap existingItem:existingItems.stream().filter(it->it.toString().contains(itemText)).collect(Collectors.toList()) ){
            EntityRESTHelper.deleteEntity(new BasicEntity().withId(existingItem.get("id").toString()).withType(entityType));
        }
        return this;
    }
}
