package com.amag.easyquote.at.ui.pages.worldwide;

import com.amag.easyquote.at.ui.modules.pipeline.PipelineCard;
import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

public class OpportunitiesPipelinePage extends BasicPage {
    static public OpportunitiesPipelinePage getPage() {
        return  getPage(OpportunitiesPipelinePage.class,false);
    }
    static String url="/worldwide/opportunities";

    static public OpportunitiesPipelinePage open() {
        Selenide.open(url  );
        waitForLoaded();
        return getPage();
    }

     public ElementsCollection columnCards(String columnName){
         return  getColumn(columnName).findAll("mat-card.opp-card");
     }

    public PipelineCard getColumnCardElement(String columnName, String text){
        return  new PipelineCard(columnCards(columnName).findBy(Condition.text(text)));
    }
    SelenideElement getColumn(String columnName){
        return Selenide.$$("div.stage-header").findBy(Condition.text(columnName)).parent().parent();
    }

    public static  void waitForLoaded() {
        Selenide.$("app-opportunities").shouldBe(Condition.visible);
    }

}
