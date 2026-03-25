package com.amag.easyquote.at.ui.pages;

import com.amag.easyquote.at.api.entities.Opportunity;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class OpportunityLogPage extends BasicPage{
    static public OpportunityLogPage getPage() {
        return  getPage(OpportunityLogPage.class,false);
    }
    static String url="/aiudit/subject/%snext=sq";
    @Step("Open page")
    static public OpportunityLogPage open(Opportunity opprtunity) {
        Selenide.open(String.format(url,opprtunity.id) );
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-dashboard").shouldBe(Condition.visible);
    }


}
