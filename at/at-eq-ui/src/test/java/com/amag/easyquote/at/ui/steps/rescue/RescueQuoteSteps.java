package com.amag.easyquote.at.ui.steps.rescue;

import com.amag.easyquote.at.api.entities.BasicEntity;
import com.amag.easyquote.at.api.entities.Opportunity;
import com.amag.easyquote.at.api.entities.Quote;
import com.amag.easyquote.at.api.entities.discounts.Discount;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.rescue.RescueQuoteDraftedQuotePage;
import com.amag.easyquote.at.ui.pages.rescue.RescueQuoteImporterPage;
import com.amag.easyquote.at.ui.pages.rescue.quotes.*;
import com.amag.easyquote.at.ui.steps.BaseSteps;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.JSONHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;

import java.util.HashMap;

public class RescueQuoteSteps extends BaseSteps {

    @When("^UI: User opens the Importer Rescue Quote page$")
    public void openTheCreateRescueQuoteImporterPage() {
        RescueQuoteImporterPage importerPage= RescueQuoteImporterPage.open();
    }


    @When("^UI: User opens the Drafted Quotes Rescue Quote page$")
    public void openTheDraftedQuotesRescueQuoteImporterPage() {
        RescueQuoteDraftedQuotePage.open();
    }

    @When("^UI: User creates rescue quote for customer \"(.*)\"$")
    public void createRescueQuoteForCustomer(String csutomerName) {
        TableModule dataTable=RescueQuoteImporterPage.getDataTable();
//        dataTable.clickTableRowRadio(processParameter(csutomerName));
        dataTable.clickRowMenu(processParameter(csutomerName),CommonSteps.processParameter("[loc.OPP.BUTTON.CREATE_QUOTE]"));
        Selenide.sleep(500);
        String[] urlParts = WebDriverRunner.url().split("/");
        addCurrentEntity(new Quote().withId(urlParts[urlParts.length - 2]));
        addCurrentEntity(new Opportunity().withId(urlParts[urlParts.length - 3]));
    }
    @When("^UI: User waits until (Import|Mapping|Review|Margins|Discounts|Preview|Complete|Additional Details) rescue quote page is loaded$")
    public void waitRescueQuoteStepPageLoaded(String pageName) {
        switch (pageName) {
            case "Import":
                CreateRescueQuoteImportStepPage.waitForLoaded();
                break;
            case "Mapping":
                CreateRescueQuoteMappingStepPage.waitForLoaded();
                break;
            case "Review":
                CreateRescueQuoteReviewStepPage.waitForLoaded();
                break;
            case "Margins":
                CreateRescueQuoteMarginsStepPage.waitForLoaded();
                break;
            case "Discounts":
                CreateRescueQuoteDiscountStepPage.waitForLoaded();
                break;
            case "Preview":
                CreateRescueQuotePreviewStepPage.waitForLoaded();
                break;
            case "Complete":
                CreateRescueQuoteCompleteStepPage.waitForLoaded();
                break;
            case "Additional Details":
                CreateRescueQuoteAdditionalDetailsPage.waitForLoaded();
                break;
        }
        BasicPage.waitForSpinnerDisappears();
        Selenide.sleep(1000);
    }

//    Import Step
@When("^UI: User uploads distributor file \"(.*)\"$")
public void uploadDistributorFile(String fileName) {
    CreateRescueQuoteImportStepPage importStepPage = CreateRescueQuoteImportStepPage.getPage();
    importStepPage.uploadDistributorFile(FileHelper.getResourceFile("testdata/"+fileName));
    importStepPage.waitForNotification(false, CommonSteps.processParameter("[loc.QUOTE.SETUP.FILE_UPLOADED]"));
    importStepPage.submitUpload();
}

    @When("^UI: User changes quote currency to \"(.*)\"$")
    public void changeQuoteCurrency(String quoteCurrency) {
        CreateRescueQuoteImportStepPage importStepPage = CreateRescueQuoteImportStepPage.getPage();
        importStepPage.setQuoteCurrency(quoteCurrency);
    }

    @When("^UI: User changes default currency to \"(.*)\"$")
    public void changeQuoteDefaultCurrency(String quoteDefaultCurrency) {
        CreateRescueQuoteImportStepPage importStepPage = CreateRescueQuoteImportStepPage.getPage();
        importStepPage.setDefaultCurrency(quoteDefaultCurrency);
    }

    @When("^UI: User sets Total Buy Price to \"(.*)\" for the rescue quote$")
    public void setTotalBuyPrice(String totalBuyPrice) {
        CreateRescueQuoteImportStepPage importStepPage = CreateRescueQuoteImportStepPage.getPage();
        importStepPage.fillTotalPrice(totalBuyPrice);
    }
    @When("^UI: User sets Vendor to \"(.*)\" for the rescue quote$")
    public void setVendor(String vendor) {
        CreateRescueQuoteImportStepPage.getPage().fillVendor(vendor);
    }
    @When("^UI: User sets Country to \"(.*)\" for the rescue quote$")
    public void setCountry(String country) {
       CreateRescueQuoteImportStepPage.getPage().fillCountry(country);
    }

    @When("^UI: User verifies rescue quote attributes$")
    public void verifyRescueQuoteAttributes(String attributes) {
        HashMap<String, String> parameterMap = JSONHelper.parseJsonStringToMap(processParameter(attributes));
        CreateRescueQuoteImportStepPage importPage = CreateRescueQuoteImportStepPage.getPage();
        importPage.verifyRescueQuoteDetails(parameterMap);
    }

// Mapping Step

