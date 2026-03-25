package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.amag.easyquote.at.api.entities.Contact;
import com.amag.easyquote.at.api.entities.Customer;
import com.amag.easyquote.at.api.entities.Opportunity;
import com.amag.easyquote.at.api.entities.Supplier;
import com.amag.easyquote.at.ui.modules.contact.ContactsDialog;
import com.amag.easyquote.at.ui.modules.CustomersDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.modules.contact.UpdateContactDialog;
import com.amag.easyquote.at.ui.modules.customer.UpdateCustomerDialog;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CreateWWQuoteOpportunityStepPage extends CreateWWQuoteCommonPage {
    static public CreateWWQuoteOpportunityStepPage getPage() {
        return  getPage(CreateWWQuoteOpportunityStepPage.class,false);
    }
    static String url="/worldwide/pack-opportunity/%s/%s/false";
    static String urlContract="/worldwide/contract-opportunity/%s/%s/false";
    @Step("Open page")
    static public CreateWWQuoteOpportunityStepPage open(String opprtunityId, String quoteId) {
        Selenide.open(String.format(url,opprtunityId, quoteId));
        waitForLoaded();
        return getPage();
    }

    static public CreateWWQuoteOpportunityStepPage open(String opprtunityId, String quoteId, Boolean contract) {
        if (contract)   Selenide.open(String.format(urlContract,opprtunityId, quoteId));
        else  Selenide.open(String.format(url,opprtunityId, quoteId));
        waitForLoaded(contract);
        return getPage();
    }


    public static  void waitForLoaded() {
      $("app-pack-opportunity").shouldBe(Condition.visible);
    }
    public static  void waitForLoaded(boolean contract) {
        $(contract?"app-opportunity-contract":"app-pack-opportunity").shouldBe(Condition.visible);
    }

    // CUSTOMER STEPS
    @Step
    public CreateWWQuoteOpportunityStepPage changeCustomer(Customer customer) {
        $(By.cssSelector("app-primary-account .fa-list")).click();
        CustomersDialog customersDialog=new CustomersDialog(false);
        //customersDialog.searchFor(customer.companyName);
        customersDialog.getCustomersTable().clickRowButton(customer.companyName, LocalizationHelper.getLocValue("COMMON.SELECT"));
        return this;
     }

    @Step
    public CreateWWQuoteOpportunityStepPage updateAndSelectCustomer(Customer customer) {
        tryToUpdateCustomer(customer).doUpdateAndSelect();
        return this;
    }

    @Step
    public CreateWWQuoteOpportunityStepPage updateCustomer(Customer customer) {
        tryToUpdateCustomer(customer).doUpdate().close();
        waitForLoaded();
        return this;
    }
    @Step
    public UpdateCustomerDialog tryToUpdateCustomer(Customer customer) {
        $(By.cssSelector("app-primary-account .fa-edit")).click();
        UpdateCustomerDialog updateCustomerDialog=new UpdateCustomerDialog();
        return updateCustomerDialog.fillCustomerDetails(customer);
    }

    @Step
    public Collection<Map<String, SelenideElement>> searchCustomer(String searchString) {
        CustomersDialog customersDialog=new CustomersDialog(false).searchFor(searchString);
        return customersDialog.getCustomersTable().rowsMap.values();
    }

    // PRIMARY CONTACT STEPS

    @Step
    public CreateWWQuoteOpportunityStepPage updatePrimaryContact(Contact contact) {
        tryToUpdatePrimaryContact(contact).doUpdate();
        return this;
    }
    @Step
    public UpdateContactDialog tryToUpdatePrimaryContact(Contact contact) {
        $("app-primary-account-contact .fa-edit").click();
        UpdateContactDialog updateContactDialog=new UpdateContactDialog();
        return updateContactDialog.fillContactDetails(contact);
    }

    @Step
    public Collection<Map<String, SelenideElement>> searchContacts(String searchString) {
        ContactsDialog contactsDialog=new ContactsDialog().searchFor(searchString);
        return contactsDialog.getContactsTable().rowsMap.values();
    }

   //END CUSTOMER STEPS
   @Step
   public CreateWWQuoteOpportunityStepPage changeEndCustomer(Customer customer) {
       $(By.cssSelector("app-end-customer .fa-list")).click();
       Selenide.sleep(4000);
       //TODO: get rid of hardcoded timeout
       CustomersDialog customersDialog=new CustomersDialog(true);
       customersDialog.getCustomersTable().clickRowButton(customer.companyName, LocalizationHelper.getLocValue("COMMON.SELECT"));
       return this;
   }
    @Step
    public CreateWWQuoteOpportunityStepPage updateEndCustomer(Customer customer) {
        tryToUpdateEndCustomer(customer).doUpdate();
        return this;
    }

    @Step
    public UpdateCustomerDialog tryToUpdateEndCustomer(Customer customer) {
        $(By.cssSelector("button[tooltip='Edit End Customer']")).click();
        UpdateCustomerDialog updateCustomerDialog=new UpdateCustomerDialog();
        return updateCustomerDialog.fillCustomerDetails(customer);
    }

    @Step
    public CreateWWQuoteOpportunityStepPage updateOpportunity(Opportunity opportunity) {
        fillOpportunityDetails(opportunity);
        try {
            doSaveStage(LocalizationHelper.getLocValue("WW.PACK.GO.OPPORTUNITY"));
        }catch (Throwable t){}
        return this;
    }

    public void fillOpportunityDetails(Opportunity opportunity) {
        SelenideElement opportunityPanel=$("app-pack-opportunity,app-opportunity-contract");
        Selenide.sleep(1000);
        fillSelectElement($("ng-select#nature_of_service"),opportunity.natureOfService);
        fillSelectElement($("ng-select#renewal_month"),opportunity.renewalMonth);
        fillSelectElement($("ng-select#renewal_year"),opportunity.renewalYear);
        fillSelectElement($("ng-select#customer_status"),opportunity.customerStatus);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.OPPORTUNITY_NAME"),opportunity.opportunityName);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.END_USER"),opportunity.endUser);
        fillSelectElement($("ng-select#hardware_status"),opportunity.hwStatus);
        fillSelectElement($("ng-select#region_name"),opportunity.region);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.START_DATE"),(opportunity.startDate!=null)?(opportunity.startDate+ Keys.ENTER):null);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.END_DATE"),(opportunity.endDate!=null)?(opportunity.endDate+ Keys.ENTER):null);
        fillSelectElement($("ng-select#contract_type_id"),opportunity.type);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.VALUE"),opportunity.opportunityValue);
        fillSelectElement($("ng-select#opportunity_amount_currency_code"),opportunity.opportunityCurrency);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.PURCHASE_PRICE"),opportunity.purchasePrice);
        fillSelectElement($("ng-select#purchase_price_currency_code"),opportunity.purchasePriceCurrency);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.LIST_PRICE"),opportunity.listPrice);
        fillSelectElement($("ng-select#list_price_currency_code"),opportunity.listPriceCurrency);

        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.MARGIN"),opportunity.margin);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.SLA"),opportunity.sla);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.COMPETITION"),opportunity.competition);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.DELAYED_EXPECTED_ORDER"),opportunity.delayedExpectedOrder);
        fillInputElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.CLOSING_DATE"),opportunity.closingDate);
        fillSelectElement($("ng-select#campaign_name"),opportunity.campaign);
        fillTextareaElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.NOTES"),opportunity.notes);

        fillSelectElement($("ng-select#account_manager_id"),opportunity.accountManager);
        fillSelectElement($("ng-select#sales_unit_id"),opportunity.saleUnit);
        fillSelectElement($("ng-select#drop_in"),opportunity.dropIn);
        fillSelectElement($("ng-select#lead_source_name"),opportunity.leadSource);

        fillInputElement($(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("WW_EXTRA.ESTIMATED_UPSELL_AMOUNT")+"']/following-sibling::div/input")), opportunity.estimatedUpsellAmount);
