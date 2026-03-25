package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selenide.$;

public class CreateRescueQuotePreviewStepPage extends BasicPage {
    static public CreateRescueQuotePreviewStepPage getPage() {
        return  getPage(CreateRescueQuotePreviewStepPage.class,false);
    }
    public static  void waitForLoaded() {
        $("app-quote-preview,app-view").shouldBe(Condition.visible);
    }
}
