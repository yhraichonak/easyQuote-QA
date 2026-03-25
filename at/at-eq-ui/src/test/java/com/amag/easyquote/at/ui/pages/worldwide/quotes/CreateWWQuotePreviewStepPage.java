package com.amag.easyquote.at.ui.pages.worldwide.quotes;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class CreateWWQuotePreviewStepPage extends CreateWWQuoteCommonPage {
    static public CreateWWQuotePreviewStepPage getPage() {
        return  getPage(CreateWWQuotePreviewStepPage.class,false);
    }
    static String url="/worldwide/pack-preview/%s/%s/false";

    @Step("Open page")
    public static CreateWWQuotePreviewStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForLoaded();
        return getPage();
    }

    public CreateWWQuotePreviewStepPage openTab(String tabName) {
        $$(".pagination-page").findBy(Condition.text(tabName)).click();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-pack-preview,app-preview-ww").shouldBe(Condition.visible);
    }

    public CreateWWQuotePreviewStepPage selectAssets(String ... assets) {
        unselectAllAssets();
        for (String assetString: assets) {
            getDataTable().asList().stream().filter(it -> it.getText().contains(assetString))
                    .forEach(it -> it.find("input[type='checkbox']").setSelected(true));
        }
        return this;
    }

    public  void unselectAllAssets() {
        getDataTable().unselectAllItems();
    }

    
}
