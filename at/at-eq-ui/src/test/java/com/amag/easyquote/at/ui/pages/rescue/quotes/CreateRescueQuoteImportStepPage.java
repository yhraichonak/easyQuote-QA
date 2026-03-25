package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import java.io.File;
import java.util.HashMap;

import static com.codeborne.selenide.Selenide.$;

public class CreateRescueQuoteImportStepPage extends BasicPage {

    static public CreateRescueQuoteImportStepPage getPage() {
        return  getPage(CreateRescueQuoteImportStepPage.class,false);
    }
    public static  void waitForLoaded() {
        $("app-file-upload").shouldBe(Condition.visible);
    }

    public CreateRescueQuoteImportStepPage uploadDistributorFile(File targetFile) {
        $("#distributor_file").uploadFile(targetFile);
        return this;
    }

    public CreateRescueQuoteImportStepPage setQuoteCurrency(String quoteCurrency) {
        SelenideElement checkboxControl=$("#currency_check");
        if (!checkboxControl.isSelected()){
            $("#currency_check").parent().click();
            $("#currency_check").shouldBe(Condition.selected);
        }
        fillSelectElement($("#target_currency_id"),quoteCurrency);
        return this;
    }

    public CreateRescueQuoteImportStepPage setDefaultCurrency(String quoteCurrency) {
        fillSelectElement($("#source_currency_id"),quoteCurrency);
        return this;
    }

    public CreateRescueQuoteImportStepPage verifyRescueQuoteDetails(HashMap<String, String> attributes) {
        verifyElementText($("#vendor_id"),attributes.get("Vendor") );
        verifyElementText($("#country_id"),attributes.get("Country") );
        verifyElementText($("#target_currency_id"),attributes.get("Target Currency") );
        verifyElementText($("#source_currency_id"),attributes.get("Default Currency") );
        verifyElementValue($("#buy_price"),attributes.get("Total Buy price") );
       return this;
    }

    public CreateRescueQuoteImportStepPage submitUpload() {
        $("button.uploadFile").click();
        return this;
    }

    public CreateRescueQuoteImportStepPage fillTotalPrice(String totalPriceValue) {
        $("#buy_price").val(totalPriceValue);
        return this;
    }
    public CreateRescueQuoteImportStepPage fillVendor(String vendor) {
        fillSelectElement($("ng-select#vendor_id"),vendor);
        return this;
    }
    public CreateRescueQuoteImportStepPage fillCountry(String country) {
        fillSelectElement($("ng-select#country_id"),country);
        return this;
    }
}