//        fillSelectElement($("ng-select#estimated_upsell_amount_currency_code"),opportunity.estimatedUpsellAmountCurrency);
        fillTextareaElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.REMARKS"),opportunity.remarks);

        fillCheckboxElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.HAS_HIGHER_SLA"),Boolean.parseBoolean(opportunity.hasHigherSLA));
        fillCheckboxElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.IS_MULTI_YEAR"),Boolean.parseBoolean(opportunity.isMultiYear));
        fillCheckboxElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.HAS_ADDITIONAL_HARDWARE"),Boolean.parseBoolean(opportunity.hasAdditionalHardware));
        fillCheckboxElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.HAS_SERVICE_CREDITS"),Boolean.parseBoolean(opportunity.hasServiceCredits));
        if (opportunity.suppliers != null) {
            if (opportunity.suppliers.isEmpty()) {
                TableModule contactsTable=new TableModule(
                        $("app-supplier-grid").should(Condition.exist).scrollIntoView(true));
                List<SelenideElement> rows=contactsTable.asList();
                for (int i=0; i<rows.size(); i++){
                    rows.get(0).find(".fa-trash").click();
                }
            }else{
                TableModule contactsTable=new TableModule($("app-supplier-grid").should(Condition.exist).scrollIntoView(true));
                boolean newLine=true;
                if (contactsTable.asList().size()>=2) newLine=false;
                else contactsTable.tableElement.find(".fa-plus").click();
                SelenideElement lastRow= contactsTable.asList().get(contactsTable.asList().size()-2);
                Object testSupplier=opportunity.suppliers.get(0);
                String country,supplier,contactName,emailAddress;
                if  (testSupplier instanceof Map)
                {
                    country=(((Map)testSupplier).get("Country")==null)?null:((Map)testSupplier).get("Country").toString();
                    Selenide.sleep(3000);
                    supplier=(((Map)testSupplier).get("Supplier")==null)?null:((Map)testSupplier).get("Supplier").toString();
                    contactName=(((Map)testSupplier).get("Contact Name")==null)?null:((Map)testSupplier).get("Contact Name").toString();
                    emailAddress=(((Map)testSupplier).get("Email Address")==null)?null:((Map)testSupplier).get("Email Address").toString();
                }else{
                    country=((Supplier)testSupplier).country;
                    supplier=((Supplier)testSupplier).supplier;
                    contactName=((Supplier)testSupplier).contactName;
                    emailAddress=((Supplier)testSupplier).emailAddress;
                }
                fillSelectElement(lastRow.find("#country_name"),country);
                Selenide.sleep(1000);
                fillSelectElement(lastRow.find("#supplier_name"),supplier);
                fillInputElement(lastRow.find("input[formcontrolname='contact_name']"),contactName);
                fillInputElement(lastRow.find("input[formcontrolname='contact_email']"),emailAddress);
            }
        }
    }


    public void verifyOpportunityDetails(Opportunity opportunity) {
        SelenideElement opportunityPanel=$("app-pack-opportunity");
        verifyElementText( $("ng-select#nature_of_service"), opportunity.natureOfService);
        verifyElementText( $("ng-select#renewal_month"), opportunity.renewalMonth);
        verifyElementText( $("ng-select#renewal_year"), opportunity.renewalYear);
        verifyElementText( $("ng-select#customer_status"), opportunity.customerStatus);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.OPPORTUNITY_NAME")),opportunity.opportunityName);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.END_USER")),opportunity.endUser);
        verifyElementText( $("ng-select#hardware_status"), opportunity.hwStatus);
        verifyElementText( $("ng-select#region_name"), opportunity.region);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.START_DATE")),opportunity.startDate);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.END_DATE")),opportunity.endDate);
        verifyElementText( $("ng-select#contract_type_id"), opportunity.type);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.VALUE")),opportunity.opportunityValue);
        verifyElementText( $("ng-select#opportunity_amount_currency_code"), opportunity.opportunityCurrency);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.PURCHASE_PRICE")),opportunity.purchasePrice);
        verifyElementText( $("ng-select#purchase_price_currency_code"), opportunity.purchasePriceCurrency);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.LIST_PRICE")),opportunity.listPrice);
        verifyElementText( $("ng-select#list_price_currency_code"), opportunity.listPriceCurrency);

        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.MARGIN")),opportunity.margin);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.SLA")),opportunity.sla);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.COMPETITION")),opportunity.competition);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.DELAYED_EXPECTED_ORDER")),opportunity.delayedExpectedOrder);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.CLOSING_DATE")),opportunity.closingDate);

        verifyElementText( $("ng-select#campaign_name"), opportunity.campaign);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.NOTES")),opportunity.notes);

        verifyElementText( $("ng-select#account_manager_id"), opportunity.accountManager);
        verifyElementText( $("ng-select#sales_unit_id"), opportunity.saleUnit);
        verifyElementText( $("ng-select#drop_in"), opportunity.dropIn);
        verifyElementText( $("ng-select#lead_source_name"), opportunity.leadSource);

        verifyElementValue($(By.xpath(".//label[.='"+LocalizationHelper.getLocValue("WW_EXTRA.ESTIMATED_UPSELL_AMOUNT")+"']/following-sibling::div/input")),opportunity.estimatedUpsellAmount);