    @When("^UI: User fills rescue quotes mapping attributes$")
    public void fillRescuwQuoteMapping(String mappingAttributes) {
        HashMap<String, HashMap<String,String>> parameterMap = JSONHelper.parseJsonStringToMapOfMaps(processParameter(mappingAttributes));
        BasicPage.getPage(CreateRescueQuoteMappingStepPage.class).fillMapping(null, parameterMap);
        waitForTimeout(1);
    }
    //Margin steps
    @When("^UI: User applies rescue quote margin '([^']*)'$")
    public void applyMargin(String marginValue) {
        BasicPage.getPage(CreateRescueQuoteMarginsStepPage.class).setMargin(marginValue);
    }
    //Discount steps
    @Then("^UI: User verifies the remaining discount is '([^']*)'$")
    public void verifyCustomMargin(String customDiscount) {
        CreateRescueQuoteDiscountStepPage page=BasicPage.getPage(CreateRescueQuoteDiscountStepPage.class);
        page.openTab(LocalizationHelper.getLocValue("QUOTE.DISCOUNT.CUSTOM"));
        page.getRemainingDiscount().shouldHave(Condition.value(customDiscount));
    }

    @When("^UI: User applies (Pre-Pay|SN|Multi-Year|Promotion) Discount '(.*)' to the rescue quote$")
    public void applyDiscountForContractQuote(String discountType, String discountOption) {
        CreateRescueQuoteDiscountStepPage discountPage = BasicPage.getPage(CreateRescueQuoteDiscountStepPage.class);
        discountPage.setDiscount(Discount.DiscountTypeEnum.getEnum(discountType), discountOption);
    }

    @Then("^UI: Verify (Pre-Pay|SN|Multi-Year|Promotion) Discount value '(.*)' is prefilled for the rescue quote")
    public void verifySystemDiscountPreselectRescueQuote(String systemDiscountType, String targetValue) {
        BasicPage.getPage(CreateRescueQuoteDiscountStepPage.class)
                .getDiscountInput(Discount.DiscountTypeEnum.getEnum(systemDiscountType)).shouldHave(Condition.value(targetValue));
    }

    @Then("^UI: Verify (Pre-Pay|SN|Multi-Year|Promotion) Discounts '(.*)' (are|are not) available for the rescue quote")
    public void verifySystemDiscountOptionRescueQuote(String systemDiscountType, String availableDiscounts, String avail) {
        CreateRescueQuoteDiscountStepPage discountPage = BasicPage.getPage(CreateRescueQuoteDiscountStepPage.class);
        for (String discount : availableDiscounts.split("\n")) {
            discountPage.getDiscountOptions(Discount.DiscountTypeEnum.getEnum(systemDiscountType))
                    .filterBy(Condition.text(discount))
                    .shouldHave(avail.equalsIgnoreCase("are") ? CollectionCondition.sizeGreaterThan(0) : CollectionCondition.size(0));
        }
    }

    @When("^UI: User applies Custom Discount '(.*)' to the rescue quote$")
    public void applyCustomDiscountRescueQuote(String discountValue) {
        BasicPage.getPage(CreateRescueQuoteDiscountStepPage.class).setDiscount(Discount.DiscountTypeEnum.CUSTOM, discountValue);
        CommonSteps.waitForTimeout(1);
    }
    //Fill Additional details
    @When("^UI: User set pricing document to '(.*)' for the rescue quote$")
    public void setPricingDocument(String pricingDocuemnt) {
        BasicPage.getPage(CreateRescueQuoteAdditionalDetailsPage.class).fillPricingDocument(processParameter(pricingDocuemnt));
        CommonSteps.waitForTimeout(1);
    }

    @When("^UI: User set additional details to '(.*)' for the rescue quote$")
    public void fillAdditionalDetailsRescueQuote(String additionalDetails) {
        BasicPage.getPage(CreateRescueQuoteAdditionalDetailsPage.class).fillAdditionalDetails(additionalDetails);
        CommonSteps.waitForTimeout(1);
    }
    @Then("^UI: User verifies that the additional details equal to '(.*)' for the rescue quote$")
    public void verifyAdditionalDetailsRescueQuote(String additionalDetails) {
        MatcherAssert.assertThat(
                BasicPage.getPage(CreateRescueQuoteAdditionalDetailsPage.class).getAdditionalDetailsText(),
                Matchers.containsString(additionalDetails));
    }

    @Then("^UI: User remembers rescue quote number$")
    public void rememberQuotationNumber() {
        BasicPage page = BasicPage.getPage();
        String quoteNumber = page.getBoldCol("Quotation Number:").getText();
        ((Quote)getCurrentEntity(BasicEntity.BasicEntityTypeEnum.QUOTE)).withRFQ(quoteNumber);
    }

    @Then("^UI: User verifies that the submitted rescue quote downloaded$")
    public void verifySubmittedRescueQuoteDownloaded() {
        CommonSteps.waitForFileInDownloads(((Quote)getCurrentEntity(BasicEntity.BasicEntityTypeEnum.QUOTE)).rfq + ".pdf", 10);
    }

    @Then("^UI: User verifies that the submitted rescue quote history page opened")
    public void verifyHistoryPageOpenedRescueQuote() {
        String id =  getCurrentEntity(BasicEntity.BasicEntityTypeEnum.QUOTE).id;
        String url=Selenide.webdriver().driver().getCurrentFrameUrl();
        MatcherAssert.assertThat(url, Matchers.containsString(id));
    }

}
