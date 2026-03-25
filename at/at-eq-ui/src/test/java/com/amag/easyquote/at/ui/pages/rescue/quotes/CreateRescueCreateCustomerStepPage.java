package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.modules.address.AttachAddressesDialog;
import com.amag.easyquote.at.ui.modules.contact.AttachContactsDialog;
import com.amag.easyquote.at.ui.modules.TableModule;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.util.List;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;

public class CreateRescueCreateCustomerStepPage extends BasicPage {

    static public CreateRescueCreateCustomerStepPage getPage() {
        return  getPage(CreateRescueCreateCustomerStepPage.class,false);
    }   static String url="/importer/create";
    @Step("Open page")
    static public CreateRescueCreateCustomerStepPage open() {
        Selenide.open(url);
        waitForLoaded();
        return getPage();
    }
    public static  void waitForLoaded() {
        $("app-create-customer").shouldBe(Condition.visible);
    }

    public CreateRescueCreateCustomerStepPage fillCustomerDetails(
            String customerName,
            String vendor,
            String vatTax,
            String email,
            String validUntil,
            String supportStart,
            String supportEnd,
            String serviceLevels,
            List<String> addresses,
            List<String> contacts ){
        SelenideElement container=  $("app-create-customer");
        SelenideElement nameInput=$("[formcontrolname='customer_name'] input");
        nameInput.val(customerName);
        fillInputElement($("#quotation_valid_until"), validUntil);
        fillInputElement($("#support_start_date"), supportStart);
        fillInputElement($("#support_end_date"), supportEnd);
        fillSelectElement($("[formcontrolname='vendor_id']").parent(), vendor);
        fillInputElement($("#vat"), vatTax);
        fillInputElement($("#email"), email);
        fillInputElement($("[formcontrolname='service_level']"), serviceLevels);
        selectAddresses(addresses);
        selectContacts(contacts);
        return this;
    }

    @Step
    public CreateRescueCreateCustomerStepPage selectAddresses(List<String> addresses) {
        TableModule dataTable = new TableModule($(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR,
                CommonSteps.processParameter("[loc.COMPANY.ADDRESS.TITLE]")))).should(Condition.exist).scrollIntoView(true));
        for (String address: addresses){
            if(dataTable.findRowsWithText(address).isEmpty())break;
            return this;
        }
      clickButton("[loc.QUOTE.ADD.ATTACH_ADDRESS]");
        try {
            new AttachAddressesDialog().attachAddress(addresses);
        }catch (Throwable ex ){
            sleep(1000);
            clickButton("[loc.QUOTE.ADD.ATTACH_ADDRESS]");
            new AttachAddressesDialog().attachAddress(addresses);
        }
        return this;
    }
    @Step
    public CreateRescueCreateCustomerStepPage selectContacts(List<String> contacts) {
        TableModule dataTable = new TableModule($(By.xpath(String.format(BasicPage.LABELED_TABLE_SELECTOR, LocalizationHelper.getLocValue("COMPANY.VIEW.CONTACTS")))).should(Condition.exist).scrollIntoView(true));
        for (String contact: contacts){
            if(dataTable.findRowsWithText(contact).isEmpty())break;
            return this;
        }
        clickButton("[loc.QUOTE.ADD.ATTACH_CONTACT]");
        sleep(1000);
        new AttachContactsDialog().attachContacts(contacts);
        return this;
    }
}
