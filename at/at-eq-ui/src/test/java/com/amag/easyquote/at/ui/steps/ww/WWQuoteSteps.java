package com.amag.easyquote.at.ui.steps.ww;

import com.amag.easyquote.at.api.entities.*;
import com.amag.easyquote.at.api.entities.discounts.Discount;
import com.amag.easyquote.at.ui.modules.DeadQuoteDialog;
import com.amag.easyquote.at.ui.modules.asset.CreateAssetGroupDialog;
import com.amag.easyquote.at.ui.modules.asset.MoveAssetGroupItemsDialog;
import com.amag.easyquote.at.ui.modules.asset.UpdateAssetGroupDialog;
import com.amag.easyquote.at.ui.modules.contact.UpdateContactDialog;
import com.amag.easyquote.at.ui.modules.customer.UpdateCustomerDialog;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.CreateSalesOrderPage;
import com.amag.easyquote.at.ui.pages.OpportunityLogPage;
import com.amag.easyquote.at.ui.pages.QuoteLogPage;
import com.amag.easyquote.at.ui.pages.rescue.quotes.CreateRescueQuoteSetupStepPage;
import com.amag.easyquote.at.ui.pages.worldwide.DeadSubmittedQuotesPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.*;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.contract.CreateWWContractQuoteMappingReviewStepPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.contract.CreateWWContractQuoteMappingStepPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.contract.CreateWWContractQuoteQuoteSetupStepPage;
import com.amag.easyquote.at.ui.pages.worldwide.DraftedQuotesPage;
import com.amag.easyquote.at.ui.pages.worldwide.SubmittedQuotesPage;
import com.amag.easyquote.at.ui.steps.BaseSteps;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.openqa.selenium.Keys;

import java.io.File;
import java.util.HashMap;

import static com.codeborne.selenide.Selenide.$$;

public class WWQuoteSteps extends BaseSteps {

    @When("^UI: User opens the Create Quote page$")
    public void openTheCreateQuotePage() {
        Opportunity opportunity = getCurrentOpportunity();
        BasicPage.getPage().getDataTable().clickRowMenu(opportunity.opportunityName,LocalizationHelper.getLocValue("OPP.BTN_CREATE_QUOTE"));
        BasicPage.waitForSpinnerDisappears();
        String[] urlParts = WebDriverRunner.url().replace("/list", "").split("/");
        addCurrentEntity(new WWQuote().withId(urlParts[urlParts.length - 2]));
    }

    @When("^UI: User opens '([^\']*)' (quote|rescue quote) page$")
    @When("^UI: User opens (Contract Opportunity|Opportunity|Quote Setup|Assets Creation|Assets Review|Margin & Tax|Discount|Preview|Complete|Assets Upload) (rescue quote|quote) page$")
    public void openTheQuoteStepPage(String pageName,String quoteType) {
        Opportunity opportunity = getCurrentOpportunity();
        String quoteId= getCurrentEntity(quoteType.contains("rescue")?BasicEntity.BasicEntityTypeEnum.QUOTE:BasicEntity.BasicEntityTypeEnum.WW_QUOTE).id;
        switch (pageName) {
            case "Opportunity":
                CreateWWQuoteOpportunityStepPage.open(opportunity.id,quoteId);
                break;
            case "Contract Opportunity":
                CreateWWQuoteOpportunityStepPage.open(opportunity.id,quoteId, true);
                break;
            case "Quote Setup":
                if (quoteType.contains("rescue")) CreateRescueQuoteSetupStepPage.open(opportunity.id, quoteId);
                else CreateWWQuoteQuoteSetupStepPage.open(opportunity.id, quoteId);
                break;
            case "Assets Creation":
                CreateWWQuoteCreateAssetStepPage.open(opportunity.id, quoteId);
                break;
            case "Assets Review":
                CreateWWQuoteAssetReviewStepPage.open(opportunity.id, quoteId);
                break;
            case "Margin & Tax":
                CreateWWQuoteMarginTaxStepPage.open(opportunity.id, quoteId);
                break;
            case "Discount":
                CreateWWQuoteDiscountStepPage.open(opportunity.id, quoteId);
                break;
            case "Preview":
                CreateWWQuotePreviewStepPage.open(opportunity.id, quoteId);
                break;
            case "Assets Upload":
                CreateWWQuoteUploadAssetsStepPage.open(opportunity.id, quoteId);
                break;
            case "Complete":
                CreateWWQuoteSubmitStepPage.open(opportunity.id, quoteId);
                break;
        }
    }

