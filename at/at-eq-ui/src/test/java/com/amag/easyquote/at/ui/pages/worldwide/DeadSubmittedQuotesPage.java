package com.amag.easyquote.at.ui.pages.worldwide;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

public class DeadSubmittedQuotesPage extends BasicPage {
    static public DeadSubmittedQuotesPage getPage() {
        return  getPage(DeadSubmittedQuotesPage.class,false);
    }
    static String url="/worldwide/manage-dead-submitted";

    static public DeadSubmittedQuotesPage open() {
        Selenide.open(url  );
       waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
       Selenide.$("app-quotes-dead").is(Condition.visible);
    }
}