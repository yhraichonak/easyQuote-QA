package com.amag.easyquote.at.ui.pages.rescue.quotes;


import com.amag.easyquote.at.ui.pages.BasicPage;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CommonMappingStepPage;
import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selenide.$;

public class CreateRescueQuoteMappingStepPage extends BasicPage implements CommonMappingStepPage {
    static public CreateRescueQuoteMappingStepPage getPage() {
        return  getPage(CreateRescueQuoteMappingStepPage.class,false);
    }
    public static  void waitForLoaded() {
        $("app-mapping").shouldBe(Condition.visible);
    }
}