//        verifyElementText( $("ng-select#estimated_upsell_amount_currency_code"), opportunity.estimatedUpsellAmountCurrency);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.REMARKS")),opportunity.remarks);

        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.HAS_HIGHER_SLA"), "following"),opportunity.hasHigherSLA);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.IS_MULTI_YEAR"), "following"),opportunity.isMultiYear);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.HAS_ADDITIONAL_HARDWARE"), "preceding"),opportunity.hasAdditionalHardware);
        verifyElementValue(findElementByTitle(opportunityPanel,LocalizationHelper.getLocValue("WW_EXTRA.HAS_SERVICE_CREDITS"), "preceding"),opportunity.hasServiceCredits);
        if (opportunity.suppliersString !=null) {
            MatcherAssert.assertThat(
                    $$("app-supplier-grid input[formcontrolname='contact_email']").filter(Condition.attribute("value", opportunity.suppliersString)), Matchers.not(Matchers.empty()));     }
        }


    @Step
    public CreateWWQuoteOpportunityStepPage changePrimaryAccountContact(Contact contact) {
        $(By.cssSelector("app-primary-account-contact .fa-list")).click();
        ContactsDialog contactsDialog=new ContactsDialog().searchFor(contact.getSearchField());
       try {
           contactsDialog.getContactsTable().clickRowButton(contact.getSearchField(),  LocalizationHelper.getLocValue("COMMON.SELECT"));
       }catch (Throwable t){
           if (!t.getLocalizedMessage().contains("Element not found")) throw t;
       }
        return this;
    }
    @Step
    public CreateWWQuoteOpportunityStepPage editCustomer(Customer customer) {
        throw new AssertionError("Not implemented yet");
    }

    public SelenideElement getPrimaryAccount() {
          return   $("app-primary-account");
    }
    public SelenideElement getEndCustomer() {
        return   $("app-end-customer");
    }
    public SelenideElement getPrimaryAccountContact() {
        return   $("app-primary-account-contact");
    }
}
