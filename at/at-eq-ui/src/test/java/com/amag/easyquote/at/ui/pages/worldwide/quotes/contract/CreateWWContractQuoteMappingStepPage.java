package com.amag.easyquote.at.ui.pages.worldwide.quotes.contract;

import com.amag.easyquote.at.ui.modules.MappingQuoteTemplateField;
import com.amag.easyquote.at.ui.pages.worldwide.quotes.CommonMappingStepPage;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import java.util.HashMap;
import java.util.Map;

import static com.codeborne.selenide.Selenide.$;

public class CreateWWContractQuoteMappingStepPage extends CreateWWContractQuoteCommonPage implements CommonMappingStepPage {
    static public CreateWWContractQuoteMappingStepPage getPage() {
        return  getPage(CreateWWContractQuoteMappingStepPage.class,false);
    }
    static String url="/worldwide/mapping/%s/%s/false";

    @Step("Open page")
    public static CreateWWContractQuoteMappingStepPage open(String opportunityId, String quoteId) {
        Selenide.open(String.format(url,opportunityId,quoteId));
        waitForLoaded();
        return getPage();
    }

    public static  void waitForLoaded() {
      $("app-mapping-ww").shouldBe(Condition.visible);
    }


}
