package com.amag.easyquote.at.ui.pages;

import com.amag.easyquote.at.api.entities.Opportunity;
import com.amag.easyquote.at.ui.modules.LabeledInput;
import com.amag.easyquote.at.utils.LocalizationHelper;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class OpportunityViewPage extends BasicPage {
    static public OpportunityViewPage getPage() {
        return getPage(OpportunityViewPage.class, false);
    }

    static String url = "/worldwide/view-opportunity/";

    @Step("Open page")
    static public OpportunityViewPage open(Opportunity opprtunity) {
        Selenide.open(url + opprtunity.id);
        waitForLoaded();
        return getPage();
    }

    public static void waitForLoaded() {
        $("app-opportunity-view").shouldBe(Condition.visible);
    }

    @Step
    public SelenideElement getOpportunityInfo() {
        return new LabeledInput(LocalizationHelper.getLocValue("WW_EXTRA.OPPORTUNITY_NAME")).getValueElement();
    }
}