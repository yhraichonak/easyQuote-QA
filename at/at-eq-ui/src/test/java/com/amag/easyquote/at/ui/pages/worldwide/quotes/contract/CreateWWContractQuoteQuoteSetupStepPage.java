package com.amag.easyquote.at.ui.pages.worldwide.quotes.contract;

import com.amag.easyquote.at.ui.modules.address.AvailableAddressesDialog;
import com.amag.easyquote.at.ui.modules.contact.AvailableContactsDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.FileHelper;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.*;

import static com.codeborne.selenide.Selenide.*;

public class CreateWWContractQuoteQuoteSetupStepPage extends CreateWWContractQuoteCommonPage {
    static public CreateWWContractQuoteQuoteSetupStepPage getPage() {
        return  getPage(CreateWWContractQuoteQuoteSetupStepPage.class,false);
    }
    static String url="/worldwide/import/%s/%s/false";

    @Step("Open page")
    public static CreateWWContractQuoteQuoteSetupStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-import-files").shouldBe(Condition.visible);
    }



    @Step
    public CreateWWContractQuoteQuoteSetupStepPage fillSupplierDetails(String supplierTitle, HashMap<String, ?> attributes) {
        SelenideElement supplierDetailsContainer = expandSupplierDetails(supplierTitle);
        fillSelectElement(supplierDetailsContainer.find("#vendors"), attributes.get("vendors"));
        fillSelectElement(supplierDetailsContainer.find("#country_id"), attributes.get("country"));
        fillSelectElement(supplierDetailsContainer.find("#distribution_currency_id"), attributes.get("distribution_currency"));
        fillInputElement(supplierDetailsContainer.find("#distributor_file"), FileHelper.getResourceFile("testdata/"+attributes.get("distributor_file")));
        if (attributes.get("schedule_file") != null) {
            fillCheckboxElementByTitle(supplierDetailsContainer, "Add payment schedule", true);
            fillInputElement(supplierDetailsContainer.find("#schedule_file"),  FileHelper.getResourceFile("testdata/"+attributes.get("schedule_file")));
        }
        fillInputElement(supplierDetailsContainer.find("[formcontrolname='buy_price']"), attributes.get("buy_price"));
        fillSelectElement(supplierDetailsContainer.find("#buy_currency_id"), attributes.get("buy_currency"));
        fillInputElement(supplierDetailsContainer.find("[formcontrolname='distribution_expiry_date']"), attributes.get("distribution_expiry_date"));
        if (attributes.get("calculate_list_price") != null) {
            fillCheckboxElementByTitle(supplierDetailsContainer, "Calculate list price", Boolean.parseBoolean(attributes.get("calculate_list_price").toString()));
        }
        return this;
    }

    @Step
    public CreateWWContractQuoteQuoteSetupStepPage selectSupplierAddresses(String supplierTitle, String [] addresses) {
        clearEmptyAddresses(supplierTitle);
        SelenideElement supplierDetailsContainer = expandSupplierDetails(supplierTitle);
        TableModule dataTable = new TableModule(supplierDetailsContainer.find(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, LocalizationHelper.getLocValue("COMPANY.ADDRESS.TITLE")))).should(Condition.exist).scrollIntoView(true));
        for (String address: addresses){
           if(dataTable.findRowsWithText(address).isEmpty())break;
           return this;
        }
        SelenideElement plusButton=supplierDetailsContainer.$(By.xpath(".//div[@class='card-header' and contains(.,'"+LocalizationHelper.getLocValue("COMPANY.ADDRESS.TITLE")+"')]/..//i[contains(@class,'fa-plus-square')]")).scrollIntoView(false);
        plusButton.click();
        try {
              new AvailableAddressesDialog().attachAddress(addresses);
        }catch (Throwable ex ){
            sleep(1000);
            plusButton.click();
            new AvailableAddressesDialog().attachAddress(addresses);
        }
        return this;
    }
    @Step
    public CreateWWContractQuoteQuoteSetupStepPage clearEmptyAddresses(String supplierTitle) {
        SelenideElement supplierDetailsContainer = expandSupplierDetails(supplierTitle);
        for (SelenideElement row:  new TableModule(supplierDetailsContainer.find(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, LocalizationHelper.getLocValue("COMPANY.ADDRESS.TITLE")))).should(Condition.exist).scrollIntoView(true)).asList()) {
            if (row.getText().trim().equalsIgnoreCase("Invoice") || row.getText().trim().equalsIgnoreCase("Hardware")) {
                Selenide.executeJavaScript("arguments[0].click()",row.find(".fa-trash"));
                return this;
            }
        }
            return this;
    }
    @Step
    public CreateWWContractQuoteQuoteSetupStepPage selectSupplierContacts(String supplierTitle, String [] contacts) {

        SelenideElement supplierDetailsContainer = expandSupplierDetails(supplierTitle);
        TableModule dataTable = new TableModule(supplierDetailsContainer.find(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, LocalizationHelper.getLocValue("COMPANY.CONTACT.TITLE")))).should(Condition.exist).scrollIntoView(true));

        for (String contact: contacts){
            if(dataTable.findRowsWithText(contact).isEmpty())break;
            return this;
        }
        SelenideElement plusButton=supplierDetailsContainer.$(By.xpath(".//div[@class='card-header' and contains(.,'"+LocalizationHelper.getLocValue("COMPANY.CONTACT.TITLE")+"')]/..//i[contains(@class,'fa-plus-square')]")).scrollIntoView(false);
        plusButton.click();
        try {
        new AvailableContactsDialog().attachContacts(contacts);
        }catch (Throwable ex ){
            sleep(1000);
            plusButton.click();
            new AvailableContactsDialog().attachContacts(contacts);
        }
        return this;
    }
    @Step
    public CreateWWContractQuoteQuoteSetupStepPage clearSupplierContacts(String supplierTitle) {
        SelenideElement supplierDetailsContainer=getSupplierDetailsPanel(supplierTitle);
        TableModule contactsTable = new TableModule(supplierDetailsContainer.$(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, "Contacts"))).
                should(Condition.exist).scrollIntoView(true));
        contactsTable.clearTable();
        return this;
    }

    @Step
    public CreateWWContractQuoteQuoteSetupStepPage attachSupplierContacts(String supplierTitle, List<String> contacts) {
        SelenideElement supplierDetailsContainer=getSupplierDetailsPanel(supplierTitle);
        for (String contact : contacts) {
            supplierDetailsContainer.$(By.xpath(".//div[@class='card-header' and contains(.,'Contacts')]/..//i[contains(@class,'fa-plus-square')]")).click();
            new AvailableContactsDialog().attachContact(contact);
        }
        return this;
    }
    @Step
    public CreateWWContractQuoteQuoteSetupStepPage clearAddresses(String supplierTitle) {
        SelenideElement supplierDetailsContainer=getSupplierDetailsPanel(supplierTitle);
        TableModule contactsTable = new TableModule(supplierDetailsContainer.$(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, "Addresses"))).
                should(Condition.exist).scrollIntoView(true));
        contactsTable.clearTable();
        return this;
    }
    @Step
    public CreateWWContractQuoteQuoteSetupStepPage attachSupplierAddresses(String supplierTitle, List<String> addresses) {
        SelenideElement supplierDetailsContainer=getSupplierDetailsPanel(supplierTitle);
        for (String address : addresses) {
            supplierDetailsContainer.$(By.xpath(".//div[@class='card-header' and contains(.,'Addresses')]/..//i[contains(@class,'fa-plus-square')]")).click();
            new AvailableAddressesDialog().attachAddress(address);
        }
        return this;
    }

    @Step
    public CreateWWContractQuoteQuoteSetupStepPage verifyQuoteDetails(HashMap<String, String> expectedAttributes) {
        if (expectedAttributes.get("company") != null)
            getCompanyElement().shouldHave(Condition.exactText(expectedAttributes.get("company")));
        if (expectedAttributes.get("quote_template") != null)
            getQuoteTemplateElement().shouldHave(Condition.exactText(expectedAttributes.get("quote_template")));
        if (expectedAttributes.get("quote_expiry_date") != null)
            getQuoteExpiryDateElement().shouldHave(Condition.value(expectedAttributes.get("quote_expiry_date")));
        if (expectedAttributes.get("quote_currency") != null)
            getQuoteCurrencyElement().shouldHave(Condition.exactText(expectedAttributes.get("quote_currency")));
        if (expectedAttributes.get("payment_terms") != null)
            getPaymentTermsElement().shouldHave(Condition.exactText(expectedAttributes.get("payment_terms")));
        return this;
    }


    @Step
    public CreateWWContractQuoteQuoteSetupStepPage verifySupplierDetails(String supplierTitle, HashMap<String, String> expectedAttributes) {
        SelenideElement supplierDetailsContainer=expandSupplierDetails(supplierTitle);
        verifyElementText(  supplierDetailsContainer.$("#vendors"),expectedAttributes.get("vendors"));
        verifyElementText(  supplierDetailsContainer.$("#country_id"),expectedAttributes.get("country"));
        verifyElementText(  supplierDetailsContainer.$("#distribution_currency_id"),expectedAttributes.get("distribution_currencyd"));
        verifyElementText(  supplierDetailsContainer.$("[for='distributor_file']"),expectedAttributes.get("distributor_file"));
        if (expectedAttributes.get("schedule_file")!=null){
            verifyElementText(  supplierDetailsContainer.$("[for='schedule_file']"),expectedAttributes.get("schedule_file"));
        }
        verifyElementValue(  supplierDetailsContainer.$("[formcontrolname='buy_price']"),expectedAttributes.get("buy_price"));
        verifyElementText(  supplierDetailsContainer.$("#buy_currency_id"),expectedAttributes.get("buy_currency"));
        verifyElementValue(  supplierDetailsContainer.$("[formcontrolname='distribution_expiry_date']"),expectedAttributes.get("distribution_expiry_date"));
        if (expectedAttributes.get("calculate_list_price")!=null){
         verifyElementValue(supplierDetailsContainer.$("#buy_currency_id"),expectedAttributes.get("calculate_list_price"));
        }

        if (expectedAttributes.get("contacts") != null) {
            String [] contacts=expectedAttributes.get("contacts").split(",");
            TableModule table=new TableModule(supplierDetailsContainer.$(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, "Contacts"))));
            for (String contact:contacts) table.getRowElementWithText(contact).should(Condition.exist);
        }
        if (expectedAttributes.get("addresses") != null)
        {
            String [] addresses=expectedAttributes.get("addresses").split(",");
            TableModule table=new TableModule(supplierDetailsContainer.$(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, "Addresses"))));
            for (String address:addresses) table.getRowElementWithText(address).should(Condition.exist);
        }
        return this;
    }

    @Step
    public CreateWWContractQuoteQuoteSetupStepPage changeCompany(String company) {
        fillSelectElement(getCompanyElement(),company);
        return this;
    }

    @Step
    public SelenideElement getCompanyElement()
    { return $("#company_id"); }

    @Step
    public SelenideElement getQuoteTemplateElement()
    { return $("#quote_template_id"); }

    @Step
    public SelenideElement getQuoteCurrencyElement()
    { return $("#quote_currency_id"); }

    @Step
    public SelenideElement getPaymentTermsElement()
    { return $("#payment_terms"); }


    @Step
    public SelenideElement getQuoteExpiryDateElement()
    { return $("input[formcontrolname='quote_expiry_date']"); }

    @Step
    public CreateWWContractQuoteQuoteSetupStepPage changeQuoteExpiry(String quoteExpiry) {
        fillInputElement(getQuoteExpiryDateElement(),quoteExpiry );
        return this;
    }

    @Step
    public CreateWWContractQuoteQuoteSetupStepPage changeQuoteTemplate(String quoteTemplate) {
        fillSelectElement(getQuoteTemplateElement(),quoteTemplate );
        return this;
    }

    @Step
    public CreateWWContractQuoteQuoteSetupStepPage changeQuoteCurrency(String quoteCurrency) {
        fillSelectElement(getQuoteCurrencyElement(),quoteCurrency );
        return this;
    }

    @Step
    public CreateWWContractQuoteQuoteSetupStepPage changePaymentTerms(String paymentTerms) {
        fillSelectElement(getPaymentTermsElement(),paymentTerms );
        return this;
    }

    @Step
    public CreateWWContractQuoteQuoteSetupStepPage doSaveStage() {
       $(By.xpath(".//button[contains(.,'Save stage')]")).scrollIntoView(false).click();
       $$("div.dropup a.dropdown-item").findBy(Condition.text("Opportunity")).click();
        return this;
    }
    @Step
    public SelenideElement doSaveStageButton() {
        return  $(By.xpath(".//button[contains(.,'Save stage')]")).scrollIntoView(false);
    }
}
