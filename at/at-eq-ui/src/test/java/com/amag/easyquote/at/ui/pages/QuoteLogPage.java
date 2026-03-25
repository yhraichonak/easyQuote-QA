package com.amag.easyquote.at.ui.pages;

import com.amag.easyquote.at.api.entities.WWQuote;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class QuoteLogPage extends BasicPage{
    static public QuoteLogPage getPage() {
        return  getPage(QuoteLogPage.class,false);
    }
    static String url="/importer/log/%s/ww-submit";
    @Step("Open page")
    static public QuoteLogPage open(WWQuote quote) {
        Selenide.open(String.format(url,quote.id) );
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-quote-log").shouldBe(Condition.visible);
    }


}
