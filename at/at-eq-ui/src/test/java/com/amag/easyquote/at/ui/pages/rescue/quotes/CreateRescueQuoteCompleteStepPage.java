package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selenide.$;

public class CreateRescueQuoteCompleteStepPage extends BasicPage {
    static public CreateRescueQuoteCompleteStepPage getPage() {
        return  getPage(CreateRescueQuoteCompleteStepPage.class,false);
    }
    public static  void waitForLoaded() {
        $("app-submit").shouldBe(Condition.visible);
    }
}
