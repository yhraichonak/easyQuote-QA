package com.amag.easyquote.at.ui.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;

import static com.codeborne.selenide.Selenide.$;

public class DashboardPage extends BasicPage {
    static String url = "/dashboard";

    static public DashboardPage getPage() {
        return getPage(DashboardPage.class, false);
    }

    static public DashboardPage open() {
        Selenide.open(url);
        waitForLoaded();
        return getPage();
    }

    public static void waitForLoaded() {
        $("app-dashboard").shouldBe(Condition.visible);
    }
}
