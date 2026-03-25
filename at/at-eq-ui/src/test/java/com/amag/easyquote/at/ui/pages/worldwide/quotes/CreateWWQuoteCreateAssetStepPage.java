package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.amag.easyquote.at.api.entities.Asset;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;


import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
public class CreateWWQuoteCreateAssetStepPage extends CreateWWQuoteCommonPage {
    static public CreateWWQuoteCreateAssetStepPage getPage() {
        return  getPage(CreateWWQuoteCreateAssetStepPage.class,false);
    }
    static String url="/worldwide/pack-asset-create/%s/%s/false";

    @Step("Open page")
    public static CreateWWQuoteCreateAssetStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-pack-asset-create").shouldBe(Condition.visible);
    }

    @Step
    public CreateWWQuoteCreateAssetStepPage clearAssets() {
        try {
            getDataTable().clearTable();
        }catch (Exception ex){}
       return this;
    }

    @Step
    public CreateWWQuoteCreateAssetStepPage uploadAssets() {
      clickButton("Upload Assets");
        return this;
    }

    @Step
    public CreateWWQuoteCreateAssetStepPage addAsset(Asset asset) {

        fillSelectElement($$("#vendor_id").last(), asset.vendor);
        fillInputElement($$("input[formcontrolname='serial_no']").last(), asset.serialNumber);
        fillInputElement($$("input[formcontrolname='sku']").last(), asset.sku);
        fillInputElement($$("input[formcontrolname='product_name']").last(), asset.productName);
        fillInputElement($$("input[formcontrolname='expiry_date']").last(), asset.expiry);
        fillInputElement($$("input[formcontrolname='service_level_description']").last(), asset.serviceLevel);
        fillInputElement($$("input[formcontrolname='service_sku']").last(), asset.serviceSku);
        fillInputElement($$("input[formcontrolname='original_price']").last(), asset.listPrice);
        fillInputElement($$("input[formcontrolname='buy_price']").last(), asset.buyPrice);
        fillSelectElement($$("#country").last(), asset.country);
        fillSelectElement($$("#machine_adress_id").last(), asset.machineAddress);
        fillSelectElement($$("#buy_currency_id").last(), asset.buyCurrency);
        fillInputElement($$("input[formcontrolname='buy_price_margin']").last(), asset.margin);
        if (asset.exchangeMargin != null) {
            $$("input[formcontrolname='margin_editable']").last().setSelected(true);
            fillInputElement($$("input[formcontrolname='exchange_rate_margin']").last(), asset.exchangeMargin);
        }

        return this;
    }

    @Step
    public void verifyAsset(Asset asset) {
        verifyElementText($("#vendor_id"), asset.vendor);
        verifyElementValue($("input[formcontrolname='serial_no']"), asset.serialNumber);
        verifyElementValue($("input[formcontrolname='sku']"), asset.sku);
        verifyElementValue($("input[formcontrolname='product_name']"), asset.productName);
        verifyElementValue($("input[formcontrolname='expiry_date']"), asset.expiry);
        verifyElementValue($("input[formcontrolname='service_level_description']"), asset.serviceLevel);
        verifyElementValue($("input[formcontrolname='service_sku']"), asset.serviceSku);
        verifyElementValue($("input[formcontrolname='original_price']"), asset.listPrice);
        verifyElementValue($("input[formcontrolname='buy_price']"), asset.buyPrice);
        verifyElementText($("#buy_currency_id"), asset.buyCurrency);
        verifyElementValue($("input[formcontrolname='buy_price_margin']"), asset.margin);
        verifyElementValue($("input[formcontrolname='exchange_rate_margin']"), asset.exchangeMargin);
        verifyElementText($("#country"), asset.country);
        verifyElementText($("#machine_adress_id"), asset.machineAddress);
    }

}
