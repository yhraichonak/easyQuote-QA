package com.amag.easyquote.at.ui.pages.rescue;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class RescueQuoteImporterPage extends BasicPage {

    static String url="/importer/customers";
    @Step("Open page")
    static public RescueQuoteImporterPage open() {
        Selenide.open(url);
        waitForLoaded();
        return getPage();
    }
    public static  void waitForLoaded() {
        $("app-s4-customers").shouldBe(Condition.visible);
    }
    static public RescueQuoteImporterPage getPage() {
        return  getPage(RescueQuoteImporterPage.class,false);
    }
}
