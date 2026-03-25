package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class CreateWWQuoteSubmitStepPage extends CreateWWQuoteCommonPage {
    static public CreateWWQuoteSubmitStepPage getPage() {
        return getPage(CreateWWQuoteSubmitStepPage.class, false);
    }

    static String url = "/worldwide/pack-submit/%s/%s/false";

    @Step("Open page")
    public static CreateWWQuoteSubmitStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url, opportunityId, quoteId));
        waitForLoaded();
        return getPage();
    }

    public static void waitForLoaded() {
        $("app-pack-submit,app-submit-ww,app-submit").shouldBe(Condition.visible);
    }

    public CreateWWQuoteSubmitStepPage fillPage(String closingDate, String additionalNotes) {
       fillInputElement($("input[formcontrolname='quote_closing_date'],input#closing_date"),closingDate);
       fillRichTextElement($("iframe.tox-edit-area__iframe"),additionalNotes);
       return this;
    }
    public void doSubmitQuote() {
        clickButton("[loc.QUOTE.SUBMIT.SUBMIT]");
    }
    public void doSubmitAndDownload() {
     clickButton("exact:[loc.WW.BUTTON.SUBMIT_AND_DOWNLOAD]");
    }
    public void soCreateSaleOrder() {
        clickButton("[loc.WW.BUTTON.CREATE_ORDER]");
    }
}