    @When("^UI: User waits until (Create Order|Quote Setup|Assets Creation|Assets Review|Margin & Tax|Discount|Preview|Complete|Submitted Quotes|Drafted Quotes|Quote History|Opportunity History|Contract Quote Setup|Mapping|Mapping Review) quote page is loaded$")
    public void waitQuoteStepPageLoaded(String pageName) {
        switch (pageName) {
            case "Quote Setup":
                CreateWWQuoteQuoteSetupStepPage.waitForLoaded();
                break;
            case "Contract Quote Setup":
                CreateWWContractQuoteQuoteSetupStepPage.waitForLoaded();
                break;
            case "Assets Creation":
                CreateWWQuoteCreateAssetStepPage.waitForLoaded();
                break;
            case "Assets Review":
                CreateWWQuoteAssetReviewStepPage.waitForLoaded();
                break;
            case "Margin & Tax":
                CreateWWQuoteMarginTaxStepPage.waitForLoaded();
                break;
            case "Discount":
                CreateWWQuoteDiscountStepPage.waitForLoaded();
                break;
            case "Preview":
                CreateWWQuotePreviewStepPage.waitForLoaded();
                break;
            case "Complete":
                CreateWWQuoteSubmitStepPage.waitForLoaded();
                break;
            case "Submitted Quotes":
                SubmittedQuotesPage.waitForLoaded();
                break;
            case "Drafted Quotes":
                DraftedQuotesPage.waitForLoaded();
                break;
            case "Quote History":
                QuoteLogPage.waitForLoaded();
                break;
            case "Opportunity History":
                OpportunityLogPage.waitForLoaded();
                break;
            case "Mapping":
                CreateWWContractQuoteMappingStepPage.waitForLoaded();
                break;
            case "Mapping Review":
                CreateWWContractQuoteMappingReviewStepPage.waitForLoaded();
                break;
            case "Create Order":
                CreateSalesOrderPage.waitForLoaded();
                break;

        }
        BasicPage.waitForSpinnerDisappears();
        Selenide.sleep(1000);
    }
    //Customer steps

