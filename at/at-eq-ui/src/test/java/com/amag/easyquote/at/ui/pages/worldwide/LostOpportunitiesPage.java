package com.amag.easyquote.at.ui.pages.worldwide;

import com.amag.easyquote.at.ui.pages.BasicPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

public class LostOpportunitiesPage extends BasicPage {
    static public LostOpportunitiesPage getPage() {
        return  getPage(LostOpportunitiesPage.class,false);
    }
    static String url="/worldwide/lost-opportunities";

    static public LostOpportunitiesPage open() {
        Selenide.open(url  );
       waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
       Selenide.$("app-opportunity-lost").is(Condition.visible);
    }

}
