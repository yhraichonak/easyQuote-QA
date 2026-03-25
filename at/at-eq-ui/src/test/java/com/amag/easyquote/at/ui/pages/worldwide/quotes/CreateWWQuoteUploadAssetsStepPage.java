package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.amag.easyquote.at.api.entities.Asset;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import java.io.File;
import java.util.HashMap;

import static com.codeborne.selenide.Selenide.$;

public class CreateWWQuoteUploadAssetsStepPage extends CreateWWQuoteCommonPage {
    static public CreateWWQuoteUploadAssetsStepPage getPage() {
        return  getPage(CreateWWQuoteUploadAssetsStepPage.class,false);
    }
    static String url="/worldwide/pack-asset-upload/%s/%s/false";

    @Step("Open page")
    public static CreateWWQuoteUploadAssetsStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-pack-asset-upload").shouldBe(Condition.visible);
    }

    @Step
    public CreateWWQuoteUploadAssetsStepPage uploadAssets(File assetsFile, HashMap<String, String> headersMapping) {
        $("#file").uploadFile(assetsFile);
//       $(By.xpath(".//div[@class='card-header' and contains(.,'Header')]")).should(Condition.exist);
        fillSelectElement($("#vendor"),headersMapping.get("vendor"),true);
        fillSelectElement($("#serial_no"),headersMapping.get("serial_no"),true);
        fillSelectElement($("#sku"),headersMapping.get("sku"),true);
        fillSelectElement($("#product_name"),headersMapping.get("product_name"),true);
        fillSelectElement($("#expiry_date"),headersMapping.get("expiry_date"),true);
        fillSelectElement($("#service_level_description"),headersMapping.get("service_level_description"),true);
        fillSelectElement($("#service_sku"),headersMapping.get("service_sku"),true);
        fillSelectElement($("#price"),headersMapping.get("price"),true);
        fillSelectElement($("#buy_price_value"),headersMapping.get("buyPrice"),true);
        fillSelectElement($("#country"),headersMapping.get("country"),true);
        fillSelectElement($("#street_address"),headersMapping.get("street_address"),true);
        fillSelectElement($("#post_code"),headersMapping.get("post_code"),true);
        fillSelectElement($("#city"),headersMapping.get("city"),true);
        fillSelectElement($("#state"),headersMapping.get("state"),true);
        fillSelectElement($("#state_code"),headersMapping.get("state_code"),true);
        clickButton(LocalizationHelper.getLocValue("COMMON.NEXT"));
       return this;
    }

    @Step
    public CreateWWQuoteUploadAssetsStepPage uploadAssets() {
      clickButton("Upload Assets");
        return this;
    }

    @Step
    public CreateWWQuoteUploadAssetsStepPage addAsset(Asset asset) {

        fillSelectElement($("#vendor_id"), asset.vendor);
        fillInputElement($("input[formcontrolname='serial_no']"), asset.serialNumber);
        fillInputElement($("input[formcontrolname='sku']"), asset.sku);
        fillInputElement($("input[formcontrolname='product_name']"), asset.productName);
        fillInputElement($("input[formcontrolname='expiry_date']"), asset.expiry);
        fillInputElement($("input[formcontrolname='service_level_description']"), asset.serviceLevel);
        fillInputElement($("input[formcontrolname='service_sku']"), asset.serviceSku);
        fillInputElement($("input[formcontrolname='original_price']"), asset.listPrice);
        fillInputElement($("input[formcontrolname='buy_price']"), asset.buyPrice);
        fillSelectElement($("#buy_currency_id"), asset.buyCurrency);
        fillInputElement($("input[formcontrolname='buy_price_margin']"), asset.margin);
        if (asset.exchangeMargin != null) {
            $("input[formcontrolname='margin_editable']").setSelected(true);
            fillInputElement($("input[formcontrolname='exchange_rate_margin']"), asset.listPrice);
        }
        fillSelectElement($("#country"), asset.country);
        fillSelectElement($("#machine_adress_id"), asset.machineAddress);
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
