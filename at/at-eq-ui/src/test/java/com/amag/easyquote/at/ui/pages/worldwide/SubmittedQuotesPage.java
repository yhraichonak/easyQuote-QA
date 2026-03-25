package com.amag.easyquote.at.ui.pages.worldwide;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

public class SubmittedQuotesPage extends BasicPage {
    static public SubmittedQuotesPage getPage() {
        return  getPage(SubmittedQuotesPage.class,false);
    }
    static String url="/worldwide/manage-submitted";

    static public SubmittedQuotesPage open() {
        Selenide.open(url  );
       waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
       Selenide.$("app-quotes-submitted,app-submitted").is(Condition.visible);
    }

}
