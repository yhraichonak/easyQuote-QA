package com.amag.easyquote.at.ui.steps.ww;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteMarginTaxStepPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteQuoteSetupStepPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.contract.CreateWWContractQuoteCommonPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.contract.CreateWWContractQuoteMappingReviewStepPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.contract.CreateWWContractQuoteMappingStepPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.contract.CreateWWContractQuoteQuoteSetupStepPage;
import com.amag.easyquote.at.ui.steps.BaseSteps;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.HashMap;
import java.util.Map;

public class WWContractQuoteSteps extends BaseSteps {


    @Then("^UI: User verifies that error description '(.*)' is displayed for supplier '(.*)'$")
    public void verifySupplierPanelDescription(String descriptionText, String supplierText) {
        SelenideElement descriptionElement=BasicPage.getPage(CreateWWContractQuoteCommonPage.class).getSupplierDetailsPanelDescription(supplierText);
        descriptionElement.shouldHave(Condition.text(processParameter(descriptionText)));
        descriptionElement.find(".text-danger").shouldBe(Condition.visible);
    }

    //Quote Setup steps

    @When("^UI: User changes contract quotes attributes$")
    public void changeContractQuoteAttribute(String quoteAttributes) {
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(quoteAttributes));
        BasicPage.getPage(CreateWWQuoteQuoteSetupStepPage.class).fillQuotesAttributes(parameterMap);
        waitForTimeout(1);
    }

    @When("^UI: User changes contract quotes supplier '(.*)' attributes$")
    public void changeContractQuoteAttribute(String supplierName, String supplierAttributes) {
        HashMap<String, String> supplierParametersMap = JSONHelper.parseJsonStringToMap(processParameter(supplierAttributes));
        BasicPage.getPage(CreateWWContractQuoteQuoteSetupStepPage.class).fillSupplierDetails(supplierName, supplierParametersMap);
        waitForTimeout(1);
    }

    @When("^UI: User selects contract quotes supplier '(.*)' addresses '(.*)'$")
    public void selectSupplierAddresses(String supplierName, String addresses) {
        String [] addrs = processParameter(addresses).split(",");
        BasicPage.getPage(CreateWWContractQuoteQuoteSetupStepPage.class).selectSupplierAddresses(supplierName, addrs);
        Selenide.sleep(500);
    }

    @When("^UI: User selects contract quotes supplier '(.*)' contacts '(.*)'$")
    public void selectSupplierContacts(String supplierName, String contacts) {
        String [] cntcts = processParameter(contacts).split(",");
        BasicPage.getPage(CreateWWContractQuoteQuoteSetupStepPage.class).selectSupplierContacts(supplierName, cntcts);
        Selenide.sleep(500);
    }

    @When("^UI: User verifies contract quotes attributes$")
    public void verifyContractQuoteAttribute(String quoteAttributes) {
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(quoteAttributes));
        BasicPage.getPage(CreateWWQuoteQuoteSetupStepPage.class).verifyQuotesAttributes(parameterMap);
    }

    @When("^UI: User verifies contract quotes supplier '(.*)' attributes$")
    public void verifyContractQuoteAttribute(String supplierName, String quoteAttributes) {
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(quoteAttributes));
        BasicPage.getPage(CreateWWContractQuoteQuoteSetupStepPage.class).verifySupplierDetails(supplierName, parameterMap);
        waitForTimeout(1);
    }

    //Mapping steps

    @When("^UI: User fills contract quotes mapping for supplier '(.*)' attributes$")
    public void fillContractQuoteMappingForSupplier(String supplierName, String quoteAttributes) {
        HashMap<String, HashMap<String,String>> parameterMap = JSONHelper.parseJsonStringToMapOfMaps(processParameter(quoteAttributes));
        CreateWWContractQuoteMappingStepPage mappingPage=BasicPage.getPage(CreateWWContractQuoteMappingStepPage.class);
        mappingPage.fillMapping(   mappingPage.expandSupplierDetails(supplierName),parameterMap);
        waitForTimeout(1);
    }

    @When("^UI: User fills contract quotes mapping attributes$")
    public void fillContractQuoteMapping(String quoteAttributes) {
        HashMap<String, HashMap<String,String>> parameterMap = JSONHelper.parseJsonStringToMapOfMaps(processParameter(quoteAttributes));
        BasicPage.getPage(CreateWWContractQuoteMappingStepPage.class).fillMapping(null, parameterMap);
        waitForTimeout(1);
    }

    @Then("^UI: User verifies contract quotes mapping attributes$")
    public void verifyContractQuoteMapping(String quoteAttributes) {
        HashMap<String, HashMap<String,String>> parameterMap = JSONHelper.parseJsonStringToMapOfMaps(processParameter(quoteAttributes));
        BasicPage.getPage(CreateWWContractQuoteMappingStepPage.class).verifyMapping(null, parameterMap);

    }


    @Then("^UI: User verifies supplier '(.*)' contract quotes mapping attributes$")
    public void verifyContractQuoteMappingForSupplier(String supplier, String quoteAttributes) {
        HashMap<String, HashMap<String,String>> parameterMap = JSONHelper.parseJsonStringToMapOfMaps(processParameter(quoteAttributes));
        CreateWWContractQuoteMappingStepPage mappingPage= BasicPage.getPage(CreateWWContractQuoteMappingStepPage.class);
        mappingPage.verifyMapping(mappingPage.expandSupplierDetails(supplier), parameterMap);

    }
    @Then("^UI: verify that field '(.*)' validation message appears '(.*)'$")
    public void verifyFieldValidation(String fieldName, String validationMessage) {
        BasicPage.getPage(CreateWWContractQuoteMappingStepPage.class).getQuoteTemplateFieldElement(null, fieldName)
                .getElementValidationBadge().shouldHave(Condition.text(processParameter(validationMessage)));
    }

    //Mapping review steps

    @When("^UI: User (accepts|rejects) (assets|assets group) '(.*)' for supplier '(.*)'$")
    public void acceptTargetAssetsForDistributor(String acceptReject, String assetOrGroup, String targetAssets, String supplier) {
        CreateWWContractQuoteMappingReviewStepPage mappingReviewPage=BasicPage.getPage(CreateWWContractQuoteMappingReviewStepPage.class);
        SelenideElement supplierDetails=mappingReviewPage.expandSupplierDetails(supplier);
        mappingReviewPage.selectAssets(supplierDetails,targetAssets.split(","));
        if (acceptReject.equalsIgnoreCase("accepts")){
            mappingReviewPage.clickButton(supplierDetails, LocalizationHelper.getLocValue("QUOTE.REVIEW.ACCEPT_SELECTED"));
        }  else{
            mappingReviewPage.clickButton(supplierDetails,LocalizationHelper.getLocValue("QUOTE.REVIEW.REJECT_SELECTED"));
        }

    }


    @When("^UI: User generates serial numbers for all table items$")
    public void generateSerialNumbers() {
       for (SelenideElement cellElement: BasicPage.getPage(BasicPage.class).getDataTable().getTableColumnCells("Serial Number"))
           try {
               cellElement.find("button").click();
               Selenide.sleep(1000);
           }catch (Throwable ex){
           }
    }


    @When("^UI: User generates serial numbers for all table items for supplier '(.*)'$")
    public void generateSerialNumbersForSupplier(String supplier) {
        SelenideElement supplierDetails=BasicPage.getPage(CreateWWContractQuoteCommonPage.class).expandSupplierDetails(supplier);
        for (SelenideElement cellElement: BasicPage.getPage(BasicPage.class).getDataTable(supplierDetails).getTableColumnCells("Serial Number"))
            cellElement.find("button").scrollIntoView(false).click();
        Selenide.sleep(1000);
    }

    @When("^UI: User fills supplier '(.*)' data table cell for row with text '(.*)'$")
    public void fillSupplierTableRowCells(String supplier, String rowText, String columnValues ) {
        CreateWWContractQuoteCommonPage reviewPage=BasicPage.getPage(CreateWWContractQuoteCommonPage.class);
        SelenideElement supplierDetails=reviewPage.expandSupplierDetails(supplier);
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(columnValues));
        Map<String, SelenideElement > cells=BasicPage.getPage(BasicPage.class).getDataTable(supplierDetails).getRowCellMapWithText(rowText);
        for (HashMap.Entry<String, String> entry : parameterMap.entrySet()) {
            BasicPage.fillElementFromContainer(cells.get(entry.getKey()),entry.getValue());
        }

    }


    @Then("^UI: User verifies that (asset|asset group) '(.*)' exists on data table for supplier '(.*)' with attributes$")
    public void verifyItemExistsInTableWithAttributes(String itemType, String targetText, String supplier, String attributesMap) {
        CreateWWContractQuoteCommonPage reviewPage=BasicPage.getPage(CreateWWContractQuoteCommonPage.class);
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(attributesMap));
        SelenideElement supplierDataContainer= reviewPage.expandSupplierDetails(supplier);
        Map<String, SelenideElement> foundItem = reviewPage.getDataTable(supplierDataContainer).getRowCellMapWithText(targetText);
        for (String key : parameterMap.keySet()) {
            if (foundItem.get(key).getText().isEmpty()||parameterMap.get(key).toString().startsWith("Input:")){
                foundItem.get(key).find("input[type='text'],select").shouldHave(
                        Condition.value(parameterMap.get(key).toString().replace("Input:","")));
            }else{
                foundItem.get(key).shouldHave(Condition.text(parameterMap.get(key).toString()));
            }
        }
    }


    // Margin and tax steps

    @When("^UI: User applies margin '([^']*)' for distributor '([^']*)'$")
    public void applyMargin(String marginValue, String distributor) {
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).setDistributorMargin(distributor, marginValue);
    }

    @When("^UI: User applies tax '([^']*)' for distributor '([^']*)'$")
    public void applyTax(String taxValue, String distributor) {
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).setDistributorTax(distributor, taxValue);
    }

    @Then("^UI: User verifies the Final Margin for distributor '([^']*)' updated according to margin '(.*)'$")
    public void verifyFinalMargin(String distributor, String marginValue) {
        CreateWWContractQuoteCommonPage reviewPage=BasicPage.getPage(CreateWWContractQuoteCommonPage.class);
        SelenideElement supplierDataContainer= reviewPage.expandSupplierDetails(distributor);
        String[] percentage = BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(supplierDataContainer,LocalizationHelper.getLocValue("WW.CONTRACT.DISCOUNT.MARGIN_PERCENTAGE")).getText().split("\n");
        try {
            BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(supplierDataContainer,LocalizationHelper.getLocValue("WW.CONTRACT.DISCOUNT.FINAL_MARGIN"))
                    .should(Condition.matchText(".*" + (Float.valueOf(marginValue) + Float.valueOf(percentage[percentage.length - 1])) + ".*"));
        }catch (Throwable t){
            Selenide.sleep(1000);
            //TODO: get rid of hardcoded timeout. Sometime margin is applied with delay
            BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(supplierDataContainer,LocalizationHelper.getLocValue("WW.CONTRACT.DISCOUNT.FINAL_MARGIN"))
                    .should(Condition.matchText(".*" + (Float.valueOf(marginValue) + Float.valueOf(percentage[percentage.length - 1])) + ".*"));
        }
    }
    @Then("^UI: User verifies the aggregated Final Margin updated according to margin '(.*)'$")
    public void verifyFinalMargin(String marginValue) {
        String[] percentage = BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(LocalizationHelper.getLocValue("WW.CONTRACT.DISCOUNT.MARGIN_PERCENTAGE"),true).getText().split("\n");
        try {
            BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(LocalizationHelper.getLocValue("WW.CONTRACT.DISCOUNT.FINAL_MARGIN"),true)
                    .should(Condition.matchText(".*" + (Float.valueOf(marginValue) + Float.valueOf(percentage[percentage.length - 1])) + ".*"));
        }catch (Throwable t){
            Selenide.sleep(1000);
            //TODO: get rid of hardcoded timeout. Sometime margin is applied with delay
            BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(LocalizationHelper.getLocValue("WW.CONTRACT.DISCOUNT.FINAL_MARGIN"),true)
                    .should(Condition.matchText(".*" + (Float.valueOf(marginValue) + Float.valueOf(percentage[percentage.length - 1])) + ".*"));
        }
    }
}
