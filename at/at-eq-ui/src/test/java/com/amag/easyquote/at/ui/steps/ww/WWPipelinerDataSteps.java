package com.amag.easyquote.at.ui.steps.ww;

import com.amag.easyquote.at.api.entities.Opportunity;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.UploadDataPage;
import com.amag.easyquote.at.ui.steps.BaseSteps;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.ExcelHelper;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.amag.easyquote.at.utils.rest.OpportunityRESTHelper;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.en.When;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class WWPipelinerDataSteps extends BaseSteps {

    @When("^UI: User uploads an opportunity '(.*)' from file '(.*)' and account from file '(.*)'$")
    public void uploadOpportunity(String opportunityName, String opportunitiesFile,String accountFile) {
        CommonSteps.open_page("Pipeliner Data");
        BasicPage.getPage().clickButton(LocalizationHelper.getLocValue("OPP.UPLOAD_BULK_BUTTON"));
        uploadAllPipelinerData(accountFile,null,opportunitiesFile);
        acceptUploadedPipelinerData();
        CommonSteps.waitForNotification("success",LocalizationHelper.getLocValue("WW_EXTRA.OPPORTUNITIES_IMPORTED"));
        CommonSteps.verifyItemExistsInTable("opportunity", "appeared on", opportunityName);
        addCurrentEntity(
               getCurrentOpportunity()
                       .withId(BasicPage.getPage().getDataTable().getRowElementWithText(opportunityName).find("input").getAttribute("id")));
    }

    @When("^UI: User uploads an opportunity '(.*)' only from file '(.*)'$")
    public void uploadOpportunityOnly(String opportunityName, String opportunitiesFile) {
        CommonSteps.open_page("Pipeliner Data");
        BasicPage.getPage().clickButton(LocalizationHelper.getLocValue("OPP.UPLOAD_BULK_BUTTON"));
        opportunityName=processParameter(opportunityName);
        uploadAllPipelinerData(null,null,processParameter(opportunitiesFile));
        acceptUploadedPipelinerData();
        CommonSteps.waitForNotification("success", LocalizationHelper.getLocValue("WW_EXTRA.OPPORTUNITIES_IMPORTED"));
        CommonSteps.verifyItemExistsInTable("opportunity", "appeared on",opportunityName);
        String oppId=BasicPage.getPage().getDataTable().getRowCellMapWithText(opportunityName).get(LocalizationHelper.getLocValue("OPP.TH_CUSTOMER")).find("label").getAttribute("for");
        addCurrentEntity(getCurrentOpportunity().withId(oppId));
    }

    @When("^UI: User sets the opportunity stage to '(.*)'$")
    public void setOpportunityStage(String stageName) {
        OpportunityRESTHelper.userChangesOpportunityStage(getCurrentOpportunity(),stageName);
    }

    @When("^UI: User uploads '(.*)' for Accounts, '(.*)' for Contacts and '(.*)' for Opportunities$")
    public void uploadAllPipelinerData(String accountsFile, String contactsFile, String opportunitiesFile) {
        UploadDataPage.getPage().uploadData(
                (accountsFile==null)?null:FileHelper.getResourceFile("testdata/"+accountsFile),
                (contactsFile==null)?null:FileHelper.getResourceFile("testdata/"+contactsFile),
                FileHelper.getResourceFile("testdata/"+processParameter(opportunitiesFile)));
    }

    @When("^UI: User accepts uploaded pipeliner data$")
    public void acceptUploadedPipelinerData() {
        TableModule table=BasicPage.getPage().getDataTable();
        String opportunityName=((Map<String, SelenideElement>)table.rowsMap.values().toArray()[0]).get(LocalizationHelper.getLocValue("WW.TABLE.OPPORTUNITY_NAME")).getText();
        addCurrentEntity(new Opportunity((HashMap<String, String>) BasicPage.getPage().getDataTable().getRowCellStringMapWithText(opportunityName)));
        BasicPage.getPage().clickButton(LocalizationHelper.getLocValue("WW.BUTTON.ACCEPT_SELECTED"));
    }

    @When("^UI: User uploads '([^']*)' for (Accounts|Contacts|Opportunities)( with preformatting|)$")
    public void uploadPipelinerData(String targetFile,String  fileType, String doFormat) {
        File testFile=FileHelper.getResourceFile("testdata/" + targetFile);
        if (doFormat.equalsIgnoreCase(" with preformatting")){
            targetFile=targetFile.replace(".xlsx", "")+"_updated.xlsx";
            testFile= ExcelHelper.replaceStringInFile(  testFile,
                                                        new File(targetFile),
                                                        "[UNIQUE_STRING]",
                                                        ""+System.currentTimeMillis());
        }
        if (fileType.equalsIgnoreCase("Accounts")) {
            UploadDataPage.getPage().uploadAccountsFile(testFile);
        }else if (fileType.equalsIgnoreCase("Contacts")){
            UploadDataPage.getPage().uploadContactsFile(testFile);
        } else if (fileType.equalsIgnoreCase("Opportunities")){
            UploadDataPage.getPage().uploadOpportunitiesFile(testFile);
        }
    }
}
