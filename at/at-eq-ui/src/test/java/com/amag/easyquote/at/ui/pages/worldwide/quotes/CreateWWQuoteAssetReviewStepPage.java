package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class CreateWWQuoteAssetReviewStepPage extends CreateWWQuoteCommonPage {
    static public CreateWWQuoteAssetReviewStepPage getPage() {
        return  getPage(CreateWWQuoteAssetReviewStepPage.class,false);
    }
    static String url="/worldwide/pack-asset-review/%s/%s/false";

    @Step("Open page")
    public static CreateWWQuoteAssetReviewStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-pack-asset-review").shouldBe(Condition.visible);
    }

}
