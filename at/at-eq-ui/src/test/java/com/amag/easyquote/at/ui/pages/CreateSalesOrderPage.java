package com.amag.easyquote.at.ui.pages;

import com.amag.easyquote.at.api.entities.Opportunity;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;

public class CreateSalesOrderPage extends BasicPage {
    static public CreateSalesOrderPage getPage() {
        return getPage(CreateSalesOrderPage.class, false);
    }

    static String url = "/worldwide/create-order/";

    @Step("Open page")
    static public CreateSalesOrderPage open(Opportunity opprtunity) {
        Selenide.open(url + opprtunity.id);
        waitForLoaded();
        return getPage();
    }

    public static void waitForLoaded() {
        $("app-create-contracts-ww").shouldBe(Condition.visible);
    }
}
