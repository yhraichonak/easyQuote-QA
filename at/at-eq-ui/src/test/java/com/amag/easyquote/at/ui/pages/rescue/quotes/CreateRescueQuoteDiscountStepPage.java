package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.api.entities.discounts.Discount;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteDiscountStepPage;
import com.amag.easyquote.at.ui.steps.CommonSteps;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CreateRescueQuoteDiscountStepPage extends BasicPage {
    static String TAB_XPATH_SELECTOR_TEMPLATE=".//li[contains(@class,'nav-item') and contains(.,'%s')]";
    static public CreateRescueQuoteDiscountStepPage getPage() {
        return  getPage(CreateRescueQuoteDiscountStepPage.class,false);
    }
    public static  void waitForLoaded() {
        $("app-set-discounts").shouldBe(Condition.visible);
    }

   public CreateRescueQuoteDiscountStepPage openTab(String tabTtile){
       if (!$("a.nav-link.active").text().equalsIgnoreCase(tabTtile)){
           $$("a.nav-link").findBy(Condition.text(tabTtile)).click();
       }
        return this;
   }

    public SelenideElement getRemainingDiscount(){
        return $("input[formcontrolname='remaining_discount']");
    }

    public ElementsCollection getDiscountOptions(Discount.DiscountTypeEnum discountType) {
        $(By.xpath(String.format(TAB_XPATH_SELECTOR_TEMPLATE, LocalizationHelper.getLocValue("QUOTE.DISCOUNT.SYSTEM_DEFINED")))).click();
        waitForSpinnerDisappears();
        return getDiscountSelect(discountType).findAll("option");
    }
    public SelenideElement getDiscountSelect(Discount.DiscountTypeEnum discountType) {
        return $("select[formcontrolname='" + discountType.rescueSelector[0] +"']");
    }
    public SelenideElement getDiscountInput(Discount.DiscountTypeEnum discountType) {
        return $("input[formcontrolname='" + discountType.rescueSelector[1] + "_value']");
    }

    public CreateRescueQuoteDiscountStepPage setDiscount(Discount.DiscountTypeEnum discountType, String discountValue) {
        switch (discountType){
            case CUSTOM:
                $(By.xpath(String.format(TAB_XPATH_SELECTOR_TEMPLATE, LocalizationHelper.getLocValue("QUOTE.DISCOUNT.CUSTOM")))).click();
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
                $(By.xpath(String.format(TAB_XPATH_SELECTOR_TEMPLATE,LocalizationHelper.getLocValue("QUOTE.DISCOUNT.SYSTEM_DEFINED")))).click();
                waitForSpinnerDisappears();
                $("select[formcontrolname='"+discountType.rescueSelector[0]+"']").selectOption(discountValue);
                waitForSpinnerDisappears();
                break;
        }
        return this;
    }

}
