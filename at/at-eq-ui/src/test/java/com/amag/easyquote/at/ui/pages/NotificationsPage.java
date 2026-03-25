package com.amag.easyquote.at.ui.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import static com.codeborne.selenide.Selenide.$;

public class NotificationsPage extends BasicPage {
    static String url = "/users/notifications";

    static public NotificationsPage getPage() {
        return getPage(NotificationsPage.class, false);
    }

    static public NotificationsPage open() {
        Selenide.open(url);
        waitForLoaded();
        return getPage();
    }

    public static void waitForLoaded() {
        $("app-notifications").shouldBe(Condition.visible);
    }

    public ElementsCollection getUnreadNotifications() {
        return $("app-notifications").$$("table.table tr.inactive");
    }
    public ElementsCollection getNotifications() {
        return $("app-notifications").$$("table.table tr");
    }
}
