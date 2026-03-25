package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteMarginTaxStepPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class CreateRescueQuoteMarginsStepPage extends BasicPage {
    static public CreateRescueQuoteMarginsStepPage getPage() {
        return  getPage(CreateRescueQuoteMarginsStepPage.class,false);
    }
    public static  void waitForLoaded() {
        $("app-set-margins").shouldBe(Condition.visible);
    }


    public CreateRescueQuoteMarginsStepPage setMargin(String marginValue) {
        BasicPage.getPage(CreateWWQuoteMarginTaxStepPage.class);
        $("#apply_margin").setSelected(true);
        $("#percentage").val(marginValue);
        Selenide.sleep(500);
        return this;
    }
}
