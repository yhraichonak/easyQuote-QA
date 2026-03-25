package com.amag.easyquote.at.ui.pages.rescue;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class RescueQuoteDraftedQuotePage extends BasicPage {

    static String url="/importer/manage";
    @Step("Open page")
    static public RescueQuoteDraftedQuotePage open() {
        Selenide.open(url);
        waitForLoaded();
        return getPage();
    }
    public static  void waitForLoaded() {
        $("app-manage-quote").shouldBe(Condition.visible);
    }
    static public RescueQuoteDraftedQuotePage getPage() {
        return  getPage(RescueQuoteDraftedQuotePage.class,false);
    }
}