    @When("^UI: User changes customer to '(.*)'$")
    public void editCustomer(String newCustomer) {
        BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).changeCustomer(new Customer(processParameter(newCustomer)));
    }

    @When("^UI: User tries to update customer attributes$")
    public UpdateCustomerDialog tryUpdateCustomer(String customerAttributes) {
        HashMap<String, ?> parameterMap=new HashMap<>();
        if ((customerAttributes!=null)&&(!customerAttributes.isEmpty()))
        {
            parameterMap = JSONHelper.parseJsonStringToMap(processParameter(customerAttributes));
        }
        return BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).tryToUpdateCustomer(new Customer(parameterMap));
    }

    @When("^UI: User updates and selects customer attributes$")
    public void updateAndSelectCustomer(String customerAttributes) {
        tryUpdateCustomer(customerAttributes).doUpdateAndSelect();
    }
    @When("^UI: User updates and selects customer$")
    public void updateAndSelectCustomer() {
        tryUpdateCustomer(null).doUpdateAndSelect();
    }
    @When("^UI: User updates customer attributes$")
    public void updateCustomer(String customerAttributes) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(customerAttributes));
        Customer updatedCustomer = new Customer(parameterMap);
        BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).updateCustomer(updatedCustomer);
        Selenide.sleep(1000);
        addCurrentEntity(updatedCustomer);
    }

    @When("^UI: The customer email is updated on Customers dialog$")
    public void verifyCustomerEmailUpdatedoOnDialog() {
        MatcherAssert.assertThat(
                BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).searchCustomer(getCurrentCustomer().emailAddress), Matchers.not(Matchers.empty()));
    }

    @When("^UI: The customer email is updated$")
    public void verifyCustomerEmailUpdated() {
        MatcherAssert.assertThat(
                BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).getPrimaryAccount().getText(), Matchers.containsString(getCurrentCustomer().emailAddress));
    }
    //Primary Account Contact steps

    @When("^UI: User changes Primary Account Contact to '(.*)'$")
    public void editPrimaryAccountContact(String newPrimaryAccountContact) {
        BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).changePrimaryAccountContact(new Contact().withEmail(newPrimaryAccountContact));
        BasicPage.waitForSpinnerDisappears();
    }
    @When("^UI: User cannot change Primary Account Contact to '(.*)'$")
    public void cannotEditPrimaryAccountContact(String newPrimaryAccountContact) {
        BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).changePrimaryAccountContact(new Contact().withEmail(newPrimaryAccountContact));
    }
    @When("^UI: User tries to update primary account contact with attributes$")
    public UpdateContactDialog tryUpdatePrimaryContact(String contactAttributes) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(contactAttributes));
        return BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).tryToUpdatePrimaryContact(new Contact(parameterMap));
    }

    @When("^UI: User updates primary account contact with attributes$")
    public void updatePrimaryContact(String contactAttributes) {
        contactAttributes=processParameter(contactAttributes);
        tryUpdatePrimaryContact(contactAttributes).doUpdateAndSelect().close();
        Selenide.sleep(1000);
        addCurrentEntity(new Contact(JSONHelper.parseJsonStringToMap(contactAttributes)));
    }

    @When("^UI: User updates and selects primary account contact with attributes$")
    public void updateAndSelectPrimaryContact(String contactAttributes) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(contactAttributes));
        Contact updatedContact = new Contact(parameterMap);
        BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).updatePrimaryContact(updatedContact);
        addCurrentEntity(updatedContact);
    }

    @When("^UI: The contact email is updated on Contacts dialog$")
    public void verifyContactEmailUpdated() {
        MatcherAssert.assertThat(
                BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).searchContacts(getCurrentContact().email), Matchers.not(Matchers.empty()));
    }

    @When("^UI: The contact email is updated")
    public void verifyContactEmailUpdated2() {
        MatcherAssert.assertThat(
                BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).getPrimaryAccountContact().getText(), Matchers.containsString(getCurrentContact().email));
    }

    //End Customer steps

    @When("^UI: User changes End customer to '(.*)'$")
    public void editEndCustomer(String newCustomer) {
        newCustomer=processParameter(newCustomer);
        CreateWWQuoteOpportunityStepPage createQuotePage=BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class);
         if (!createQuotePage.getEndCustomer().text().startsWith(newCustomer)){
             createQuotePage.changeEndCustomer(new Customer(processParameter(newCustomer)));
         }
    }

    @When("^UI: User tries to update End customer attributes$")
    public UpdateCustomerDialog tryUpdateEndCustomer(String customerAttributes) {
        HashMap<String, ?> parameterMap=new HashMap<>();
        if ((customerAttributes!=null)&&(!customerAttributes.isEmpty()))
        {
            parameterMap = JSONHelper.parseJsonStringToMap(processParameter(customerAttributes));
        }
        return BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).tryToUpdateEndCustomer(new Customer(parameterMap));
    }

    @When("^UI: User updates and selects End customer attributes$")
    public void updateAndSelectEndCustomer(String customerAttributes) {
        tryUpdateEndCustomer(customerAttributes).doUpdateAndSelect();
    }
    @When("^UI: User updates and selects End customer$")
    public void updateAndSelectEndCustomer() {
        tryUpdateEndCustomer(null).doUpdateAndSelect();
    }

    @When("^UI: User updates End customer attributes$")
    public void updateEndCustomer(String customerAttributes) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(customerAttributes));
        Customer updatedCustomer = new Customer(parameterMap);
        BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).updateEndCustomer(updatedCustomer);
        addCurrentEntity(updatedCustomer);
    }


    //General Info Panel steps

    @When("^UI: User updates quote opportunity with attributes$")
    public CreateWWQuoteOpportunityStepPage updateOpprtunity(String opportunityAttributes) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(opportunityAttributes));
        return BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).updateOpportunity(new Opportunity(parameterMap));
    }

    @When("^UI: User tries to update quote opportunity with attributes$")
    public void tryUpdateOpprtunity(String opportunityAttributes) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(opportunityAttributes));
        BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).fillOpportunityDetails(new Opportunity(parameterMap));
    }

    @Then("^UI: User verifies the quote opportunity attributes$")
    public void verifyquoteOportunity(String opportunityAttributes) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(opportunityAttributes));
        BasicPage.getPage(CreateWWQuoteOpportunityStepPage.class).verifyOpportunityDetails(new Opportunity(parameterMap));
    }
    //Quote Setup steps

    @When("^UI: User changes quotes attributes$")
    public void changeQuoteAttribute(String quoteAttributes) {
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(quoteAttributes));
        BasicPage.getPage(CreateWWQuoteQuoteSetupStepPage.class).fillQuotesAttributes(parameterMap);
        waitForTimeout(1);
    }

    @When("^UI: User verifies quotes attributes$")
    public void verifyQuoteAttribute(String quoteAttributes) {
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(quoteAttributes));
        BasicPage.getPage(CreateWWQuoteQuoteSetupStepPage.class).verifyQuotesAttributes(parameterMap);
        waitForTimeout(1);
    }

    @When("^UI: User changes company to '(.*)'$")
    public void editCompany(String newCustomer) {
        BasicPage.getPage(CreateWWQuoteQuoteSetupStepPage.class).changeCompany(newCustomer);
        waitForTimeout(1);
    }

    @When("^UI: User changes quote template to '(.*)'$")
    public void editQuoteTemplate(String quoteTemplate) {
        BasicPage.getPage(CreateWWQuoteQuoteSetupStepPage.class).changeQuoteTemplate(quoteTemplate);
        waitForTimeout(1);
    }

    @When("^UI: User verifies that company is '(.*)'$")
    public void verifyCompanyName(String targetCompany) {
        BasicPage.getPage(CreateWWQuoteQuoteSetupStepPage.class).getCompanyElement().shouldHave(Condition.text(targetCompany));
    }

    @When("^UI: User verifies that quote template is '(.*)'$")
    public void verifyQuoteTemplateName(String templateName) {
        BasicPage.getPage(CreateWWQuoteQuoteSetupStepPage.class).getQuoteTemplateElement().shouldHave(Condition.exactText(templateName));
    }

    @When("^UI: User saves stage '(.*)'$")
    public void saveStage(String stageName) {
        BasicPage.getPage(CreateWWQuoteCommonPage.class).doSaveStage(stageName);
    }

    //Asset Create steps
    @When("^UI: User creates asset with attributes$")
    public CreateWWQuoteCreateAssetStepPage addAsset(String assetAttributes) {
        HashMap<String, ?> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(assetAttributes));
        return BasicPage.getPage(CreateWWQuoteCreateAssetStepPage.class).addAsset(new Asset(parameterMap));
    }

    @When("^UI: User creates asset from clipboard$")
    @Given("^UI: User creates asset from clipboard '(.*)'$")
    public void addAssetFromClipboard(String assetAttributes) {
        Selenide.clipboard().setText(processParameter(assetAttributes));
        Selenide.$(".paste-area").click();
        Selenide.$(".paste-area").sendKeys(Keys.CONTROL + "v");
    }

    @When("^UI: User fills assets fields$")
    @Given("^UI: User fills assets fields '(.*)'")
    public void fillAssets(String assetAttributes) {
        BasicPage page = BasicPage.getPage(BasicPage.class);
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(assetAttributes));
        Selenide.sleep(1000);
        for (HashMap.Entry<String, String> entry : parameterMap.entrySet()) {
            BasicPage.getPage(BasicPage.class).getDataTable().tableElement.findAll("[formcontrolname='" + entry.getKey() + "']")
                    .stream().forEach(it -> page.fillElement(it, entry.getValue()));
        }
    }

    @When("^UI: User clear assets$")
    public CreateWWQuoteCreateAssetStepPage clearAssets() {
        return BasicPage.getPage(CreateWWQuoteCreateAssetStepPage.class).clearAssets();
    }

    @When("^UI: User clicks Add Asset button$")
    public CreateWWQuoteCreateAssetStepPage clickAddAssetButton() {
        CreateWWQuoteCreateAssetStepPage page = BasicPage.getPage(CreateWWQuoteCreateAssetStepPage.class);
        page.getDataTable().tableElement.find(".fa-plus").click();
        Selenide.sleep(1000);
        return page;
    }

    @When("^UI: User verifies asset attributes$")
    public void verifyAssetAttribute(String assetAttributes) {
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(assetAttributes));
        BasicPage.getPage(CreateWWQuoteCreateAssetStepPage.class).verifyAsset(new Asset(parameterMap));
        waitForTimeout(1);
    }

    @When("^UI: User checks warranty for the assets$")
    public void uploadAssetsFromFile() {
        BasicPage.clickButton(LocalizationHelper.getLocValue("ASSET.WARRANTY"));
        $$("div.dropup a.dropdown-item").findBy(Condition.exactText(LocalizationHelper.getLocValue("WW.BUTTON.CHECK_ALL"))).click();
        BasicPage.waitForSpinnerDisappears();
    }

    //Asset Upload steps
    @When("^UI: User uploads assets from file '(.*)' with mapping$")
    public void uploadAssetsFromFile(String assetsFile, String mappingString) {
        HashMap parameterMap = JSONHelper.parseJsonStringToMap(processParameter(mappingString));
        BasicPage.getPage(CreateWWQuoteUploadAssetsStepPage.class).uploadAssets(
                FileHelper.getResourceFile("testdata/" + assetsFile), parameterMap);


    }
    //Asset Review steps

    @When("^UI: User (accepts|rejects) selected assets$")
    public void acceptSelectedAssets(String acceptReject) {
        BasicPage.getPage(CreateWWQuotePreviewStepPage.class).clickButton(acceptReject.contains("accepts")?
                "[loc.WW.BUTTON.ACCEPT_SELECTED]":"[loc.WW.BUTTON.REJECT_SELECTED]");
        waitForTimeout(1);
    }

    @When("^UI: User (accepts|rejects) (assets|assets group) '([^']*)'$")
    public void acceptTargetAssets(String acceptReject, String assetOrGroup, String targetAssets) {
        BasicPage.getPage(CreateWWQuotePreviewStepPage.class).selectAssets(targetAssets.split(","));
       if (acceptReject.equalsIgnoreCase("accepts"))
        {
        BasicPage.getPage(CreateWWQuotePreviewStepPage.class).clickButton(LocalizationHelper.getLocValue("WW.BUTTON.ACCEPT_SELECTED"));
        }
       else{
            BasicPage.getPage(CreateWWQuotePreviewStepPage.class).clickButton(LocalizationHelper.getLocValue("WW.BUTTON.REJECT_SELECTED"));
        }
    }

    @When("^UI: User unselect all items from reviewed assets table$")
    public void unselectTableItems() {
        BasicPage.getPage(CreateWWQuotePreviewStepPage.class).unselectAllAssets();
    }

    @When("^UI: User creates asset group '(.*)' for query '(.*)'$")
    public void createAssetGroup(String groupName, String searchQuery) {
        CreateWWQuotePreviewStepPage page = BasicPage.getPage(CreateWWQuotePreviewStepPage.class);
        page.clickTab(LocalizationHelper.getLocValue("QUOTE.REVIEW.GROUPS"));
        CreateWWQuotePreviewStepPage.clickButton(LocalizationHelper.getLocValue("WW.PACK.REVIEW.GROUP.CREATE_GROUP"));
        new CreateAssetGroupDialog().addGroup(groupName, searchQuery);
        BasicPage.waitForSpinnerDisappears();
        Selenide.sleep(500);
    }

    @When("^UI: User edits asset group '(.*)' to name '(.*)' search query '(.*)' selected items '(.*)'$")
    public void editAssetGroup(String groupName, String newGroupName, String newSearchQuery, String newSelectedItems) {
        CreateWWQuotePreviewStepPage page = BasicPage.getPage(CreateWWQuotePreviewStepPage.class);
        page.clickTab(LocalizationHelper.getLocValue("WW.PACK.REVIEW.TAB_GROUP"));
        page.getDataTable().clickRowButton(groupName, LocalizationHelper.getLocValue("COMMON.UPDATE"));
        new UpdateAssetGroupDialog().updateGroup(newGroupName, newSearchQuery, newSelectedItems.split(","));
        BasicPage.waitForSpinnerDisappears();
    }

    @When("^UI: User deletes asset group '(.*)'$")
    public void deleteAssetGroup(String groupName) {
        CreateWWQuotePreviewStepPage page = BasicPage.getPage(CreateWWQuotePreviewStepPage.class);
        page.getDataTable().clickRowButton(groupName, LocalizationHelper.getLocValue("COMMON.DELETE"));
        BasicPage.clickButton(LocalizationHelper.getLocValue("COMMON.YES"));
    }

    @When("^UI: User moves asset from group '(.*)' to group '(.*)'$")
    public void moveAssetGroup(String sourceGroup, String targetGroup) {
        CreateWWQuotePreviewStepPage page = BasicPage.getPage(CreateWWQuotePreviewStepPage.class);
        page.getDataTable().clickRowButton(sourceGroup, LocalizationHelper.getLocValue("WW.BUTTON.MOVE_ASSETS"));
        new MoveAssetGroupItemsDialog().moveToGroup(targetGroup);
    }

    //Margin & Task steps
    @When("^UI: User applies margin '([^']*)'$")
    public void applyMargin(String marginValue) {
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).setMargin(marginValue);
    }

    @When("^UI: User applies tax '([^']*)'$")
    public void applyTax(String taxValue) {
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).setTax(taxValue);
    }

    @Then("^UI: User verifies the Final Margin updated according to margin '(.*)'$")
    public void verifyFinalMargin(String marginValue) {
        String[] percentage = BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.MARGIN_PERCENTAGE")).getText().split("\n");
        try {
            BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.FINAL_MARGIN"))
                    .should(Condition.matchText(".*" + (Float.valueOf(marginValue) + Float.valueOf(percentage[percentage.length - 1])) + ".*"));
        }catch (Throwable t){
            Selenide.sleep(1000);
            //TODO: get rid of hardcoded timeout. Sometime margin is applied with delay
            BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.FINAL_MARGIN"))
                    .should(Condition.matchText(".*" + (Float.valueOf(marginValue) + Float.valueOf(percentage[percentage.length - 1])) + ".*"));
        }
    }

    @Then("^UI: User verifies the Margin Percentage value is '(.*)'$")
    public void verifyMarginPercentage(String marginValue) {
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.MARGIN_PERCENTAGE")).shouldHave(Condition.matchText(".*" + marginValue));

    }

    @Then("^UI: User verifies the Tax on Quote Summary updated according to tax '(.*)'$")
    public void verifyTax(String taxValue) {
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class).getLabeledForm(LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.TAX"))
                .should(Condition.matchText(".*" + (taxValue) + ".*"));
    }

    //Discount steps
    @When("^UI: User applies (Pre-Pay|SN|Multi-Year|Promotion) Discount '(.*)'$")
    public void applyDiscount(String discountType, String discountOption) {
        CreateWWQuoteDiscountStepPage discountPage = BasicPage.getPage(CreateWWQuoteDiscountStepPage.class);
            discountPage.setDiscount(Discount.DiscountTypeEnum.getEnum(discountType), processParameter(discountOption));
    }

    @When("^UI: User applies (Pre-Pay|SN|Multi-Year|Promotion) Discount$")
    public void applyDiscount(String discountType) {
        CreateWWQuoteDiscountStepPage discountPage = BasicPage.getPage(CreateWWQuoteDiscountStepPage.class);
        discountPage.setDiscount(Discount.DiscountTypeEnum.getEnum(discountType), null);
    }

    @Then("^UI: Verify (Pre-Pay|SN|Multi-Year|Promotion) Discounts '(.*)' (are|are not) available for selection$")
    public void verifySystemDiscountOptions(String systemDiscountType, String availableDiscounts, String avail) {
        CreateWWQuoteDiscountStepPage discountPage = BasicPage.getPage(CreateWWQuoteDiscountStepPage.class);
        for (String discount : availableDiscounts.split("\n")) {
            discountPage.getDiscountOptions(Discount.DiscountTypeEnum.getEnum(systemDiscountType))
                    .filterBy(Condition.text(processParameter(discount)))
                    .shouldHave(avail.equalsIgnoreCase("are") ? CollectionCondition.sizeGreaterThan(0) : CollectionCondition.size(0));
        }
    }

    @Then("^UI: Verify (Pre-Pay|SN|Multi-Year|Promotion) Discount value '(.*)' is prefilled$")
    public void verifySystemDiscountPreselect(String systemDiscountType, String targetValue) {
        BasicPage.getPage(CreateWWQuoteDiscountStepPage.class)
                .getDiscountInput(Discount.DiscountTypeEnum.getEnum(systemDiscountType)).shouldHave(Condition.value(targetValue));
    }

    @Then("^UI: Verify total is recalculated based on discount '(.*)'")
    public void verifySummaryRecalculation(String discount) {
        CreateWWQuoteDiscountStepPage discountPage = BasicPage.getPage(CreateWWQuoteDiscountStepPage.class);
        Float originalMarginPercent = Float.parseFloat(discountPage.getLabeledForm(LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.MARGIN_PERCENTAGE")).getText().split("\n")[1]);
        discountPage.getLabeledForm(LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.FINAL_MARGIN")).shouldHave(Condition.matchText(".*" + (originalMarginPercent - Float.parseFloat(discount)) + ".*"));
    }

    @When("^UI: User applies Custom Discount '(.*)'$")
    public void applyCustomDiscount(String discountValue) {
        BasicPage.getPage(CreateWWQuoteDiscountStepPage.class).setDiscount(Discount.DiscountTypeEnum.CUSTOM, discountValue);
        CommonSteps.waitForTimeout(1);
    }

    //Preview steps
    @When("^UI: User opens preview tab '(.*)'$")
    public void openPreviewTab(String tab) {
        BasicPage.getPage(CreateWWQuotePreviewStepPage.class).openTab(processParameter(tab));
    }

    @Then("^UI: User verifies that '(.*)' preview tab is loaded$")
    public void verifyPreviewTabOpened(String tab) {
        String selector = "app-first-pack,app-first-ww,app-first-page";
        if (tab.toLowerCase().contains("last")) selector = "app-last-pack,app-last-ww,app-last-page";
        else if (tab.toLowerCase().contains("data")) selector = "app-data-pack,app-data-ww,app-data-pages";
        Selenide.$(selector).shouldBe(Condition.visible);
    }

    @Then("^UI: User remembers quote number$")
    public void rememberQuotationNumber() {
        BasicPage page = BasicPage.getPage();
        String quoteNumber = page.getBoldCol("Quotation Number:").getText();
        addCurrentEntity(((WWQuote)getCurrentEntity(BasicEntity.BasicEntityTypeEnum.WW_QUOTE)).withRFQ(quoteNumber));

    }

    //Complete steps
    @When("^UI: User submit quote with closing date '(.*)' and notes '(.*)'$")
    public void submitQuote(String closingDate, String additionalNotes) {
        BasicPage.getPage(CreateWWQuoteSubmitStepPage.class).fillPage(closingDate, additionalNotes).doSubmitQuote();
    }

    @When("^UI: User submit and download quote with closing date '(.*)' and notes '(.*)'$")
    public void submitAndDownloadQuote(String closingDate, String additionalNotes) {
        BasicPage.getPage(CreateWWQuoteSubmitStepPage.class).fillPage(closingDate, additionalNotes).doSubmitAndDownload();
        CommonSteps.addCurrentDownloads(
                new File(CommonSteps.waitForFileInDownloads(((WWQuote)getCurrentEntity(BasicEntity.BasicEntityTypeEnum.WW_QUOTE)).rfq + ".*", 10)));
    }

    @Then("^UI: User verifies that the submitted (rescue quote|quote) is present in the table$")
    public void verifySubmittedQuotePresense(String quoteType) {
        BasicPage.getPage().getDataTable()
                .getRowElementWithText(((Opportunity)(getCurrentEntity(
                        quoteType.contains("rescue")?BasicEntity.BasicEntityTypeEnum.QUOTE:BasicEntity.BasicEntityTypeEnum.WW_QUOTE))).rfq)
                .shouldBe(Condition.not(Condition.empty));
    }

    @Then("^UI: User verifies that the submitted quote downloaded$")
    public void verifySubmittedQuoteDownloaded() {
            CommonSteps.waitForFileInDownloads(((WWQuote) getCurrentEntity(BasicEntity.BasicEntityTypeEnum.WW_QUOTE)).rfq + ".pdf", 10);
    }

    @Then("^UI: User verifies that the submitted quote page opened")
    public void verifySubmittedQuotePageOpened() {
        String quoteID=getCurrentEntity(BasicEntity.BasicEntityTypeEnum.WW_QUOTE).id;
      CreateWWQuotePreviewStepPage page=BasicPage.getPage(CreateWWQuotePreviewStepPage.class);
      page.waitForPageLoaded();
      String url=Selenide.webdriver().driver().getCurrentFrameUrl();
      MatcherAssert.assertThat(url,Matchers.containsString(quoteID));
      page.getBoldCol("Quotation Number:").shouldHave(Condition.text(((WWQuote)getCurrentEntity(BasicEntity.BasicEntityTypeEnum.WW_QUOTE)).rfq));
    }

    @Then("^UI: User verifies that the submitted quote (quote|opportunity) history page opened")
    public void verifyHistoryPageOpened(String objType) {
        String id =  getCurrentEntity(objType.equalsIgnoreCase("quote")?BasicEntity.BasicEntityTypeEnum.WW_QUOTE: BasicEntity.BasicEntityTypeEnum.OPPORTUNITY).id;
        String url=Selenide.webdriver().driver().getCurrentFrameUrl();
        MatcherAssert.assertThat(url, Matchers.containsString(id));
    }

    @Then("^UI: User clicks '(.*)' button for the submitted (rescue quote|quote) in the table$")
    public void clickButton(String buttonText, String quoteType) {
        buttonText=processParameter(buttonText);
     String quoteId=((Opportunity)getCurrentEntity(quoteType.contains("rescue")?BasicEntity.BasicEntityTypeEnum.QUOTE:BasicEntity.BasicEntityTypeEnum.WW_QUOTE)).rfq;
     BasicPage.getDataTable().clickRowMenu(quoteId, buttonText);
     Selenide.sleep(1000);
    }

    @When("^UI: User opens the Drafted Worldwide Quotes page$")
    public void openTheDraftedQuotesWorldwideQuoteImporterPage() {
        DraftedQuotesPage.open();
    }
    @When("^UI: User opens the Dead Submitted  Quotes page$")
    public void openDeadSubmittedQuotesWorldwideQuotesPage() {
        DeadSubmittedQuotesPage.open();
    }
    @Then("^UI: User confirms dead quote  with '(.*)' reason$")
    public void confirmDeadQuote(String reason) {
        new DeadQuoteDialog().doConfirm(processParameter(reason));
    }
}
