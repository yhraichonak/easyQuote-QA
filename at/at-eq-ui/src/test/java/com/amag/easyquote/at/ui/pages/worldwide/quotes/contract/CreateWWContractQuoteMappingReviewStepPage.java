package com.amag.easyquote.at.ui.pages.worldwide.quotes.contract;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class CreateWWContractQuoteMappingReviewStepPage extends CreateWWContractQuoteCommonPage {
    static public CreateWWContractQuoteMappingReviewStepPage getPage() {
        return  getPage(CreateWWContractQuoteMappingReviewStepPage.class,false);
    }
    static String url="/worldwide/mapping-review/%s/%s/false";

    @Step("Open page")
    public static CreateWWContractQuoteMappingReviewStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
        $("app-mapping-review-ww").shouldBe(Condition.visible);
    }

    public CreateWWContractQuoteMappingReviewStepPage selectAssets(SelenideElement container, String ... assets) {
        unselectAllAssets(container);
        for (String assetString: assets) {
            getDataTable(container).asList().stream().filter(it -> it.getText().contains(assetString))
                    .forEach(it -> it.find("input[type='checkbox']").setSelected(true));
        }
        return this;
    }

    public  void unselectAllAssets(SelenideElement container) {
        getDataTable(container).unselectAllItems();
    }


}
