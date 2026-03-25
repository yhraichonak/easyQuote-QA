package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CreateWWQuoteSubmitStepPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.webdriver;

public class CreateRescueQuoteAdditionalDetailsPage extends BasicPage {
    static public CreateRescueQuoteAdditionalDetailsPage getPage() {
        return  getPage(CreateRescueQuoteAdditionalDetailsPage.class,false);
    }
    public static  void waitForLoaded() {
        $("app-additional-details").shouldBe(Condition.visible);
    }

    public CreateRescueQuoteAdditionalDetailsPage fillAdditionalDetails(String additionalNotes) {
        fillRichTextElement($("iframe.tox-edit-area__iframe"),additionalNotes);
        return this;
    }

    public CreateRescueQuoteAdditionalDetailsPage fillPricingDocument(String pricingDocument) {
        fillRichTextElement($("#pricing_document"),pricingDocument);
        return this;
    }
    public String getAdditionalDetailsText() {
        String result;
        webdriver().driver().switchTo().frame(0);
        result=$(".mce-content-body ").getText();
        webdriver().driver().switchTo().defaultContent();
        return result;
    }
}
