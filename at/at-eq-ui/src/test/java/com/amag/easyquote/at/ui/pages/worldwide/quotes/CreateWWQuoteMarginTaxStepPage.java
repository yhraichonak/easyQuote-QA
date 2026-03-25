package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.contract.CreateWWContractQuoteCommonPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class CreateWWQuoteMarginTaxStepPage extends CreateWWQuoteCommonPage {
    static public CreateWWQuoteMarginTaxStepPage getPage() {
        return  getPage(CreateWWQuoteMarginTaxStepPage.class,false);
    }
    static String url="/worldwide/pack-margin/%s/%s/false";

    @Step("Open page")
    public static CreateWWQuoteMarginTaxStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForLoaded();
        return getPage();
    }

    public CreateWWQuoteMarginTaxStepPage setMargin(String marginValue) {
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class);
        SelenideElement targetElement=$("input[formcontrolname='apply_margin'],#apply_margin");
        if (!targetElement.isSelected()){
            $("input[formcontrolname='apply_margin']").parent().click();
        }
        BasicPage.fillElement($("input[formcontrolname='margin_value']"), marginValue);
        Selenide.sleep(500);
        return this;
    }

    public CreateWWQuoteMarginTaxStepPage setDistributorMargin(String distributor, String marginValue) {
        CreateWWContractQuoteCommonPage reviewPage=BasicPage.getPage(CreateWWContractQuoteCommonPage.class);
        SelenideElement supplierDataContainer= reviewPage.expandSupplierDetails(distributor);
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class);
        if (!supplierDataContainer.find("input[formcontrolname='apply_margin']").scrollIntoView(false).isSelected()){
            supplierDataContainer.find("input[formcontrolname='apply_margin']").parent().click();
        }
        try {
           SelenideElement input= supplierDataContainer.find("input[formcontrolname='margin_value']");
           for (char ch: marginValue.toCharArray())
           {   input.sendKeys(Character.toString(ch));
               Selenide.sleep(500);}
        }catch (Throwable t){
            supplierDataContainer.find("input[formcontrolname='apply_margin']").parent().click();
            SelenideElement input= supplierDataContainer.find("input[formcontrolname='margin_value']");
            for (char ch: marginValue.toCharArray())
            {   input.sendKeys(Character.toString(ch));
                Selenide.sleep(500);}
        }
        return this;
    }

    public CreateWWQuoteMarginTaxStepPage setTax(String taxValue) {
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class);
        if (!$("input[formcontrolname='apply_tax']").isSelected()){
            $("input[formcontrolname='apply_tax']").sibling(0).shouldBe(Condition.visible).click();
        }
        BasicPage.fillElement($("input[formcontrolname='tax_value']"), taxValue);
        return this;
    }

    public CreateWWQuoteMarginTaxStepPage setDistributorTax(String distributor, String taxValue) {
        CreateWWContractQuoteCommonPage reviewPage=BasicPage.getPage(CreateWWContractQuoteCommonPage.class);
        SelenideElement supplierDataContainer= reviewPage.expandSupplierDetails(distributor);
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class);
        if (!supplierDataContainer.find("input[formcontrolname='apply_tax']").isSelected()){
            supplierDataContainer.find("input[formcontrolname='apply_tax']").sibling(0).shouldBe(Condition.visible).click();
        }
        BasicPage.fillElement(supplierDataContainer.find("input[formcontrolname='tax_value']"), taxValue);
        return this;
    }
    public static  void waitForLoaded() {
      $("app-pack-margin,app-margin-ww").shouldBe(Condition.visible);
    }

}
