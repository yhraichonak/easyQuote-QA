package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selenide.$;

public class CreateRescueQuoteCustomerStepPage extends BasicPage {
    static public CreateRescueQuoteCustomerStepPage getPage() {
        return  getPage(CreateRescueQuoteCustomerStepPage.class,false);
    }
    public static  void waitForLoaded() {
        $("app-s4-customers").shouldBe(Condition.visible);
    }
}
