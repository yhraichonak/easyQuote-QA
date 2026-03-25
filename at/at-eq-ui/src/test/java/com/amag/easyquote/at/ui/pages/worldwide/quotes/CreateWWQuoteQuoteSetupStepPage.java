package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.amag.easyquote.at.ui.modules.address.AvailableAddressesDialog;
import com.amag.easyquote.at.ui.modules.contact.AvailableContactsDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import static com.codeborne.selenide.Selenide.*;

public class CreateWWQuoteQuoteSetupStepPage extends CreateWWQuoteCommonPage {
    static public CreateWWQuoteQuoteSetupStepPage getPage() {
        return  getPage(CreateWWQuoteQuoteSetupStepPage.class,false);
    }
    static String url="/worldwide/pack-contacts/%s/%s/false";

    @Step("Open page")
    public static CreateWWQuoteQuoteSetupStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForSpinnerDisappears();
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-pack-contacts").shouldBe(Condition.visible);
    }

    @Step
    public CreateWWQuoteQuoteSetupStepPage fillQuotesAttributes(HashMap<String, ?> attributes) {
        fillSelectElement(getCompanyElement(), attributes.get("company"));
        fillSelectElement(getQuoteTemplateElement(), attributes.get("quote_template"));
        fillInputElement(getQuoteExpiryDateElement(), attributes.get("quote_expiry_date"));
        fillSelectElement(getQuoteCurrencyElement(), attributes.get("quote_currency"));
        fillSelectElement(getPaymentTermsElement(), attributes.get("payment_terms"));
        if (attributes.get("addresses") != null) {
            if (attributes.get("addresses") instanceof ArrayList)
            {   if (((ArrayList) attributes.get("addresses")).isEmpty())clearAddresses();
            else attachAddresses((ArrayList<String>) attributes.get("addresses"));
            }else{
                if (((String) attributes.get("addresses")).isEmpty()) clearAddresses();
                else attachAddresses(Arrays.asList(((String) attributes.get("addresses")).split(",")));
            }
        }
        if (attributes.get("contacts") != null) {
            if (attributes.get("contacts") instanceof ArrayList)
            {   if (((ArrayList) attributes.get("contacts")).isEmpty())clearContacts();
                else attachContacts((ArrayList<String>) attributes.get("contacts"));
            }else{
                if (((String) attributes.get("contacts")).isEmpty()) clearContacts();
                else attachContacts(Arrays.asList(((String) attributes.get("contacts")).split(",")));
            }
        }
        return this;
    }
    @Step
    public CreateWWQuoteQuoteSetupStepPage clearContacts() {
        TableModule contactsTable = new TableModule($(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, "Contacts"))).
                should(Condition.exist).scrollIntoView(true));
        contactsTable.clearTable();
        return this;
    }
    @Step
    public CreateWWQuoteQuoteSetupStepPage attachContacts(List<String> contacts) {
        for (String contact : contacts) {
            Selenide.$(By.xpath(".//div[@class='card-header' and contains(.,'Contacts')]/..//i[contains(@class,'fa-plus-square')]")).click();
            new AvailableContactsDialog().attachContact(contact);
        }
        return this;
    }
    @Step
    public CreateWWQuoteQuoteSetupStepPage clearAddresses() {
        TableModule contactsTable = new TableModule($(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, LocalizationHelper.getLocValue("COMPANY.ADDRESS.TITLE")))).
                should(Condition.exist).scrollIntoView(true));
        contactsTable.clearTable();
        return this;
    }
    @Step
    public CreateWWQuoteQuoteSetupStepPage attachAddresses(List<String> addresses) {
        for (String address : addresses) {
            Selenide.$(By.xpath(".//div[@class='card-header' and contains(.,'"+LocalizationHelper.getLocValue("COMPANY.ADDRESS.TITLE")+"')]/..//i[contains(@class,'fa-plus-square')]")).click();
            new AvailableAddressesDialog().attachAddress(address);
        }
        return this;
    }

    @Step
    public CreateWWQuoteQuoteSetupStepPage verifyQuotesAttributes(HashMap<String, String> expectedAttributes) {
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

        if (expectedAttributes.get("contacts") != null) {
            String [] contacts=expectedAttributes.get("contacts").split(",");
            TableModule table=new TableModule(Selenide.$(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, "Contacts"))));
            for (String contact:contacts) table.getRowElementWithText(contact).should(Condition.exist);
        }
        if (expectedAttributes.get("addresses") != null)
        {
            String [] addresses=expectedAttributes.get("addresses").split(",");
            TableModule table=new TableModule(Selenide.$(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, "Addresses"))));
            for (String address:addresses) table.getRowElementWithText(address).should(Condition.exist);
        }

        return this;
    }

    @Step
    public CreateWWQuoteQuoteSetupStepPage changeCompany(String company) {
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
    public CreateWWQuoteQuoteSetupStepPage changeQuoteExpiry(String quoteExpiry) {
        fillInputElement(getQuoteExpiryDateElement(),quoteExpiry );
        return this;
    }

    @Step
    public CreateWWQuoteQuoteSetupStepPage changeQuoteTemplate(String quoteTemplate) {
        fillSelectElement(getQuoteTemplateElement(),quoteTemplate );
        return this;
    }

    @Step
    public CreateWWQuoteQuoteSetupStepPage changeQuoteCurrency(String quoteCurrency) {
        fillSelectElement(getQuoteCurrencyElement(),quoteCurrency );
        return this;
    }

    @Step
    public CreateWWQuoteQuoteSetupStepPage changePaymentTerms(String paymentTerms) {
        fillSelectElement(getPaymentTermsElement(),paymentTerms );
        return this;
    }

    @Step
    public CreateWWQuoteQuoteSetupStepPage doSaveStage() {
       $(By.xpath(".//button[contains(.,'Save stage')]")).scrollIntoView(false).click();
       $$("div.dropup a.dropdown-item").findBy(Condition.text("Opportunity")).click();
        return this;
    }
    @Step
    public SelenideElement doSaveStageButton() {
        return  $(By.xpath(".//button[contains(.,'Save stage')]")).scrollIntoView(false);
    }
}
