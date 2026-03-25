package com.amag.easyquote.at.ui.pages.worldwide;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

public class DraftedQuotesPage extends BasicPage {
    static public DraftedQuotesPage getPage() {
        return  getPage(DraftedQuotesPage.class,false);
    }
    static String url="/worldwide/manage-drafted";

    static public DraftedQuotesPage open() {
        Selenide.open(url  );
       waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
       Selenide.$("app-quotes-drafted").is(Condition.visible);
    }

}
