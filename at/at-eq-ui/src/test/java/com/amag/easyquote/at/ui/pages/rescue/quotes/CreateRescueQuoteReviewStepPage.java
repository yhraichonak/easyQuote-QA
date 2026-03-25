package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selenide.$;

public class CreateRescueQuoteReviewStepPage extends BasicPage {
    static public CreateRescueQuoteReviewStepPage getPage() {
        return  getPage(CreateRescueQuoteReviewStepPage.class,false);
    }
    public static  void waitForLoaded() {
        $("app-mapping-review").shouldBe(Condition.visible);
    }
}
