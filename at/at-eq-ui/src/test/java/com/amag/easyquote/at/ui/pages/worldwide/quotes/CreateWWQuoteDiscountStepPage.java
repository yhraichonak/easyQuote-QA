package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.amag.easyquote.at.api.entities.discounts.Discount;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;

public class CreateWWQuoteDiscountStepPage extends CreateWWQuoteCommonPage {
    static String TAB_XPATH_SELECTOR_TEMPLATE=".//div[contains(@class,'mat-tab-label-content') and contains(.,'%s')]";
    static String TAB_XPATH_SELECTOR_TEMPLATE2=".//div[contains(@class,'mat-tab-label-content') and (contains(.,'%s') or contains(.,'%s'))]";
    static String TAB_XPATH_SELECTOR_TEMPLATE3=".//div[contains(@class,'mat-tab-label-content') and (contains(.,'%s') or contains(.,'%s') or contains(.,'%s'))]";
    static public CreateWWQuoteDiscountStepPage getPage() {
        return  getPage(CreateWWQuoteDiscountStepPage.class,false);
    }
    static String url="/worldwide/pack-discount/%s/%s/false";

    @Step("Open page")
    public static CreateWWQuoteDiscountStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-pack-discount,app-discount-ww").shouldBe(Condition.visible);
    }


    public CreateWWQuoteDiscountStepPage setDiscount(Discount.DiscountTypeEnum discountType, String discountValue) {
        if (discountValue !=null) discountValue= CommonSteps.processParameter(discountValue);
        switch (discountType){
            case CUSTOM:
                $(By.xpath(String.format(TAB_XPATH_SELECTOR_TEMPLATE3,
                        LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.CUSTOM"),
                        LocalizationHelper.getLocValue("WW.CONTRACT.DISCOUNT.CUSTOM"),
                        "Custom Discount"))).click();
                waitForSpinnerDisappears();
                SelenideElement input=$("input[formcontrolname='custom_discount']");
                for (char ch: discountValue.toCharArray())
                {   input.sendKeys(Character.toString(ch));
                    Selenide.sleep(500);}
                break;
            case PROMOTION:
            case MULTIYEAR:
            case SND:
            case PREPAY:
                $(By.xpath(String.format(TAB_XPATH_SELECTOR_TEMPLATE3,
                        LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.SYSTEM_DEFINED"),
                        LocalizationHelper.getLocValue("WW.CONTRACT.DISCOUNT.SYSTEM_DEFINED"),
                        "System Defined Discounts"))).click();
                waitForSpinnerDisappears();
                $("input[formcontrolname='"+discountType.selector+"_apply']").setSelected(true);
                    if (discountValue!=null) {
                        $("select[formcontrolname='" + discountType.selector + "_select']").selectOption(discountValue);
                }
                waitForSpinnerDisappears();
                break;
        }
        return this;
    }

    public ElementsCollection getDiscountOptions(Discount.DiscountTypeEnum discountType) {
        $(By.xpath(String.format(TAB_XPATH_SELECTOR_TEMPLATE, LocalizationHelper.getLocValue("WW.PACK.DISCOUNT.SYSTEM_DEFINED")))).click();
        waitForSpinnerDisappears();
        return getDiscountSelect(discountType).findAll("option");
    }

    public SelenideElement getDiscountSelect(Discount.DiscountTypeEnum discountType) {
        return $("select[formcontrolname='" + discountType.selector + "_select']");
    }
    public SelenideElement getDiscountInput(Discount.DiscountTypeEnum discountType) {
        return $("input[formcontrolname='" + discountType.selector + "_value']");
    }
}
