package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;


public class CreateRescueQuoteSetupStepPage extends BasicPage {
    static public CreateRescueQuoteSetupStepPage getPage() {
        return  getPage(CreateRescueQuoteSetupStepPage.class,false);
    }
    static String url="/importer/upload/%s/%s/false";
    @Step("Open page")
    static public CreateRescueQuoteSetupStepPage open(String opprtunityid, String quoteId) {
        Selenide.open(String.format(url,opprtunityid,quoteId) );
        waitForSpinnerDisappears();
        return getPage();
    }
}
